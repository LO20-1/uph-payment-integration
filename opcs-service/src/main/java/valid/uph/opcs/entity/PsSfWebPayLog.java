package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_U_SF_WEBPAY_LOG entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_WEBPAY_LOG", schema = "SYSADM")
public class PsSfWebPayLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LOG_ID", nullable = false)
    private Long logId;

    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "TRANSACTION_ID", nullable = false, length = 50)
    private String transactionId;

    @Column(name = "MSG_EVENT_DATA", nullable = false, length = 254)
    private String msgEventData;

    @Column(name = "RESPONSE_CODE", nullable = false, length = 4)
    private String responseCode;

    @Column(name = "URL", nullable = false, length = 254)
    private String url;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime datetimeCreated;
}
