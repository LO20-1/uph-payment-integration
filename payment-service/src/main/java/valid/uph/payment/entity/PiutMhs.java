package valid.uph.payment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PIUTMHS", schema = "dbo") // Schema specified
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PiutMhs {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PIUTMHS")
    private Integer id;

    @Column(name = "NIM", nullable = false, length = 15)
    private String nim;

    @Column(name = "THN_AKD", nullable = false, length = 4)
    private String tahunAkademik;

    @Column(name = "NO_SLIP", length = 10)
    private String noSlip;

    @Column(name = "KD_JUR", nullable = false, length = 5)
    private String kodeJurusan;

    @Column(name = "NO_PES", length = 15)
    private String noPeserta;

    @Column(name = "SEM_AKD", nullable = false, length = 1)
    private String semesterAkademik;

    @Column(name = "KD_PIUT", nullable = false, length = 1)
    private String kodePiutang;

    @Column(name = "URUT_CICIL", length = 1)
    private String urutCicilan;

    @Column(name = "RP", nullable = false)
    private BigDecimal rp;  // money type is mapped to BigDecimal

    @Column(name = "TGL")
    private LocalDateTime tanggal;

    @Column(name = "SIGN_LUNAS", length = 1)
    private String signLunas;

    @Column(name = "TGL_SIGN")
    private LocalDateTime tanggalSign;

    @Column(name = "DISC", length = 1)
    private String diskon;

    @Column(name = "DENDA", length = 1)
    private String denda;

    @Column(name = "KD_KMPS", length = 1)
    private String kodeKampus;

    @Column(name = "DELETED", nullable = false)
    private Boolean deleted;
}
