package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * Last Payment entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Last_Payment")
public class LastPayment {

    @Column(name = "Last_Payment_Date")
    private LocalDateTime lastPaymentDate;

    @Id
    @Column(name = "Last_Trx_Seq_Number", length = 32)
    private String lastTrxSeqNumber;
}
