package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * PsItemTypeTbl DTO class for transferring PsItemTypeTbl data.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsItemTypeTblDto {

    private String setId;
    private String itemType;
    private LocalDateTime effdt;
    private String effStatus;
    private String descr;
    private String descrShort;
    private String currencyCd;
    private BigDecimal minimumAmt;
    private BigDecimal maximumAmt;
    private String itemTypeCd;
    private String securityGroup;
    private String adjustmentCalSf;
    private String paymentTerms;
    private String paymentPriority;
    private String chargePriority;
    private Long encumbranceDays;
    private BigDecimal encumbrancePct;
    private String ssfStateFlag;
    private String tenderSpec;
    private String tenderCategory;
    private String allOrNone;
    private String enrolFlag;
    private String keyword1;
    private String keyword2;
    private String keyword3;
    private Long daysSinceEffdt;
    private Long daysToEffdt;
    private Long dueDaysPastEffdt;
    private Long dueDaysPriorEffd;
    private String termEnrollReq;
    private String refundableInd;
    private String erncd;
    private String taxableYn;
    private String tuitionDeposit;
    private String glInterfaceReq;
    private BigDecimal defaultAmt;
    private String erncdNotax;
    private String receivableFromChrg;
    private Long priority;
    private String priorityPmtFlg;
    private String nraCreditTaxFlg;
    private String nraDebitTaxFlg;
    private String matchWriteoff;
    private String localTaxOffset;
    private String localTaxPmt;
    private String stateTaxOffset;
    private String stateTaxPmt;
    private String glCrseClassSpc;
    private String taxCd;
    private String t4Income;
    private String wageLossPlan;
    private String t2202aFlg;
    private BigDecimal t2202aPct;
    private String t2202aOffsetFlg;
    private String payPriorityId;
    private String acctgDtCntl;
    private String ssfAcctgDtId;
    private String sf1098Flg;
    private String ssfDestTutType;
    private String sfaEaType;
    private String sfaEaSource;
    private String sfaEaProgramCd;
    private String ssfBillGblInv;
    private String ssf1098WvrOffst;
}
