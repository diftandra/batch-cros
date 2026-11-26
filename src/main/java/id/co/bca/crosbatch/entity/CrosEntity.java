package id.co.bca.crosbatch.entity;

import java.util.UUID;

/** Common contract for every CROS JPA entity. */
public interface CrosEntity {

    UUID getId();

    void setId(UUID id);
}
