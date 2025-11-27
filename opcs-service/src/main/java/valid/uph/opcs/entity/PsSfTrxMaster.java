package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_U_SF_TRX_MASTER entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_TRX_MASTER", schema = "SYSADM")
public class PsSfTrxMaster {

    @Id
    @Column(name = "TRANSACTION_ID", nullable = false, length = 50)
    private String transactionId;

    @Column(name = "BUSINESS_UNIT", nullable = false, length = 5)
    private String businessUnit;

    @Column(name = "ACAD_CAREER", nullable = false, length = 4)
    private String acadCareer;

    @Column(name = "ACAD_PROG", nullable = false, length = 5)
    private String acadProg;

    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplId;

    @Column(name = "NAME", nullable = false, length = 50)
    private String name;

    @Column(name = "EMAIL_ADDR", nullable = false, length = 70)
    private String emailAddr;

    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "U_PAYMENT_CHANNEL", nullable = false)
    private Long paymentChannel;

    @Column(name = "U_PAYMTHD_CATEGORY", nullable = false, length = 4)
    private String paymentMethodCategory;

    @Column(name = "U_PAYMTHD_ID", nullable = false, length = 10)
    private String paymentMethodId;

    @Column(name = "CATEGORY_CD2", nullable = false, length = 10)
    private String categoryCd2;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime datetimeCreated;
}
