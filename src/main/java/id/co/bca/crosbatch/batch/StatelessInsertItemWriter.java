package id.co.bca.crosbatch.batch;

import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;

/**
 * High-throughput writer for SNAPSHOT tables using Hibernate {@link StatelessSession} inside the
 * active Spring transaction (batched JDBC inserts with no 1st-level cache or dirty checking).
 */
public class StatelessInsertItemWriter<E> implements ItemWriter<E> {

    private final EntityManager em;
    private final SessionFactory sessionFactory;
    private final int batchSize;

    public StatelessInsertItemWriter(EntityManager em, SessionFactory sessionFactory, int batchSize) {
        this.em = em;
        this.sessionFactory = sessionFactory;
        this.batchSize = batchSize;
    }

    @Override
    public void write(Chunk<? extends E> chunk) {
        if (chunk.isEmpty()) {
            return;
        }
        Session session = em.unwrap(Session.class);
        session.doWork(connection -> {
            try (StatelessSession stateless = sessionFactory.openStatelessSession(connection)) {
                stateless.setJdbcBatchSize(batchSize);
                stateless.insertMultiple(chunk.getItems());
            }
        });
    }
}
