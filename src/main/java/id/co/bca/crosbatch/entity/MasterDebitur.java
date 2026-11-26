package id.co.bca.crosbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cros_master_debitur")
public class MasterDebitur implements ActiveEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_master_debitur", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tgl_data")
    private LocalDate tglData;

    @Column(name = "cust_ln_curr_key")
    private Integer custLnCurrKey;

    @Column(name = "collect_key")
    private Integer collectKey;

    @Column(name = "acct_region_key")
    private Integer acctRegionKey;

    @Column(name = "acct_kcu_key")
    private Integer acctKcuKey;

    @Column(name = "cin", length = 11)
    private String cin;

    @Column(name = "nama_debitur", length = 40)
    private String namaDebitur;

    @Column(name = "tgl_menjadi_nasabah")
    private LocalDate tglMenjadiNasabah;

    @Column(name = "tgl_menjadi_debitur")
    private LocalDate tglMenjadiDebitur;

    @Column(name = "no_grup", length = 11)
    private String noGrup;

    @Column(name = "nama_grup", length = 40)
    private String namaGrup;

    @Column(name = "sektor_ekonomi", length = 150)
    private String sektorEkonomi;

    @Column(name = "kategori_debitur", length = 10)
    private String kategoriDebitur;

    @Column(name = "kode_kanwil", length = 50)
    private String kodeKanwil;

    @Column(name = "kode_kcu", length = 40)
    private String kodeKcu;

    @Column(name = "kategori_kredit", length = 10)
    private String kategoriKredit;

    @Column(name = "flag_hb")
    private Integer flagHb;

    @Column(name = "balance_idr", precision = 23, scale = 2)
    private BigDecimal balanceIdr;

    @Column(name = "hari_tunggakan")
    private Integer hariTunggakan;

    @Column(name = "is_active")
    private Boolean active;
}
