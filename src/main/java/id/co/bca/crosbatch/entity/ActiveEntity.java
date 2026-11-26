package id.co.bca.crosbatch.entity;

import java.util.UUID;

/** Contract for UPSERT tables that track active status per composite key. */
public interface ActiveEntity extends CrosEntity {

    UUID getId();

    void setId(UUID id);

    Boolean getActive();

    void setActive(Boolean active);
}
