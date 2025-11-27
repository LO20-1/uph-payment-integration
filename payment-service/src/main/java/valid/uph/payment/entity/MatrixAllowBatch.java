package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Matrix Allow Batch entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Matrix_Allow_Batch")
@IdClass(MatrixAllowBatchId.class)
public class MatrixAllowBatch {

    @Id
    @Column(name = "CA_ID", length = 10, nullable = false)
    private String caId;

    @Id
    @Column(name = "Channel_Code", length = 4, nullable = false)
    private String channelCode;

    @Column(name = "Allow_Payment_Batch")
    private Short allowPaymentBatch;

    @Id
    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Id
    @Column(name = "End_Effective_Date", nullable = false)
    private LocalDateTime endEffectiveDate;

    @Column(name = "Input_By", length = 30)
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By", length = 30)
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}