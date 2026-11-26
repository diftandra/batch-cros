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
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cros_npl")
public class Npl implements CrosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_npl", nullable = false, updatable = false)
    private UUID id;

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

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "mata_uang", length = 3, columnDefinition = "bpchar(3)")
    private String mataUang;

    @Column(name = "acct_region_key")
    private Integer acctRegionKey;

    @Column(name = "acct_kcu_key")
    private Integer acctKcuKey;

    @Column(name = "no_rekening_pinjaman", length = 11)
    private String noRekeningPinjaman;

    @Column(name = "no_komitmen", length = 6)
    private String noKomitmen;

    @Column(name = "tipe_produk", length = 50)
    private String tipeProduk;

    @Column(name = "kode_produk", length = 25)
    private String kodeProduk;

    @Column(name = "nama_produk", length = 100)
    private String namaProduk;

    @Column(name = "npl_date", columnDefinition = "timestamp(0)")
    private LocalDateTime nplDate;

    @Column(name = "npl_balance_ocur", precision = 23, scale = 2)
    private BigDecimal nplBalanceOcur;

    @Column(name = "npl_balance_idr", precision = 23, scale = 2)
    private BigDecimal nplBalanceIdr;

    @Column(name = "npl_bunga_ocur", precision = 23, scale = 2)
    private BigDecimal nplBungaOcur;

    @Column(name = "npl_bunga_idr", precision = 23, scale = 2)
    private BigDecimal nplBungaIdr;

    @Column(name = "npl_denda_ocur", precision = 23, scale = 2)
    private BigDecimal nplDendaOcur;

    @Column(name = "npl_denda_idr", precision = 23, scale = 2)
    private BigDecimal nplDendaIdr;

    @Column(name = "col_3_date", columnDefinition = "timestamp(0)")
    private LocalDateTime col3Date;

    @Column(name = "col_3_balance_ocur", precision = 23, scale = 2)
    private BigDecimal col3BalanceOcur;

    @Column(name = "col_3_balance_idr", precision = 23, scale = 2)
    private BigDecimal col3BalanceIdr;

    @Column(name = "col_3_bunga_ocur", precision = 23, scale = 2)
    private BigDecimal col3BungaOcur;

    @Column(name = "col_3_bunga_idr", precision = 23, scale = 2)
    private BigDecimal col3BungaIdr;

    @Column(name = "col_3_denda_ocur", precision = 23, scale = 2)
    private BigDecimal col3DendaOcur;

    @Column(name = "col_3_denda_idr", precision = 23, scale = 2)
    private BigDecimal col3DendaIdr;

    @Column(name = "col_4_date", columnDefinition = "timestamp(0)")
    private LocalDateTime col4Date;

    @Column(name = "col_4_balance_ocur", precision = 23, scale = 2)
    private BigDecimal col4BalanceOcur;

    @Column(name = "col_4_balance_idr", precision = 23, scale = 2)
    private BigDecimal col4BalanceIdr;

    @Column(name = "col_4_bunga_ocur", precision = 23, scale = 2)
    private BigDecimal col4BungaOcur;

    @Column(name = "col_4_bunga_idr", precision = 23, scale = 2)
    private BigDecimal col4BungaIdr;

    @Column(name = "col_4_denda_ocur", precision = 23, scale = 2)
    private BigDecimal col4DendaOcur;

    @Column(name = "col_4_denda_idr", precision = 23, scale = 2)
    private BigDecimal col4DendaIdr;

    @Column(name = "col_5_date", columnDefinition = "timestamp(0)")
    private LocalDateTime col5Date;

    @Column(name = "col_5_balance_ocur", precision = 23, scale = 2)
    private BigDecimal col5BalanceOcur;

    @Column(name = "col_5_balance_idr", precision = 23, scale = 2)
    private BigDecimal col5BalanceIdr;

    @Column(name = "col_5_bunga_ocur", precision = 23, scale = 2)
    private BigDecimal col5BungaOcur;

    @Column(name = "col_5_bunga_idr", precision = 23, scale = 2)
    private BigDecimal col5BungaIdr;

    @Column(name = "col_5_denda_ocur", precision = 23, scale = 2)
    private BigDecimal col5DendaOcur;

    @Column(name = "col_5_denda_idr", precision = 23, scale = 2)
    private BigDecimal col5DendaIdr;

    @Column(name = "curr_key")
    private Integer currKey;
}
