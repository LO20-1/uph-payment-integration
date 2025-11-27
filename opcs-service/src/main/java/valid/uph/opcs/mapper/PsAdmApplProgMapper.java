package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsAdmApplProg;
import valid.uph.opcs.model.dto.PsAdmApplProgDto;
import valid.uph.opcs.model.request.AdmApplProgRequest;

/**
 * Mapper for converting between PsAdmApplProg entity, DTO, and update request objects.
 */
@Mapper(componentModel = "spring", uses = {PsPersonalDataMapper.class,
    PsStdntCarTermMapper.class})
public interface PsAdmApplProgMapper {

    PsAdmApplProg toEntity(AdmApplProgRequest request);

    PsAdmApplProgDto toDto(PsAdmApplProg entity);

    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "stdntCarNbr", source = "request.stdntCarNbr")
    @Mapping(target = "admApplNbr", source = "request.admApplNbr")
    @Mapping(target = "applProgNbr", source = "request.applProgNbr")
    @Mapping(target = "effdt", source = "request.effdt")
    @Mapping(target = "effseq", source = "request.effseq")
    @Mapping(target = "institution", source = "request.institution")
    @Mapping(target = "acadProg", source = "request.acadProg")
    @Mapping(target = "progStatus", source = "request.progStatus")
    @Mapping(target = "progAction", source = "request.progAction")
    @Mapping(target = "actionDt", source = "request.actionDt")
    @Mapping(target = "progReason", source = "request.progReason")
    @Mapping(target = "admitTerm", source = "request.admitTerm")
    @Mapping(target = "expGradTerm", source = "request.expGradTerm")
    @Mapping(target = "reqTerm", source = "request.reqTerm")
    @Mapping(target = "acadLoadAppr", source = "request.acadLoadAppr")
    @Mapping(target = "campus", source = "request.campus")
    @Mapping(target = "acadProgDual", source = "request.acadProgDual")
    @Mapping(target = "jointProgAppr", source = "request.jointProgAppr")
    @Mapping(target = "ssrRsCanditNbr", source = "request.ssrRsCanditNbr")
    @Mapping(target = "ssrAptInstance", source = "request.ssrAptInstance")
    @Mapping(target = "ssrYrOfProg", source = "request.ssrYrOfProg")
    @Mapping(target = "ssrShift", source = "request.ssrShift")
    @Mapping(target = "ssrCohortId", source = "request.ssrCohortId")
    @Mapping(target = "sccRowAddOprid", source = "request.sccRowAddOprid")
    @Mapping(target = "sccRowAddDttm", source = "request.sccRowAddDttm")
    @Mapping(target = "sccRowUpdOprid", source = "request.sccRowUpdOprid")
    @Mapping(target = "sccRowUpdDttm", source = "request.sccRowUpdDttm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsAdmApplProg entity, AdmApplProgRequest request);
}
