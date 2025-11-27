package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Payment Detail Transaction entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Payment_Detail_Trx")
public class PaymentDetailTrx {

    @Id
    @Column(name = "Trx_Seq_Number", nullable = false, length = 32)
    private String trxSeqNumber;

    @Column(name = "Piutang_ID", nullable = false)
    private Long piutangId;
}
