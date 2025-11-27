package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * OPCS Kuota entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "OPCS_KUOTA")
public class OPCSKuota {

    @Id
    @Column(name = "AREA_CODE", nullable = false, length = 3)
    private String areaCode;

    @Column(name = "ACAD_PROG", nullable = false, length = 15)
    private String acadProg;

    @Column(name = "STRM", nullable = false, length = 10)
    private String strm;

    @Column(name = "KUOTA_AWAL")
    private Integer kuotaAwal;

    @Column(name = "KUOTA_AS_OFF")
    private java.time.LocalDateTime kuotaAsOff;

    @Column(name = "KUOTA_CUR")
    private Integer kuotaCur;
}
