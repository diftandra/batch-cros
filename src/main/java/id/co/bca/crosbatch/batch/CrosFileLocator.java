package id.co.bca.crosbatch.batch;

import id.co.bca.crosbatch.config.CrosBatchProperties;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

/** Resolves input files by prefix (regardless of suffix/pattern) and converts the period parameter to dates. */
@Component
public class CrosFileLocator {

    /** Identifying job parameter holding the period, e.g. "112025". */
    public static final String PERIOD_PARAM = "period";

    private final CrosBatchProperties props;
    private final DateTimeFormatter periodFormat;

    public CrosFileLocator(CrosBatchProperties props) {
        this.props = props;
        this.periodFormat = DateTimeFormatter.ofPattern(props.getPeriodFormat());
    }

    public static String period(StepExecution stepExecution) {
        String period = stepExecution.getJobExecution().getJobParameters().getString(PERIOD_PARAM);
        if (period == null) {
            throw new IllegalStateException("job parameter '" + PERIOD_PARAM + "' is missing");
        }
        return period;
    }

    public Path inputDir() {
        return props.getInputDir();
    }

    public String filePrefix(CrosBatchProperties.FileConfig file) {
        return file.getPrefix();
    }

    /**
     * Finds the input file whose name starts with {@code file.getPrefix()} (case-insensitive),
     * regardless of suffix or extension. Fails if more than one file matches the same prefix.
     */
    public Optional<Path> findInputFile(CrosBatchProperties.FileConfig file) {
        Path dir = props.getInputDir();
        if (!Files.isDirectory(dir)) {
            return Optional.empty();
        }
        String prefix = file.getPrefix().toUpperCase(Locale.ROOT);
        List<Path> matches;
        try (Stream<Path> stream = Files.list(dir)) {
            matches = stream
                    .filter(Files::isRegularFile)
                    .filter(p -> {
                        String name = p.getFileName().toString();
                        return !name.startsWith(".") && name.toUpperCase(Locale.ROOT).startsWith(prefix);
                    })
                    .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("cannot list " + dir, e);
        }
        if (matches.isEmpty()) {
            return Optional.empty();
        }
        if (matches.size() > 1) {
            List<String> names = matches.stream().map(p -> p.getFileName().toString()).toList();
            throw new IllegalStateException("multiple files match prefix " + file.getPrefix() + " in "
                    + dir.toAbsolutePath() + ": " + names);
        }
        return Optional.of(matches.get(0));
    }

    public Path inputFile(CrosBatchProperties.FileConfig file) {
        return findInputFile(file).orElseThrow(() ->
                new IllegalStateException(file.getPrefix() + "* not found in " + props.getInputDir().toAbsolutePath()));
    }

    /** Actual matched file name if present in inputDir, otherwise {@code <prefix>*}. */
    public String resolvedFileName(CrosBatchProperties.FileConfig file) {
        return findInputFile(file)
                .map(p -> p.getFileName().toString())
                .orElseGet(() -> file.getPrefix() + "*");
    }

    /** First day of the period month. */
    public LocalDate periode(String period) {
        return YearMonth.parse(period, periodFormat).atDay(1);
    }

    public YearMonth parse(String period) {
        return YearMonth.parse(period, periodFormat);
    }

    public String format(YearMonth yearMonth) {
        return yearMonth.format(periodFormat);
    }
}
