package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_ITEM_TYPE_TBL entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_ITEM_TYPE_TBL", schema = "SYSADM")
public class PsItemTypeTbl {

    @Id
    @Column(name = "SETID", length = 5)
    private String setId;

    @Column(name = "ITEM_TYPE", length = 12)
    private String itemType;

    @Column(name = "EFFDT")
    private LocalDateTime effdt;

    @Column(name = "EFF_STATUS", length = 1)
    private String effStatus;

    @Column(name = "DESCR", length = 30)
    private String descr;

    @Column(name = "DESCRSHORT", length = 10)
    private String descrShort;

    @Column(name = "CURRENCY_CD", length = 3)
    private String currencyCd;

    @Column(name = "MINIMUM_AMT", precision = 16, scale = 2)
    private BigDecimal minimumAmt;

    @Column(name = "MAXIMUM_AMT", precision = 16, scale = 2)
    private BigDecimal maximumAmt;

    @Column(name = "ITEM_TYPE_CD", length = 3)
    private String itemTypeCd;

    @Column(name = "SECURITY_GROUP", length = 8)
    private String securityGroup;

    @Column(name = "ADJUSTMENT_CAL_SF", length = 8)
    private String adjustmentCalSf;

    @Column(name = "PAYMENT_TERMS", length = 8)
    private String paymentTerms;

    @Column(name = "PAYMENT_PRIORITY", length = 8)
    private String paymentPriority;

    @Column(name = "CHARGE_PRIORITY", length = 8)
    private String chargePriority;

    @Column(name = "ENCUMBRANCE_DAYS")
    private Long encumbranceDays;

    @Column(name = "ENCUMBRANCE_PCT", precision = 9, scale = 6)
    private BigDecimal encumbrancePct;

    @Column(name = "SSF_STATE_FLAG", length = 1)
    private String ssfStateFlag;

    @Column(name = "TENDER_SPEC", length = 1)
    private String tenderSpec;

    @Column(name = "TENDER_CATEGORY", length = 3)
    private String tenderCategory;

    @Column(name = "ALL_OR_NONE", length = 1)
    private String allOrNone;

    @Column(name = "ENROL_FLAG", length = 1)
    private String enrolFlag;

    @Column(name = "KEYWORD1", length = 10)
    private String keyword1;

    @Column(name = "KEYWORD2", length = 10)
    private String keyword2;

    @Column(name = "KEYWORD3", length = 10)
    private String keyword3;

    @Column(name = "DAYS_SINCE_EFFDT")
    private Long daysSinceEffdt;

    @Column(name = "DAYS_TO_EFFDT")
    private Long daysToEffdt;

    @Column(name = "DUEDAYS_PAST_EFFDT")
    private Long dueDaysPastEffdt;

    @Column(name = "DUEDAYS_PRIOR_EFFD")
    private Long dueDaysPriorEffd;

    @Column(name = "TERM_ENROLL_REQ", length = 1)
    private String termEnrollReq;

    @Column(name = "REFUNDABLE_IND", length = 1)
    private String refundableInd;

    @Column(name = "ERNCD", length = 3)
    private String erncd;

    @Column(name = "TAXABLE_Y_N", length = 1)
    private String taxableYn;

    @Column(name = "TUITION_DEPOSIT", length = 1)
    private String tuitionDeposit;

    @Column(name = "GL_INTERFACE_REQ", length = 1)
    private String glInterfaceReq;

    @Column(name = "DEFAULT_AMT", precision = 16, scale = 2)
    private BigDecimal defaultAmt;

    @Column(name = "ERNCD_NOTAX", length = 3)
    private String erncdNotax;

    @Column(name = "RECVABLE_FROM_CHRG", length = 1)
    private String receivableFromChrg;

    @Column(name = "PRIORITY")
    private Long priority;

    @Column(name = "PRIORITY_PMT_FLG", length = 1)
    private String priorityPmtFlg;

    @Column(name = "NRA_CREDIT_TAX_FLG", length = 1)
    private String nraCreditTaxFlg;

    @Column(name = "NRA_DEBIT_TAX_FLG", length = 1)
    private String nraDebitTaxFlg;

    @Column(name = "MATCH_WRITEOFF", length = 1)
    private String matchWriteoff;

    @Column(name = "LOCAL_TAX_OFFSET", length = 1)
    private String localTaxOffset;

    @Column(name = "LOCAL_TAX_PMT", length = 1)
    private String localTaxPmt;

    @Column(name = "STATE_TAX_OFFSET", length = 1)
    private String stateTaxOffset;

    @Column(name = "STATE_TAX_PMT", length = 1)
    private String stateTaxPmt;

    @Column(name = "GL_CRSE_CLASS_SPC", length = 1)
    private String glCrseClassSpc;

    @Column(name = "TAX_CD", length = 8)
    private String taxCd;

    @Column(name = "T4_INCOME", length = 1)
    private String t4Income;

    @Column(name = "WAGE_LOSS_PLAN", length = 3)
    private String wageLossPlan;

    @Column(name = "T2202A_FLG", length = 1)
    private String t2202aFlg;

    @Column(name = "T2202A_PCT", precision = 5, scale = 3)
    private BigDecimal t2202aPct;

    @Column(name = "T2202A_OFFSET_FLG", length = 1)
    private String t2202aOffsetFlg;

    @Column(name = "PAY_PRIORITY_ID", length = 8)
    private String payPriorityId;

    @Column(name = "ACCTG_DT_CNTL", length = 1)
    private String acctgDtCntl;

    @Column(name = "SSF_ACCTG_DT_ID", length = 3)
    private String ssfAcctgDtId;

    @Column(name = "SF_1098_FLG", length = 1)
    private String sf1098Flg;

    @Column(name = "SSF_DEST_TUT_TYPE", length = 1)
    private String ssfDestTutType;

    @Column(name = "SFA_EA_TYPE", length = 3)
    private String sfaEaType;

    @Column(name = "SFA_EA_SOURCE", length = 3)
    private String sfaEaSource;

    @Column(name = "SFA_EA_PROGRAM_CD", length = 3)
    private String sfaEaProgramCd;

    @Column(name = "SSF_BILL_GBL_INV", length = 1)
    private String ssfBillGblInv;

    @Column(name = "SSF_1098_WVR_OFFST", length = 1)
    private String ssf1098WvrOffst;

}
