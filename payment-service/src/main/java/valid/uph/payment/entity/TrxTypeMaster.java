package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Trx Type Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Trx_Type_Master")
@IdClass(TrxTypeMasterId.class) // Use a composite key class
public class TrxTypeMaster {

    @Id
    @Column(name = "Trx_Type_ID", nullable = false, length = 3)
    private String trxTypeId;

    @Id
    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Id
    @Column(name = "End_Effective_Date", nullable = false)
    private LocalDateTime endEffectiveDate;

    @Column(name = "Trx_Type_Name", length = 50)
    private String trxTypeName;

    @Column(name = "Fix_Amount")
    private Boolean fixAmount;

    @Column(name = "Trx_Amount")
    private BigDecimal trxAmount;

    @Column(name = "Input_By", length = 30)
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By", length = 30)
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
