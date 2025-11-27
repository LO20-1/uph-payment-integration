package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * Payment Log entity class.
 */
@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Payment_Log")
public class PaymentLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Payment_log_id", nullable = false)
    private Long paymentLogId;

    @Column(name = "Trx_Seq_Number", nullable = false, length = 32)
    private String trxSeqNumber;

    @Column(name = "Event_Name", length = 50)
    private String eventName;

    @Column(name = "Time_Event", nullable = false)
    private LocalDateTime timeEvent;
}
