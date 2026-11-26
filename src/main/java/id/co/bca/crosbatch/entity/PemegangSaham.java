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
@Table(name = "cros_pemegang_saham")
public class PemegangSaham implements TglDataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_pemegang_saham", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tgl_data")
    private LocalDate tglData;

    @Column(name = "cust_ln_curr_key")
    private Integer custLnCurrKey;

    @Column(name = "nama_pemegang_saham", length = 30)
    private String namaPemegangSaham;

    @Column(name = "pengurus_pemilik_saham_ind", length = 50)
    private String pengurusPemilikSahamInd;

    @Column(name = "owner_share", precision = 23, scale = 2)
    private BigDecimal ownerShare;
}
