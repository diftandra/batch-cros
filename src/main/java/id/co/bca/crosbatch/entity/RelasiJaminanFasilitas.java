package id.co.bca.crosbatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cros_relasi_jaminan_fasilitas")
public class RelasiJaminanFasilitas implements TglDataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cros_relasi_jaminan_fasilitas", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tgl_data")
    private LocalDate tglData;

    @Column(name = "cust_ln_curr_key")
    private Integer custLnCurrKey;

    @Column(name = "acct_ln_curr_key")
    private Integer acctLnCurrKey;

    @Column(name = "comm_curr_key")
    private Integer commCurrKey;

    @Column(name = "coll_curr_key")
    private Integer collCurrKey;
}
