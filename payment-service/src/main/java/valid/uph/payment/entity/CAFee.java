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
 * CA Fee entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "CA_Fee")
public class CAFee {

    @Id
    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "Provider_Trx_Fee")
    private BigDecimal providerTrxFee;

    @Column(name = "Provider_Payment_Method")
    private Short providerPaymentMethod;

    @Column(name = "CA_Trx_Fee")
    private BigDecimal caTrxFee;

    @Column(name = "CA_Payment_Method")
    private Short caPaymentMethod;

    @Column(name = "Fee_Base_Total")
    private BigDecimal feeBaseTotal;

    @Column(name = "Min_Trx_Number")
    private BigDecimal minTrxNumber;

    @Column(name = "Min_Trx_Ammount")
    private BigDecimal minTrxAmmount;

    @Column(name = "Max_Trx_Number")
    private BigDecimal maxTrxNumber;

    @Column(name = "Max_Trx_Ammount")
    private BigDecimal maxTrxAmmount;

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
