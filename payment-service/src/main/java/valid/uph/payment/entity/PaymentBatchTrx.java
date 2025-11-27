package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Payment Batch Transaction entity class.
 */
@Getter
@Setter
@Builder
@Entity
@Table(name = "Payment_Batch_Trx")
@NoArgsConstructor
@AllArgsConstructor
public class PaymentBatchTrx {

    @Id
    @Size(max = 32)
    @NotNull
    @Column(name = "Trx_Seq_Number", nullable = false, length = 32, columnDefinition = "varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String trxSeqNumber;

    @NotNull
    @Size(max = 20)
    @Column(name = "EMPLID", nullable = false, length = 20, columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String emplId;

    @NotNull
    @Column(name = "TRX_AMOUNT", nullable = false, columnDefinition = "money")
    private BigDecimal trxAmount;

    @NotNull
    @Size(max = 15)
    @Column(name = "SOFI_CODE", nullable = false, length = 15, columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String sofiCode;

    @NotNull
    @Column(name = "Payment_date", nullable = false)
    private LocalDateTime paymentDate;

    @NotNull
    @Size(max = 2)
    @Column(name = "Original_Respon_Code", nullable = false, length = 2, columnDefinition = "varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String originalResponCode;

    @Size(max = 30)
    @Column(name = "Last_Action", length = 30, columnDefinition = "varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String lastAction;

    @Column(name = "Last_Payment_Batch_Process_Log_Id", columnDefinition = "numeric(17,2)")
    private BigDecimal lastPaymentBatchProcessLogId;

    @Size(max = 10)
    @Column(name = "Last_Respon_Code", length = 10, columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String lastResponCode;

    @Column(name = "Number_Retry_Posting")
    private Integer numberRetryPosting;
}
