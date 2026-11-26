package id.co.bca.crosbatch.entity;

/** Contract for UPSERT tables that track active status per composite key. */
public interface ActiveEntity extends CrosEntity {

    Boolean getActive();

    void setActive(Boolean active);
}
