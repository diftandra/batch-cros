package id.co.bca.crosbatch.batch;

import id.co.bca.crosbatch.entity.ActiveEntity;
import id.co.bca.crosbatch.file.FileDefinition;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Writer for UPSERT tables (MASTER_DEBITUR, MASTER_PINJAMAN, MASTER_KOMITMEN, JAMINAN_DEBITUR).
 * Loads only {@code (id, is_active, <business keys>)} into memory before the step, then executes
 * batched inserts and updates via Hibernate {@link StatelessSession} without pre-update selects
 * or 1st-level cache overhead. Rows not seen in the file are deactivated later by
 * {@link FinalizeFileTasklet}.
 */
@Slf4j
public class UpsertItemWriter<E extends ActiveEntity> implements ItemWriter<E>, StepExecutionListener {

    static final String INSERTED = "inserted";
    static final String UPDATED = "updated";
    static final String DUPLICATE_KEYS = "duplicateKeysInFile";

    private final FileDefinition<E> definition;
    private final EntityManager em;
    private final SessionFactory sessionFactory;
    private final int batchSize;
    private final String entityName;
    private final UnseenActiveTracker unseenTracker;

    private Map<List<Object>, UUID> keyToId;
    private Set<List<Object>> seenInFile;
    private long inserted;
    private long updated;
    private long duplicates;

    public UpsertItemWriter(FileDefinition<E> definition, EntityManager em, SessionFactory sessionFactory,
                            int batchSize, UnseenActiveTracker unseenTracker) {
        this.definition = definition;
        this.em = em;
        this.sessionFactory = sessionFactory;
        this.batchSize = batchSize;
        this.entityName = em.getMetamodel().entity(definition.entityClass()).getName();
        this.unseenTracker = unseenTracker;
    }

    /** Loads only composite key -> id (and active IDs) of every row already in the table. */
    @Override
    public void beforeStep(StepExecution stepExecution) {
        keyToId = new HashMap<>();
        seenInFile = new HashSet<>();
        List<UUID> initialActiveIds = new ArrayList<>();
        inserted = updated = duplicates = 0;

        String selectKeyCols = definition.keyFields().stream()
                .map(f -> "e." + f)
                .collect(Collectors.joining(", "));
        String jpql = "select e.id, e.active, " + selectKeyCols + " from " + entityName + " e";

        for (Object[] row : em.createQuery(jpql, Object[].class).getResultList()) {
            UUID id = (UUID) row[0];
            Boolean active = (Boolean) row[1];
            List<Object> key = Arrays.asList(Arrays.copyOfRange(row, 2, row.length));
            if (keyToId.putIfAbsent(key, id) != null) {
                log.warn("{}: duplicate key {} already in table, only the first row is updated", entityName, key);
            }
            if (Boolean.TRUE.equals(active)) {
                initialActiveIds.add(id);
            }
        }
        unseenTracker.reset(stepExecution.getJobExecutionId(), initialActiveIds);
        log.info("{}: {} existing keys loaded for matching", entityName, keyToId.size());
    }

    @Override
    public void write(Chunk<? extends E> chunk) {
        if (chunk.isEmpty()) {
            return;
        }
        // Deduplicate within this chunk (last row wins) so duplicate keys don't collide on insert.
        Map<List<Object>, E> deduped = new LinkedHashMap<>(chunk.size());
        for (E item : chunk) {
            List<Object> key = definition.businessKey().apply(item);
            if (!seenInFile.add(key)) {
                duplicates++;
            }
            deduped.put(key, item);
        }

        List<E> toInsert = new ArrayList<>();
        List<List<Object>> insertedKeys = new ArrayList<>();
        List<E> toUpdate = new ArrayList<>();

        for (Map.Entry<List<Object>, E> entry : deduped.entrySet()) {
            List<Object> key = entry.getKey();
            E item = entry.getValue();
            UUID id = keyToId.get(key);
            if (id == null) {
                toInsert.add(item);
                insertedKeys.add(key);
                inserted++;
            } else {
                item.setId(id);
                toUpdate.add(item);
                unseenTracker.markSeen(id);
                updated++;
            }
        }

        Session session = em.unwrap(Session.class);
        session.doWork(connection -> {
            try (StatelessSession stateless = sessionFactory.openStatelessSession(connection)) {
                stateless.setJdbcBatchSize(batchSize);
                if (!toInsert.isEmpty()) {
                    stateless.insertMultiple(toInsert);
                }
                if (!toUpdate.isEmpty()) {
                    stateless.updateMultiple(toUpdate);
                }
            }
        });

        for (int i = 0; i < toInsert.size(); i++) {
            keyToId.put(insertedKeys.get(i), toInsert.get(i).getId());
        }
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        stepExecution.getExecutionContext().putLong(INSERTED, inserted);
        stepExecution.getExecutionContext().putLong(UPDATED, updated);
        stepExecution.getExecutionContext().putLong(DUPLICATE_KEYS, duplicates);
        if (duplicates > 0) {
            log.warn("{}: {} rows used a composite key that already appeared earlier in the same file;"
                    + " the last row was kept", entityName, duplicates);
        }
        keyToId = null;
        seenInFile = null;
        return null;
    }
}
