package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsItemTypeTbl;
import valid.uph.opcs.model.dto.PsItemTypeTblDto;
import valid.uph.opcs.model.request.ItemTypeRequest;

/**
 * Mapper for converting between PsItemTypeTbl entity, DTO, and update request objects.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsItemTypeTblMapper {

    PsItemTypeTbl toEntity(ItemTypeRequest request);

    PsItemTypeTblDto toDto(PsItemTypeTbl entity);

    /**
     * Maps fields from ItemTypeRequest to an existing PsItemTypeTbl entity.
     *
     * @param entity  the PsItemTypeTbl entity to update
     * @param request the update request containing new values
     */
    @Mapping(target = "setId", source = "request.setId")
    @Mapping(target = "itemType", source = "request.itemType")
    @Mapping(target = "effdt", source = "request.effdt")
    @Mapping(target = "effStatus", source = "request.effStatus")
    @Mapping(target = "descr", source = "request.descr")
    @Mapping(target = "descrShort", source = "request.descrShort")
    @Mapping(target = "currencyCd", source = "request.currencyCd")
    @Mapping(target = "minimumAmt", source = "request.minimumAmt")
    @Mapping(target = "maximumAmt", source = "request.maximumAmt")
    @Mapping(target = "itemTypeCd", source = "request.itemTypeCd")
    @Mapping(target = "securityGroup", source = "request.securityGroup")
    @Mapping(target = "adjustmentCalSf", source = "request.adjustmentCalSf")
    @Mapping(target = "paymentTerms", source = "request.paymentTerms")
    @Mapping(target = "paymentPriority", source = "request.paymentPriority")
    @Mapping(target = "chargePriority", source = "request.chargePriority")
    @Mapping(target = "encumbranceDays", source = "request.encumbranceDays")
    @Mapping(target = "encumbrancePct", source = "request.encumbrancePct")
    @Mapping(target = "ssfStateFlag", source = "request.ssfStateFlag")
    @Mapping(target = "tenderSpec", source = "request.tenderSpec")
    @Mapping(target = "tenderCategory", source = "request.tenderCategory")
    @Mapping(target = "allOrNone", source = "request.allOrNone")
    @Mapping(target = "enrolFlag", source = "request.enrolFlag")
    @Mapping(target = "keyword1", source = "request.keyword1")
    @Mapping(target = "keyword2", source = "request.keyword2")
    @Mapping(target = "keyword3", source = "request.keyword3")
    @Mapping(target = "daysSinceEffdt", source = "request.daysSinceEffdt")
    @Mapping(target = "daysToEffdt", source = "request.daysToEffdt")
    @Mapping(target = "dueDaysPastEffdt", source = "request.dueDaysPastEffdt")
    @Mapping(target = "dueDaysPriorEffd", source = "request.dueDaysPriorEffd")
    @Mapping(target = "termEnrollReq", source = "request.termEnrollReq")
    @Mapping(target = "refundableInd", source = "request.refundableInd")
    @Mapping(target = "erncd", source = "request.erncd")
    @Mapping(target = "taxableYn", source = "request.taxableYn")
    @Mapping(target = "tuitionDeposit", source = "request.tuitionDeposit")
    @Mapping(target = "glInterfaceReq", source = "request.glInterfaceReq")
    @Mapping(target = "defaultAmt", source = "request.defaultAmt")
    @Mapping(target = "erncdNotax", source = "request.erncdNotax")
    @Mapping(target = "receivableFromChrg", source = "request.receivableFromChrg")
    @Mapping(target = "priority", source = "request.priority")
    @Mapping(target = "priorityPmtFlg", source = "request.priorityPmtFlg")
    @Mapping(target = "nraCreditTaxFlg", source = "request.nraCreditTaxFlg")
    @Mapping(target = "nraDebitTaxFlg", source = "request.nraDebitTaxFlg")
    @Mapping(target = "matchWriteoff", source = "request.matchWriteoff")
    @Mapping(target = "localTaxOffset", source = "request.localTaxOffset")
    @Mapping(target = "localTaxPmt", source = "request.localTaxPmt")
    @Mapping(target = "stateTaxOffset", source = "request.stateTaxOffset")
    @Mapping(target = "stateTaxPmt", source = "request.stateTaxPmt")
    @Mapping(target = "glCrseClassSpc", source = "request.glCrseClassSpc")
    @Mapping(target = "taxCd", source = "request.taxCd")
    @Mapping(target = "t4Income", source = "request.t4Income")
    @Mapping(target = "wageLossPlan", source = "request.wageLossPlan")
    @Mapping(target = "t2202aFlg", source = "request.t2202aFlg")
    @Mapping(target = "t2202aPct", source = "request.t2202aPct")
    @Mapping(target = "t2202aOffsetFlg", source = "request.t2202aOffsetFlg")
    @Mapping(target = "payPriorityId", source = "request.payPriorityId")
    @Mapping(target = "acctgDtCntl", source = "request.acctgDtCntl")
    @Mapping(target = "ssfAcctgDtId", source = "request.ssfAcctgDtId")
    @Mapping(target = "sf1098Flg", source = "request.sf1098Flg")
    @Mapping(target = "ssfDestTutType", source = "request.ssfDestTutType")
    @Mapping(target = "sfaEaType", source = "request.sfaEaType")
    @Mapping(target = "sfaEaSource", source = "request.sfaEaSource")
    @Mapping(target = "sfaEaProgramCd", source = "request.sfaEaProgramCd")
    @Mapping(target = "ssfBillGblInv", source = "request.ssfBillGblInv")
    @Mapping(target = "ssf1098WvrOffst", source = "request.ssf1098WvrOffst")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsItemTypeTbl entity, ItemTypeRequest request);
}
