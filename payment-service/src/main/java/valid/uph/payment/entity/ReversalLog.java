package valid.uph.payment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Reversal_Log", schema = "dbo")
public class ReversalLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Reversal_log_id", nullable = false)
    private Long reversalLogId;

    @Column(name = "Trx_Seq_Number", nullable = false, length = 32)
    private String trxSeqNumber;

    @Column(name = "Event_Name", length = 50)
    private String eventName;

    @Column(name = "Time_Event", nullable = false)
    private LocalDateTime timeEvent;
}
