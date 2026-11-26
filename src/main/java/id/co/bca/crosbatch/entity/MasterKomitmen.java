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
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cros_master_komitmen")
public class MasterKomitmen implements ActiveEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_master_komitmen", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tgl_data", columnDefinition = "timestamp(0)")
    private LocalDateTime tglData;

    @Column(name = "cust_ln_curr_key")
    private Integer custLnCurrKey;

    @Column(name = "acct_ln_curr_key")
    private Integer acctLnCurrKey;

    @Column(name = "comm_curr_key")
    private Integer commCurrKey;

    @Column(name = "product_sub_type_key")
    private Integer productSubTypeKey;

    @Column(name = "fac_ln_seg_key")
    private Integer facLnSegKey;

    @Column(name = "collect_key")
    private Integer collectKey;

    @Column(name = "acct_region_key")
    private Integer acctRegionKey;

    @Column(name = "acct_kcu_key")
    private Integer acctKcuKey;

    @Column(name = "kode_kanwil", length = 50)
    private String kodeKanwil;

    @Column(name = "kode_kcu", length = 40)
    private String kodeKcu;

    @Column(name = "no_rekening_pinjaman", length = 11)
    private String noRekeningPinjaman;

    @Column(name = "no_komitmen", length = 6)
    private String noKomitmen;

    @Column(name = "tgl_buka_komitmen", columnDefinition = "timestamp(0)")
    private LocalDateTime tglBukaKomitmen;

    @Column(name = "tgl_tutup_komitmen", columnDefinition = "timestamp(0)")
    private LocalDateTime tglTutupKomitmen;

    @Column(name = "kategori_kredit", length = 10)
    private String kategoriKredit;

    @Column(name = "tipe_produk", length = 50)
    private String tipeProduk;

    @Column(name = "kode_produk", length = 25)
    private String kodeProduk;

    @Column(name = "nama_produk", length = 100)
    private String namaProduk;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "mata_uang", length = 3, columnDefinition = "bpchar(3)")
    private String mataUang;

    @Column(name = "plafond_ocur", precision = 23, scale = 2)
    private BigDecimal plafondOcur;

    @Column(name = "plafond_idr", precision = 23, scale = 2)
    private BigDecimal plafondIdr;

    @Column(name = "balance_ocur", precision = 23, scale = 2)
    private BigDecimal balanceOcur;

    @Column(name = "balance_idr", precision = 23, scale = 2)
    private BigDecimal balanceIdr;

    @Column(name = "bunga_ocur", precision = 23, scale = 2)
    private BigDecimal bungaOcur;

    @Column(name = "bunga_idr", precision = 23, scale = 2)
    private BigDecimal bungaIdr;

    @Column(name = "denda_ocur", precision = 23, scale = 2)
    private BigDecimal dendaOcur;

    @Column(name = "denda_idr", precision = 23, scale = 2)
    private BigDecimal dendaIdr;

    @Column(name = "balance_ocur_hb", precision = 23, scale = 2)
    private BigDecimal balanceOcurHb;

    @Column(name = "balance_idr_hb", precision = 23, scale = 2)
    private BigDecimal balanceIdrHb;

    @Column(name = "bunga_ocur_hb", precision = 23, scale = 2)
    private BigDecimal bungaOcurHb;

    @Column(name = "bunga_idr_hb", precision = 23, scale = 2)
    private BigDecimal bungaIdrHb;

    @Column(name = "denda_ocur_hb", precision = 23, scale = 2)
    private BigDecimal dendaOcurHb;

    @Column(name = "denda_idr_hb", precision = 23, scale = 2)
    private BigDecimal dendaIdrHb;

    @Column(name = "tgl_hb", columnDefinition = "timestamp(0)")
    private LocalDateTime tglHb;

    @Column(name = "balance_ocur_ht", precision = 23, scale = 2)
    private BigDecimal balanceOcurHt;

    @Column(name = "balance_idr_ht", precision = 23, scale = 2)
    private BigDecimal balanceIdrHt;

    @Column(name = "bunga_ocur_ht", precision = 23, scale = 2)
    private BigDecimal bungaOcurHt;

    @Column(name = "bunga_idr_ht", precision = 23, scale = 2)
    private BigDecimal bungaIdrHt;

    @Column(name = "denda_ocur_ht", precision = 23, scale = 2)
    private BigDecimal dendaOcurHt;

    @Column(name = "denda_idr_ht", precision = 23, scale = 2)
    private BigDecimal dendaIdrHt;

    @Column(name = "tgl_ht", columnDefinition = "timestamp(0)")
    private LocalDateTime tglHt;

    @Column(name = "ppap", precision = 23, scale = 2)
    private BigDecimal ppap;

    @Column(name = "posisi_data_ppap")
    private LocalDate posisiDataPpap;

    @Column(name = "ckpn", precision = 23, scale = 2)
    private BigDecimal ckpn;

    @Column(name = "posisi_data_ckpn")
    private LocalDate posisiDataCkpn;

    @Column(name = "hari_tunggakan")
    private Integer hariTunggakan;

    @Column(name = "is_restrukturisasi")
    private Integer isRestrukturisasi;

    @Column(name = "kode_restrukturisasi", length = 2)
    private String kodeRestrukturisasi;

    @Column(name = "flag_hb")
    private Integer flagHb;

    @Column(name = "is_active")
    private Boolean active;
}
