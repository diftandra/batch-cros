package id.co.bca.crosbatch.batch;

import id.co.bca.crosbatch.config.CrosBatchProperties;
import id.co.bca.crosbatch.entity.ActiveCrosEntity;
import id.co.bca.crosbatch.entity.BaseCrosEntity;
import id.co.bca.crosbatch.file.FileDefinition;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Runs after the load step.
 * <ul>
 *   <li>Fails when the file had no data rows (unless allowed), so an empty UPSERT file cannot
 *       deactivate the whole table.</li>
 *   <li>UPSERT files: every active row not loaded by this job execution (its key was not in
 *       this file) is set to is_active = false.</li>
 * </ul>
 */
@Slf4j
public class FinalizeFileTasklet implements Tasklet {

    static final String DEACTIVATED = "deactivated";
    private static final int DEACTIVATE_BATCH_SIZE = 1000;

    private final CrosBatchProperties.FileConfig fileConfig;
    private final FileDefinition<?> definition;
    private final CrosFileLocator locator;
    private final EntityManager em;
    private final boolean allowEmptyFile;
    private final UnseenActiveTracker unseenTracker;

    public FinalizeFileTasklet(CrosBatchProperties.FileConfig fileConfig, FileDefinition<?> definition,
                               CrosFileLocator locator, EntityManager em, boolean allowEmptyFile,
                               UnseenActiveTracker unseenTracker) {
        this.fileConfig = fileConfig;
        this.definition = definition;
        this.locator = locator;
        this.em = em;
        this.allowEmptyFile = allowEmptyFile;
        this.unseenTracker = unseenTracker;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        StepExecution stepExecution = contribution.getStepExecution();
        String period = CrosFileLocator.period(stepExecution);
        LocalDate periode = locator.periode(period);
        String fileName = locator.resolvedFileName(fileConfig);
        String entity = em.getMetamodel().entity(definition.entityClass()).getName();
        Long executionId = stepExecution.getJobExecutionId();

        Set<UUID> unseenIds = unseenTracker != null ? unseenTracker.consume(executionId) : Set.of();

        long rows;
        if (BaseCrosEntity.class.isAssignableFrom(definition.entityClass())) {
            rows = em.createQuery("select count(e) from " + entity + " e where e.periode = :periode", Long.class)
                    .setParameter("periode", periode)
                    .getSingleResult();
        } else {
            String loadStepName = fileConfig.getType().name() + ".load";
            rows = stepExecution.getJobExecution().getStepExecutions().stream()
                    .filter(s -> loadStepName.equals(s.getStepName()))
                    .mapToLong(StepExecution::getWriteCount)
                    .sum();
        }
        if (rows == 0 && !allowEmptyFile) {
            throw new IllegalStateException(fileName
                    + " has no data rows (set crosbatch.allow-empty-file=true to accept it)");
        }

        if (definition.mode() == FileDefinition.LoadMode.UPSERT) {
            int deactivated;
            if (ActiveCrosEntity.class.isAssignableFrom(definition.entityClass())) {
                // Every active row not loaded by this execution: its key was not in this file.
                deactivated = em.createQuery("update " + entity + " e set e.active = false, e.updatedAt = :now"
                                + " where e.active = true"
                                + " and (e.loadExecutionId is null or e.loadExecutionId <> :executionId)")
                        .setParameter("now", LocalDateTime.now())
                        .setParameter("executionId", executionId)
                        .executeUpdate();
            } else {
                deactivated = deactivateByIds(entity, unseenIds);
            }
            stepExecution.getExecutionContext().putLong(DEACTIVATED, deactivated);
            log.info("{}: {} rows of period {} in table, {} rows set inactive", fileName, rows, period, deactivated);
        } else {
            log.info("{}: {} rows of period {} in table", fileName, rows, period);
        }
        return RepeatStatus.FINISHED;
    }

    private int deactivateByIds(String entity, Set<UUID> ids) {
        if (ids.isEmpty()) {
            return 0;
        }
        List<UUID> idList = new ArrayList<>(ids);
        int deactivated = 0;
        for (int i = 0; i < idList.size(); i += DEACTIVATE_BATCH_SIZE) {
            List<UUID> batch = idList.subList(i, Math.min(i + DEACTIVATE_BATCH_SIZE, idList.size()));
            deactivated += em.createQuery("update " + entity + " e set e.active = false where e.id in :ids")
                    .setParameter("ids", batch)
                    .executeUpdate();
        }
        return deactivated;
    }
}
