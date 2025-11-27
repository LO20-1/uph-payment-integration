package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Student Type Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Student_Type_Master")
public class StudentTypeMaster {

    @Id
    @Column(name = "Student_Type_Id", nullable = false)
    private String studentTypeId;

    @Column(name = "Student_Type_Name", length = 30)
    private String studentTypeName;

    @Column(name = "Check_Life_Year_Entry")
    private Boolean checkLifeYearEntry;

    @Column(name = "Life_Year_Entry")
    private Short lifeYearEntry;

    @Column(name = "Min_Trx_Amount")
    private BigDecimal minTrxAmount;

    @Column(name = "Max_Trx_Amount")
    private BigDecimal maxTrxAmount;

    @Column(name = "Bypass_Min_Amount_Trx")
    private BigDecimal byPassMinAmountTrx;

    @Column(name = "Fee_Min_Amt_Trx_Tostudent", precision = 3, scale = 2)
    private BigDecimal feeMinAmtTrxToStudent;

    @Column(name = "Fee_Normal_Amt_Trx_Tostudent", precision = 3, scale = 2)
    private BigDecimal feeNormalAmtTrxToStudent;

    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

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
