package id.co.bca.crosbatch.batch;

import id.co.bca.crosbatch.config.CrosBatchProperties;
import id.co.bca.crosbatch.entity.ActiveEntity;
import id.co.bca.crosbatch.entity.CrosEntity;
import id.co.bca.crosbatch.file.FileDefinition;
import id.co.bca.crosbatch.file.FileParseException;
import id.co.bca.crosbatch.file.Row;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import java.time.LocalDate;
import java.time.YearMonth;

/**
 * Converts a {@link Row} into its entity, validates {@code TGL_DATA} against the job period, and
 * marks UPSERT rows active. Blank lines are filtered out.
 */
public class CrosItemProcessor<E extends CrosEntity> implements ItemProcessor<Row, E>, StepExecutionListener {

    private final FileDefinition<E> definition;
    private final CrosBatchProperties.FileConfig fileConfig;
    private final CrosFileLocator locator;
    private YearMonth periodMonth;
    private String fileName;
    private Boolean hasTglData;

    public CrosItemProcessor(FileDefinition<E> definition, CrosBatchProperties.FileConfig fileConfig,
                             CrosFileLocator locator) {
        this.definition = definition;
        this.fileConfig = fileConfig;
        this.locator = locator;
    }

    @Override
    public void beforeStep(StepExecution stepExecution) {
        String period = CrosFileLocator.period(stepExecution);
        this.periodMonth = locator.parse(period);
        this.fileName = locator.resolvedFileName(fileConfig);
        this.hasTglData = null;
    }

    @Override
    public E process(Row row) {
        if (row.isBlank()) {
            return null;
        }
        E entity;
        try {
            entity = definition.mapper().apply(row);
        } catch (RuntimeException e) {
            throw new FileParseException(fileName, row.getLineNumber(), e.getMessage(), e);
        }
        if (hasTglData == null) {
            hasTglData = row.has(PeriodDetector.TGL_DATA);
        }
        if (hasTglData) {
            LocalDate tglData = row.date(PeriodDetector.TGL_DATA);
            if (tglData == null || !YearMonth.from(tglData).equals(periodMonth)) {
                throw new FileParseException(fileName, row.getLineNumber(), "TGL_DATA " + tglData
                        + " is not in the job period " + periodMonth, null);
            }
        }
        if (entity instanceof ActiveEntity active) {
            active.setActive(Boolean.TRUE);
        }
        return entity;
    }
}
