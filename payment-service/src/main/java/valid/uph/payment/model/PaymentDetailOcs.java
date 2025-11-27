package valid.uph.payment.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "Payment_Detail_OCS")
public class PaymentDetailOcs {

    @Id
    @Column(name = "Trx_Seq_Number", length = 32)
    private String trxSeqNumber;

    @Column(name = "Student_id", length = 15)
    private String studentId;

    @Column(name = "JENJANG", length = 5)
    private String jenjang;

    @Column(name = "Piutang_ID", length = 10)
    private String piutangId;

    @Column(name = "Piutang_Sem", length = 10)
    private String piutangSem;

    @Column(name = "Piutang_Thn")
    private Integer piutangThn;

    @Column(name = "KD_PIUT", length = 20)
    private String kdPiut;

    @Column(name = "NM_PIUT", length = 100)
    private String nmPiut;

    @Column(name = "Piutang_AMT")
    private BigDecimal piutangAmt;

    @Column(name = "DUE_DATE")
    private LocalDateTime dueDate;

    @Column(name = "Saldo_Piutang")
    private BigDecimal saldoPiutang;

    @Column(name = "SEM_AKD", length = 10)
    private String semAkd;

    @Column(name = "THN_AKD")
    private Integer thnAkd;

    @Column(name = "emplid", length = 20)
    private String emplid;
}
