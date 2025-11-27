package valid.uph.payment.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Reversal_Fail_Trx")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReversalFailTrx {

    @Id
    @Column(name = "Trx_Seq_Number")
    private String trxSeqNumber; 

    @Column(name = "Reversal_By_Process_Rekap")
    private boolean reversalByProcessRekap; 

    @Column(name = "Respon_Code")
    private String responCode;

    @Column(name = "Reversal_Date")
    private LocalDateTime reversalDate;
}
