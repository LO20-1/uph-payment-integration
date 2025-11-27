package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PS_U_SF_WP_REVERSL", schema = "SYSADM")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpReversal {

    @Id
    @Column(name = "LOG_ID", nullable = false)
    private Long logId;

    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplId;

    @Column(name = "TRANSACTION_ID", nullable = false, length = 50)
    private String transactionId;

    @Column(name = "RESPONSE_CODE", nullable = false, length = 4)
    private String responseCode;

    @Column(name = "DESCR254", nullable = false, length = 254)
    private String descr254;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime datetimeCreated;
}
