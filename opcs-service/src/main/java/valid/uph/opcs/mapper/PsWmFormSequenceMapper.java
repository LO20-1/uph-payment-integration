package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsWmFormSequence;
import valid.uph.opcs.model.dto.PsWmFormSequenceDto;
import valid.uph.opcs.model.request.WmFormSequenceRequest;

/**
 * The interface PsWmFormSequence mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsWmFormSequenceMapper {

    PsWmFormSequenceDto toDto(PsWmFormSequence entity);

    PsWmFormSequence toEntity(WmFormSequenceRequest request);

    @Mapping(target = "institution", source = "request.institution")
    @Mapping(target = "mediaType", source = "request.mediaType")
    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "prefixForm", source = "request.prefixForm")
    @Mapping(target = "resetCtrFlag", source = "request.resetCtrFlag")
    @Mapping(target = "lastCtrNumber", source = "request.lastCtrNumber")
    @Mapping(target = "lastCtrRstDt", source = "request.lastCtrRstDt")
    @Mapping(target = "beginEffDt", source = "request.beginEffDt")
    @Mapping(target = "endEffDt", source = "request.endEffDt")
    @Mapping(target = "createdBy", source = "request.createdBy")
    @Mapping(target = "created", source = "request.created")
    @Mapping(target = "modifiedBy", source = "request.modifiedBy")
    @Mapping(target = "modified", source = "request.modified")
    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "checkedOut", source = "request.checkedOut")
    @Mapping(target = "checkedOutTime", source = "request.checkedOutTime")
    @Mapping(target = "params", source = "request.params")
    @Mapping(target = "name", source = "request.name")
    @Mapping(target = "lastCtrModified", source = "request.lastCtrModified")
    @Mapping(target = "thnAkademik", source = "request.thnAkademik")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsWmFormSequence entity, WmFormSequenceRequest request);

}
