package id.co.bca.crosbatch.entity;

import java.time.LocalDate;

/** Contract for SNAPSHOT tables that identify their period via {@code tgl_data} instead of {@code periode}. */
public interface TglDataEntity extends CrosEntity {

    LocalDate getTglData();
}
