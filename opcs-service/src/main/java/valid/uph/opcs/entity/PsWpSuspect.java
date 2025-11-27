package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_U_WP_SUSPECT entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_WP_SUSPECT", schema = "SYSADM")
public class PsWpSuspect {

    @Id
    @Column(name = "LOG_ID")
    private Long logId;

    @Column(name = "DESCR", length = 15)
    private String descr;

    @Column(name = "INSTITUTION", length = 5)
    private String institution;

    @Column(name = "CA_ID", length = 10)
    private String caId;

    @Column(name = "EMPLID", length = 11)
    private String emplid;

    @Column(name = "TRANSACTION_ID", length = 50)
    private String transactionId;

    @Column(name = "MSG_EVENT_DATA", length = 254)
    private String msgEventData;

    @Column(name = "RESPONSE_CODE", length = 4)
    private String responseCode;

    @Column(name = "URL", length = 254)
    private String url;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime dateTimeCreated;
}
