package id.co.bca.crosbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cros_jaminan_debitur")
public class JaminanDebitur implements ActiveEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_jaminan_debitur", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tgl_data")
    private LocalDate tglData;

    @Column(name = "cust_ln_curr_key")
    private Integer custLnCurrKey;

    @Column(name = "coll_curr_key")
    private Integer collCurrKey;

    @Column(name = "no_collateral", length = 12)
    private String noCollateral;

    @Column(name = "tipe_jaminan", length = 50)
    private String tipeJaminan;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "mata_uang", length = 3, columnDefinition = "bpchar(3)")
    private String mataUang;

    @Column(name = "deskripsi_jaminan", columnDefinition = "varchar")
    private String deskripsiJaminan;

    @Column(name = "nilai_pasar_ocur", precision = 23, scale = 2)
    private BigDecimal nilaiPasarOcur;

    @Column(name = "nilai_pasar_idr", precision = 23, scale = 2)
    private BigDecimal nilaiPasarIdr;

    @Column(name = "nilai_taksasi_ocur", precision = 23, scale = 2)
    private BigDecimal nilaiTaksasiOcur;

    @Column(name = "nilai_taksasi_idr", precision = 23, scale = 2)
    private BigDecimal nilaiTaksasiIdr;

    @Column(name = "nilai_hak_tanggungan_ocur", precision = 23, scale = 2)
    private BigDecimal nilaiHakTanggunganOcur;

    @Column(name = "nilai_hak_tanggungan_idr", precision = 23, scale = 2)
    private BigDecimal nilaiHakTanggunganIdr;

    @Column(name = "nilai_likuidasi_ocur", precision = 23, scale = 2)
    private BigDecimal nilaiLikuidasiOcur;

    @Column(name = "nilai_likuidasi_idr", precision = 23, scale = 2)
    private BigDecimal nilaiLikuidasiIdr;

    @Column(name = "solid_non_solid", length = 9)
    private String solidNonSolid;

    @Column(name = "tgl_bap")
    private LocalDate tglBap;

    @Column(name = "is_active")
    private Boolean active;

    @Column(name = "coll_currency_key")
    private Integer collCurrencyKey;
}
