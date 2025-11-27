package valid.uph.payment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Reversal_Log_By_User")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReversalLogByUser {

    @Id
    @Column(name = "Trx_Seq_Number")
    private String trxSeqNumber; 

    @Column(name = "Reversal_Date")
    private LocalDateTime reversalDate; 

    @Column(name = "Reversal_By")
    private String reversalBy; 

    @Column(name = "Reversal_RC")
    private String reversalRc; 
}

