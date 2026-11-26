package id.co.bca.crosbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "region_dimension")
public class RegionDim implements CrosEntity {

    @Column(name = "region_cd_new", length = 4)
    private String regionCdNew;

    @Id
    @Column(name = "region_key", nullable = false)
    private Integer regionKey;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "region_cd", length = 2, columnDefinition = "bpchar(2)")
    private String regionCd;

    @Column(name = "region_shrt_nm", length = 20)
    private String regionShrtNm;

    @Column(name = "region_lng_nm", length = 50)
    private String regionLngNm;

    @Column(name = "strt_eff_dt")
    private LocalDate strtEffDt;

    @Column(name = "strt_end_dt")
    private LocalDate strtEndDt;

    @Column(name = "last_update_dt")
    private LocalDate lastUpdateDt;

    @Column(name = "business_load_dt")
    private LocalDate businessLoadDt;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "source_system", length = 3, columnDefinition = "bpchar(3)")
    private String sourceSystem;
}
