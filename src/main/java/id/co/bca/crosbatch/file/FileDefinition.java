package id.co.bca.crosbatch.file;

import id.co.bca.crosbatch.entity.ActiveEntity;
import id.co.bca.crosbatch.entity.CrosEntity;

import java.util.List;
import java.util.function.Function;

/**
 * How one file type is loaded.
 *
 * @param entityClass  target JPA entity
 * @param mapper       converts a file row into a new entity
 * @param mode         UPSERT or SNAPSHOT
 * @param businessKey  composite key extractor for {@link LoadMode#UPSERT}; {@code null} for {@link LoadMode#SNAPSHOT}
 * @param keyFields    JPQL field names matching {@code businessKey} order for lightweight key-only preload
 */
public record FileDefinition<E extends CrosEntity>(
        Class<E> entityClass,
        Function<Row, E> mapper,
        LoadMode mode,
        Function<E, List<Object>> businessKey,
        List<String> keyFields) {

    public enum LoadMode {
        /**
         * Match on the composite key: update the existing row, otherwise insert. Rows whose key is
         * not in the current file are set to is_active = false.
         */
        UPSERT,
        /** Replace rows of the current period (or full snapshot), then insert the file. */
        SNAPSHOT
    }

    public static <E extends ActiveEntity> FileDefinition<E> upsert(
            Class<E> entityClass, Function<Row, E> mapper,
            Function<E, List<Object>> businessKey, List<String> keyFields) {
        return new FileDefinition<>(entityClass, mapper, LoadMode.UPSERT, businessKey, keyFields);
    }

    public static <E extends CrosEntity> FileDefinition<E> snapshot(Class<E> entityClass, Function<Row, E> mapper) {
        return new FileDefinition<>(entityClass, mapper, LoadMode.SNAPSHOT, null, List.of());
    }
}
