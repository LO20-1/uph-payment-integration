package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsAcadProg;
import valid.uph.opcs.model.dto.PsAcadProgDto;
import valid.uph.opcs.model.request.AcadProgRequest;

/**
 * Mapper for converting between PsAcadProg entity, DTO, and update request objects.
 */
@Mapper(componentModel = "spring", uses = {PsPersonalDataMapper.class, PsStdntCarTermMapper.class})
public interface PsAcadProgMapper {

    PsAcadProg toEntity(AcadProgRequest request);

    PsAcadProgDto toDto(PsAcadProg entity);

    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "stdntCarNbr", source = "request.stdntCarNbr")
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
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsAcadProg entity, AcadProgRequest request);
}
