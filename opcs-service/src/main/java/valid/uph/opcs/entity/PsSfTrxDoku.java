package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsSfTrxDokuId;

@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_TRX_DOKU", schema = "SYSADM")
@IdClass(PsSfTrxDokuId.class)
public class PsSfTrxDoku {

    @Id
    @Column(name = "TRANSACTION_ID", nullable = false, length = 50)
    private String transactionId;

    @Id
    @Column(name = "EFFDT", nullable = false)
    private LocalDateTime effectiveDate;

    @Id
    @Column(name = "EFFSEQ", nullable = false)
    private Long effectiveSequence;

    @Id
    @Column(name = "U_WORDS", nullable = false, length = 200)
    private String words;

    @Column(name = "AMOUNT", nullable = false, precision = 18, scale = 3)
    private BigDecimal amount;

    @Column(name = "FROM_AMOUNT", nullable = false, precision = 18, scale = 3)
    private BigDecimal fromAmount;

    @Column(name = "AMOUNT_DIFF", nullable = false, precision = 10, scale = 2)
    private BigDecimal amountDiff;

    @Column(name = "U_INST_ACQUIRER", nullable = false, length = 4)
    private String institutionAcquirer;

    @Column(name = "U_TENOR", nullable = false, length = 3)
    private String tenor;

    @Column(name = "U_PROMOID", nullable = false, length = 4)
    private String promoId;

    @Column(name = "STATUS_LABEL", nullable = false, length = 1)
    private String statusLabel;

    @Column(name = "RESPONSE_CODE", nullable = false, length = 4)
    private String responseCode;

    @Column(name = "APPROVAL_CODE", nullable = false, length = 50)
    private String approvalCode;

    @Column(name = "RESULTMSG", nullable = false, length = 20)
    private String resultMessage;

    @Column(name = "U_PAYMENT_CHANNEL", nullable = false)
    private Long paymentChannel;

    @Column(name = "PAYMENT_CODE", nullable = false, length = 20)
    private String paymentCode;

    @Column(name = "U_SESSION_ID", nullable = false, length = 48)
    private String sessionId;

    @Column(name = "BANK_NM", nullable = false, length = 40)
    private String bankName;

    @Column(name = "U_CREDITCARD", nullable = false, length = 16)
    private String creditCard;

    @Column(name = "PAYMENT_DATETIME")
    private LocalDateTime paymentDateTime;

    @Column(name = "VERIFYID", nullable = false, length = 30)
    private String verifyId;

    @Column(name = "SCORE_1", nullable = false)
    private Long score;

    @Column(name = "VERIFY_STATUS", nullable = false, length = 10)
    private String verifyStatus;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime datetimeCreated;
}
