package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsWmAdmissions;
import valid.uph.opcs.model.dto.PsWmAdmissionsDto;
import valid.uph.opcs.model.request.WmAdmissionRequest;

/**
 * The interface PsWmAdmissions mapper.
 */
@Mapper(componentModel = "spring", uses = {PsWmMastersMapper.class})
public interface PsWmAdmissionsMapper {

    PsWmAdmissionsDto toDto(PsWmAdmissions entity);

    PsWmAdmissions toEntity(WmAdmissionRequest request);

    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "oaccess", source = "request.oaccess")
    @Mapping(target = "subject", source = "request.subject")
    @Mapping(target = "alias", source = "request.alias")
    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "noReg", source = "request.noReg")
    @Mapping(target = "email", source = "request.email")
    @Mapping(target = "password", source = "request.password")
    @Mapping(target = "block", source = "request.block")
    @Mapping(target = "lastViewDate", source = "request.lastViewDate")
    @Mapping(target = "lastVisitDate", source = "request.lastVisitDate")
    @Mapping(target = "firstName", source = "request.firstName")
    @Mapping(target = "middleName", source = "request.middleName")
    @Mapping(target = "lastName", source = "request.lastName")
    @Mapping(target = "phone", source = "request.phone")
    @Mapping(target = "mobile", source = "request.mobile")
    @Mapping(target = "extOrgId", source = "request.extOrgId")
    @Mapping(target = "schoolName", source = "request.schoolName")
    @Mapping(target = "proprietorship", source = "request.proprietorship")
    @Mapping(target = "citizenship", source = "request.citizenship")
    @Mapping(target = "institution", source = "request.institution")
    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "acadProg", source = "request.acadProg")
    @Mapping(target = "admitTerm", source = "request.admitTerm")
    @Mapping(target = "aidYear", source = "request.aidYear")
    @Mapping(target = "applFeeType", source = "request.applFeeType")
    @Mapping(target = "basisAdmitCode", source = "request.basisAdmitCode")
    @Mapping(target = "batchId", source = "request.batchId")
    @Mapping(target = "testEnglish", source = "request.testEnglish")
    @Mapping(target = "emailReset", source = "request.emailReset")
    @Mapping(target = "payment", source = "request.payment")
    @Mapping(target = "noForm", source = "request.noForm")
    @Mapping(target = "paymentBy", source = "request.paymentBy")
    @Mapping(target = "paymentDate", source = "request.paymentDate")
    @Mapping(target = "amount", source = "request.amount")
    @Mapping(target = "transactionNo", source = "request.transactionNo")
    @Mapping(target = "reversalDate", source = "request.reversalDate")
    @Mapping(target = "content", source = "request.content")
    @Mapping(target = "confirm", source = "request.confirm")
    @Mapping(target = "confirmDate", source = "request.confirmDate")
    @Mapping(target = "confirmUphBy", source = "request.confirmUphBy")
    @Mapping(target = "confirmUphDate", source = "request.confirmUphDate")
    @Mapping(target = "validateMmLog", source = "request.validateMmLog")
    @Mapping(target = "validateMmBy", source = "request.validateMmBy")
    @Mapping(target = "validateMmDate", source = "request.validateMmDate")
    @Mapping(target = "transferred", source = "request.transferred")
    @Mapping(target = "transferGroup", source = "request.transferGroup")
    @Mapping(target = "promoId", source = "request.promoId")
    @Mapping(target = "commentary", source = "request.commentary")
    @Mapping(target = "language", source = "request.language")
    @Mapping(target = "state", source = "request.state")
    @Mapping(target = "ordering", source = "request.ordering")
    @Mapping(target = "catid", source = "request.catid")
    @Mapping(target = "featured", source = "request.featured")
    @Mapping(target = "checkedOut", source = "request.checkedOut")
    @Mapping(target = "checkedOutTime", source = "request.checkedOutTime")
    @Mapping(target = "createdBy", source = "request.createdBy")
    @Mapping(target = "created", source = "request.created")
    @Mapping(target = "modifiedBy", source = "request.modifiedBy")
    @Mapping(target = "modified", source = "request.modified")
    @Mapping(target = "version", source = "request.version")
    @Mapping(target = "activation", source = "request.activation")
    @Mapping(target = "params", source = "request.params")
    @Mapping(target = "thnAkademik", source = "request.thnAkademik")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsWmAdmissions entity, WmAdmissionRequest request);

}
