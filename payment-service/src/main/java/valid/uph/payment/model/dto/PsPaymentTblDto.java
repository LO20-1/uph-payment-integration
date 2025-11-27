package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsPaymentTbl entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsPaymentTblDto {

    private Long paymentIdNbr;
    private String businessUnit;
    private String commonId;
    private String saIdType;
    private String emplid;
    private String paymentMethod;
    private BigDecimal paymentAmt;
    private LocalDate encumbranceDt;
    private BigDecimal encumberedAmt;
    private String checkNumSf;
    private String thirdParty;
    private String creditCardNbr;
    private String creditCardType;
    private LocalDate creditCardExpDt;
    private String creditCardIssuer;
    private String creditCardHolder;
    private String fedRsrvBankId;
    private String ssfBnkAcctNum;
    private String bankAcctTyp;
    private String bankAcctName;
    private String sfReversalInd;
    private String ref1Descr;
    private String tenderSpec;
    private String tenderCategory;
    private String itemType;
    private String tracerNbr;
    private LocalDate accountingDt;
    private LocalDate postedDate;
    private String strm;
    private String sessionCode;
    private String paymentCategory;
    private String acadYear;
    private String chargePriority;
    private String restrictAcctFlg;
    private String extOrgId;
    private String excAcctTypeSf;
    private String chargeSetTable;
    private String oprid;
    private LocalDateTime grpTimestamp;
    private String contractNum;
    private String srvcIndCd;
    private String contractEmplid;
    private Long priority;
    private String priorityPmtFlg;
    private String curRtType;
    private BigDecimal rateMult;
    private BigDecimal rateDiv;
    private String currencyCd;
    private String orignlCurrencyCd;
    private BigDecimal orignlItemAmt;
    private LocalDate transferDt;
    private String transferStatus;
    private String transferPaymntId;
    private BigDecimal transferAmt;
    private String aidYear;
    private LocalDate disbursementDate;
    private String sfDepositId;
    private Long receiptNbr;
    private String sfPmtRefNbr;
    private String crCardDigits;
    private String bankCd;
    private String invoiceId;
    private String ssfRestrictInv;
    private BigDecimal ssfPmtAmtSent;
    private String ssfPmtChgAlloc;
    private Long ssfInstmntId;
    private String sccRowAddOprid;
    private LocalDateTime sccRowAddDttm;
    private String sccRowUpdOprid;
    private LocalDateTime sccRowUpdDttm;

}
