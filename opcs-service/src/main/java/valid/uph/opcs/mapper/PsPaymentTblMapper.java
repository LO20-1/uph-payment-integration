package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsPaymentTbl;
import valid.uph.opcs.model.dto.PsPaymentTblDto;
import valid.uph.opcs.model.request.PaymentRequest;

/**
 * The interface PsPaymentTbl mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsPaymentTblMapper {

    PsPaymentTblDto toDto(PsPaymentTbl entity);

    PsPaymentTbl toEntity(PaymentRequest request);

    @Mapping(target = "paymentIdNbr", source = "request.paymentIdNbr")
    @Mapping(target = "businessUnit", source = "request.businessUnit")
    @Mapping(target = "commonId", source = "request.commonId")
    @Mapping(target = "saIdType", source = "request.saIdType")
    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "paymentMethod", source = "request.paymentMethod")
    @Mapping(target = "paymentAmt", source = "request.paymentAmt")
    @Mapping(target = "encumbranceDt", source = "request.encumbranceDt")
    @Mapping(target = "encumberedAmt", source = "request.encumberedAmt")
    @Mapping(target = "checkNumSf", source = "request.checkNumSf")
    @Mapping(target = "thirdParty", source = "request.thirdParty")
    @Mapping(target = "creditCardNbr", source = "request.creditCardNbr")
    @Mapping(target = "creditCardType", source = "request.creditCardType")
    @Mapping(target = "creditCardExpDt", source = "request.creditCardExpDt")
    @Mapping(target = "creditCardIssuer", source = "request.creditCardIssuer")
    @Mapping(target = "creditCardHolder", source = "request.creditCardHolder")
    @Mapping(target = "fedRsrvBankId", source = "request.fedRsrvBankId")
    @Mapping(target = "ssfBnkAcctNum", source = "request.ssfBnkAcctNum")
    @Mapping(target = "bankAcctTyp", source = "request.bankAcctTyp")
    @Mapping(target = "bankAcctName", source = "request.bankAcctName")
    @Mapping(target = "sfReversalInd", source = "request.sfReversalInd")
    @Mapping(target = "ref1Descr", source = "request.ref1Descr")
    @Mapping(target = "tenderSpec", source = "request.tenderSpec")
    @Mapping(target = "tenderCategory", source = "request.tenderCategory")
    @Mapping(target = "itemType", source = "request.itemType")
    @Mapping(target = "tracerNbr", source = "request.tracerNbr")
    @Mapping(target = "accountingDt", source = "request.accountingDt")
    @Mapping(target = "postedDate", source = "request.postedDate")
    @Mapping(target = "strm", source = "request.strm")
    @Mapping(target = "sessionCode", source = "request.sessionCode")
    @Mapping(target = "paymentCategory", source = "request.paymentCategory")
    @Mapping(target = "acadYear", source = "request.acadYear")
    @Mapping(target = "chargePriority", source = "request.chargePriority")
    @Mapping(target = "restrictAcctFlg", source = "request.restrictAcctFlg")
    @Mapping(target = "extOrgId", source = "request.extOrgId")
    @Mapping(target = "excAcctTypeSf", source = "request.excAcctTypeSf")
    @Mapping(target = "chargeSetTable", source = "request.chargeSetTable")
    @Mapping(target = "oprid", source = "request.oprid")
    @Mapping(target = "grpTimestamp", source = "request.grpTimestamp")
    @Mapping(target = "contractNum", source = "request.contractNum")
    @Mapping(target = "srvcIndCd", source = "request.srvcIndCd")
    @Mapping(target = "contractEmplid", source = "request.contractEmplid")
    @Mapping(target = "priority", source = "request.priority")
    @Mapping(target = "priorityPmtFlg", source = "request.priorityPmtFlg")
    @Mapping(target = "curRtType", source = "request.curRtType")
    @Mapping(target = "rateMult", source = "request.rateMult")
    @Mapping(target = "rateDiv", source = "request.rateDiv")
    @Mapping(target = "currencyCd", source = "request.currencyCd")
    @Mapping(target = "orignlCurrencyCd", source = "request.orignlCurrencyCd")
    @Mapping(target = "orignlItemAmt", source = "request.orignlItemAmt")
    @Mapping(target = "transferDt", source = "request.transferDt")
    @Mapping(target = "transferStatus", source = "request.transferStatus")
    @Mapping(target = "transferPaymntId", source = "request.transferPaymntId")
    @Mapping(target = "transferAmt", source = "request.transferAmt")
    @Mapping(target = "aidYear", source = "request.aidYear")
    @Mapping(target = "disbursementDate", source = "request.disbursementDate")
    @Mapping(target = "sfDepositId", source = "request.sfDepositId")
    @Mapping(target = "receiptNbr", source = "request.receiptNbr")
    @Mapping(target = "sfPmtRefNbr", source = "request.sfPmtRefNbr")
    @Mapping(target = "crCardDigits", source = "request.crCardDigits")
    @Mapping(target = "bankCd", source = "request.bankCd")
    @Mapping(target = "invoiceId", source = "request.invoiceId")
    @Mapping(target = "ssfRestrictInv", source = "request.ssfRestrictInv")
    @Mapping(target = "ssfPmtAmtSent", source = "request.ssfPmtAmtSent")
    @Mapping(target = "ssfPmtChgAlloc", source = "request.ssfPmtChgAlloc")
    @Mapping(target = "ssfInstmntId", source = "request.ssfInstmntId")
    @Mapping(target = "sccRowAddOprid", source = "request.sccRowAddOprid")
    @Mapping(target = "sccRowAddDttm", source = "request.sccRowAddDttm")
    @Mapping(target = "sccRowUpdOprid", source = "request.sccRowUpdOprid")
    @Mapping(target = "sccRowUpdDttm", source = "request.sccRowUpdDttm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsPaymentTbl entity, PaymentRequest request);
}
