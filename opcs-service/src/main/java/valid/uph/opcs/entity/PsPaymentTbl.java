package valid.uph.opcs.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_PAYMENT_TBL entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_PAYMENT_TBL", schema = "SYSADM")
public class PsPaymentTbl {

    @Id
    @Column(name = "PAYMENT_ID_NBR", nullable = false)
    private Long paymentIdNbr;

    @Column(name = "BUSINESS_UNIT", nullable = false, length = 5)
    private String businessUnit;

    @Column(name = "COMMON_ID", nullable = false, length = 11)
    private String commonId;

    @Column(name = "SA_ID_TYPE", nullable = false, length = 1)
    private String saIdType;

    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "PAYMENT_METHOD", nullable = false, length = 3)
    private String paymentMethod;

    @Column(name = "PAYMENT_AMT", nullable = false, precision = 18, scale = 3)
    private BigDecimal paymentAmt;

    @Column(name = "ENCUMBRANCE_DT")
    private LocalDate encumbranceDt;

    @Column(name = "ENCUMBERED_AMT", precision = 16, scale = 2)
    private BigDecimal encumberedAmt;

    @Column(name = "CHECK_NUM_SF", length = 30)
    private String checkNumSf;

    @Column(name = "THIRD_PARTY", length = 30)
    private String thirdParty;

    @Column(name = "CREDIT_CARD_NBR", length = 44)
    private String creditCardNbr;

    @Column(name = "CREDIT_CARD_TYPE", length = 2)
    private String creditCardType;

    @Column(name = "CREDIT_CARD_EXP_DT")
    private LocalDate creditCardExpDt;

    @Column(name = "CREDIT_CARD_ISSUER", length = 20)
    private String creditCardIssuer;

    @Column(name = "CREDIT_CARD_HOLDER", length = 30)
    private String creditCardHolder;

    @Column(name = "FED_RSRV_BANK_ID", length = 10)
    private String fedRsrvBankId;

    @Column(name = "SSF_BNK_ACCT_NUM", length = 44)
    private String ssfBnkAcctNum;

    @Column(name = "BANK_ACCT_TYP", length = 1)
    private String bankAcctTyp;

    @Column(name = "BANK_ACCT_NAME", length = 30)
    private String bankAcctName;

    @Column(name = "SF_REVERSAL_IND", length = 1)
    private String sfReversalInd;

    @Column(name = "REF1_DESCR", length = 30)
    private String ref1Descr;

    @Column(name = "TENDER_SPEC", length = 1)
    private String tenderSpec;

    @Column(name = "TENDER_CATEGORY", length = 3)
    private String tenderCategory;

    @Column(name = "ITEM_TYPE", length = 12)
    private String itemType;

    @Column(name = "TRACER_NBR", length = 30)
    private String tracerNbr;

    @Column(name = "ACCOUNTING_DT")
    private LocalDate accountingDt;

    @Column(name = "POSTED_DATE")
    private LocalDate postedDate;

    @Column(name = "STRM", length = 4)
    private String strm;

    @Column(name = "SESSION_CODE", length = 3)
    private String sessionCode;

    @Column(name = "PAYMENT_CATEGORY", length = 1)
    private String paymentCategory;

    @Column(name = "ACAD_YEAR", length = 4)
    private String acadYear;

    @Column(name = "CHARGE_PRIORITY", length = 8)
    private String chargePriority;

    @Column(name = "RESTRICT_ACCT_FLG", length = 1)
    private String restrictAcctFlg;

    @Column(name = "EXT_ORG_ID", length = 11)
    private String extOrgId;

    @Column(name = "EXC_ACCT_TYPE_SF", length = 3)
    private String excAcctTypeSf;

    @Column(name = "CHARGE_SET_TABLE", length = 1)
    private String chargeSetTable;

    @Column(name = "OPRID", length = 30)
    private String oprid;

    @Column(name = "GRP_TIMESTAMP")
    private LocalDateTime grpTimestamp;

    @Column(name = "CONTRACT_NUM", length = 25)
    private String contractNum;

    @Column(name = "SRVC_IND_CD", length = 3)
    private String srvcIndCd;

    @Column(name = "CONTRACT_EMPLID", length = 11)
    private String contractEmplid;

    @Column(name = "PRIORITY")
    private Long priority;

    @Column(name = "PRIORITY_PMT_FLG", length = 1)
    private String priorityPmtFlg;

    @Column(name = "CUR_RT_TYPE", length = 5)
    private String curRtType;

    @Column(name = "RATE_MULT", precision = 15, scale = 8)
    private BigDecimal rateMult;

    @Column(name = "RATE_DIV", precision = 15, scale = 8)
    private BigDecimal rateDiv;

    @Column(name = "CURRENCY_CD", length = 3)
    private String currencyCd;

    @Column(name = "ORIGNL_CURRENCY_CD", length = 3)
    private String orignlCurrencyCd;

    @Column(name = "ORIGNL_ITEM_AMT", precision = 16, scale = 2)
    private BigDecimal orignlItemAmt;

    @Column(name = "TRANSFER_DT")
    private LocalDate transferDt;

    @Column(name = "TRANSFER_STATUS", length = 1)
    private String transferStatus;

    @Column(name = "TRANSFER_PAYMNT_ID", length = 15)
    private String transferPaymntId;

    @Column(name = "TRANSFER_AMT", precision = 16, scale = 2)
    private BigDecimal transferAmt;

    @Column(name = "AID_YEAR", length = 4)
    private String aidYear;

    @Column(name = "DISBURSEMENT_DATE")
    private LocalDate disbursementDate;

    @Column(name = "SF_DEPOSIT_ID", length = 10)
    private String sfDepositId;

    @Column(name = "RECEIPT_NBR")
    private Long receiptNbr;

    @Column(name = "SF_PMT_REF_NBR", length = 12)
    private String sfPmtRefNbr;

    @Column(name = "CR_CARD_DIGITS", length = 4)
    private String crCardDigits;

    @Column(name = "BANK_CD", length = 11)
    private String bankCd;

    @Column(name = "INVOICE_ID", length = 22)
    private String invoiceId;

    @Column(name = "SSF_RESTRICT_INV", length = 1)
    private String ssfRestrictInv;

    @Column(name = "SSF_PMT_AMT_SENT", precision = 18, scale = 3)
    private BigDecimal ssfPmtAmtSent;

    @Column(name = "SSF_PMT_CHG_ALLOC", length = 1)
    private String ssfPmtChgAlloc;

    @Column(name = "SSF_INSTMNT_ID")
    private Long ssfInstmntId;

    @Column(name = "SCC_ROW_ADD_OPRID", length = 30)
    private String sccRowAddOprid;

    @Column(name = "SCC_ROW_ADD_DTTM")
    private LocalDateTime sccRowAddDttm;

    @Column(name = "SCC_ROW_UPD_OPRID", length = 30)
    private String sccRowUpdOprid;

    @Column(name = "SCC_ROW_UPD_DTTM")
    private LocalDateTime sccRowUpdDttm;

}
