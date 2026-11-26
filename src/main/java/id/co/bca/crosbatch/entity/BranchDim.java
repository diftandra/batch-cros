package id.co.bca.crosbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "branch_dimension")
public class BranchDim implements CrosEntity {

    @Id
    @Column(name = "branch_key", nullable = false)
    private Integer branchKey;

    @Column(name = "branch_cd", length = 4)
    private String branchCd;

    @Column(name = "branch_shrt_nm", length = 4)
    private String branchShrtNm;

    @Column(name = "branch_name", length = 40)
    private String branchName;

    @Column(name = "branch_address1", length = 150)
    private String branchAddress1;

    @Column(name = "branch_address2", length = 40)
    private String branchAddress2;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "jabo_nonjabotabek", length = 1, columnDefinition = "bpchar(1)")
    private String jaboNonjabotabek;

    @Column(name = "kcu_cd", length = 4)
    private String kcuCd;

    @Column(name = "city_key")
    private Integer cityKey;

    @Column(name = "region_key")
    private Integer regionKey;

    @Column(name = "last_update_dt")
    private LocalDate lastUpdateDt;

    @Column(name = "business_load_dt")
    private LocalDate businessLoadDt;

    @Column(name = "strt_eff_dt")
    private LocalDate strtEffDt;

    @Column(name = "strt_end_dt")
    private LocalDate strtEndDt;

    @Column(name = "source_system", length = 3)
    private String sourceSystem;

    @Column(name = "phone", length = 100)
    private String phone;

    @Column(name = "contact_person", length = 75)
    private String contactPerson;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "region_batch", length = 1, columnDefinition = "bpchar(1)")
    private String regionBatch;

    @Column(name = "group_city", length = 50)
    private String groupCity;

    @Column(name = "branch_closed_dt")
    private LocalDate branchClosedDt;

    @Column(name = "ckk_cd", length = 4)
    private String ckkCd;

    @Column(name = "referral_cd", length = 4)
    private String referralCd;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "ruang_prioritas_ind", length = 1, columnDefinition = "bpchar(1)")
    private String ruangPrioritasInd;

    @Column(name = "region_key_dkk")
    private Integer regionKeyDkk;

    @Column(name = "timezone", length = 4)
    private String timezone;

    @Column(name = "geography", length = 30)
    private String geography;

    @Column(name = "central_kfkk", length = 30)
    private String centralKfkk;

    @Column(name = "flag_big_city", length = 1)
    private String flagBigCity;

    @Column(name = "cc_jabo_ind", length = 1)
    private String ccJaboInd;

    @Column(name = "cc_region_cd", length = 2)
    private String ccRegionCd;

    @Column(name = "center_id", length = 12)
    private String centerId;

    @Column(name = "depot_id", length = 12)
    private String depotId;

    @Column(name = "actv_dt")
    private LocalDate actvDt;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "trip_cd", length = 50)
    private String tripCd;

    @Column(name = "cit_vendor", length = 50)
    private String citVendor;

    @Column(name = "gl_region", length = 50)
    private String glRegion;

    @Column(name = "soa_cd", length = 50)
    private String soaCd;

    @Column(name = "class_id", length = 2)
    private String classId;

    @Column(name = "sla_profile_id", length = 12)
    private String slaProfileId;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "fax", length = 15)
    private String fax;

    @Column(name = "email", length = 80)
    private String email;

    @Column(name = "dati2_cd", length = 5)
    private String dati2Cd;

    @Column(name = "con_branch_cd", length = 10)
    private String conBranchCd;
}
