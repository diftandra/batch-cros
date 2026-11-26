package id.co.bca.crosbatch.batch;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Tracks active row IDs that existed before an UPSERT load step and were not matched in the file,
 * used to deactivate missing rows for entities that do not have a {@code load_execution_id} column.
 */
final class UnseenActiveTracker {

    private Long jobExecutionId;
    private Set<UUID> unseenIds = Set.of();

    synchronized void reset(Long jobExecutionId, Collection<UUID> initialActiveIds) {
        this.jobExecutionId = jobExecutionId;
        this.unseenIds = new HashSet<>(initialActiveIds);
    }

    synchronized void markSeen(UUID id) {
        unseenIds.remove(id);
    }

    synchronized Set<UUID> consume(Long jobExecutionId) {
        if (this.jobExecutionId == null || !this.jobExecutionId.equals(jobExecutionId)) {
            return Collections.emptySet();
        }
        Set<UUID> result = unseenIds;
        this.jobExecutionId = null;
        this.unseenIds = Set.of();
        return result;
    }
}
