package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * Reversal Transaction entity class.
 */
@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Reversal_Trx")
public class ReversalTrx {

    @Id
    @Column(name = "Trx_Seq_Number", nullable = false, length = 32)
    private String trxSeqNumber;

    @Column(name = "Reversal_By_Process_Rekap")
    private Boolean reversalByProcessRekap;

    @Column(name = "Respon_Code", length = 3)
    private String responCode;

    @Column(name = "Reversal_Date")
    private LocalDateTime reversalDate;
}
