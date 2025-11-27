package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsWmMasters;
import valid.uph.opcs.model.dto.PsWmMastersDto;
import valid.uph.opcs.model.request.WmMastersRequest;

/**
 * The interface PsWmMasters mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsWmMastersMapper {

    PsWmMastersDto toDto(PsWmMasters entity);

    PsWmMasters toEntity(WmMastersRequest request);

    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "assetId", source = "request.assetId")
    @Mapping(target = "oaccess", source = "request.oaccess")
    @Mapping(target = "subject", source = "request.subject")
    @Mapping(target = "alias", source = "request.alias")
    @Mapping(target = "institution", source = "request.institution")
    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "acadProg", source = "request.acadProg")
    @Mapping(target = "masterId", source = "request.masterId")
    @Mapping(target = "contentId", source = "request.contentId")
    @Mapping(target = "value1", source = "request.value1")
    @Mapping(target = "value2", source = "request.value2")
    @Mapping(target = "ooption", source = "request.ooption")
    @Mapping(target = "commentary", source = "request.commentary")
    @Mapping(target = "language", source = "request.language")
    @Mapping(target = "state", source = "request.state")
    @Mapping(target = "publishUp", source = "request.publishUp")
    @Mapping(target = "publishDown", source = "request.publishDown")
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
    @Mapping(target = "params", source = "request.params")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsWmMasters entity, WmMastersRequest request);

}
