package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsNimHistory;
import valid.uph.opcs.model.dto.PsNimHistoryDto;
import valid.uph.opcs.model.request.NimHistoryRequest;

/**
 * Mapper for converting between PsUNimHistory entity, DTO, and request objects.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsNimHistoryMapper {

    PsNimHistory toEntity(NimHistoryRequest request);

    PsNimHistoryDto toDto(PsNimHistory entity);

    @Mapping(target = "businessUnit", source = "request.businessUnit")
    @Mapping(target = "firstEmplid", source = "request.firstEmplid")
    @Mapping(target = "nbrid", source = "request.nbrid")
    @Mapping(target = "prevEmplid", source = "request.prevEmplid")
    @Mapping(target = "currentEmplid", source = "request.currentEmplid")
    @Mapping(target = "campusId", source = "request.campusId")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsNimHistory entity, NimHistoryRequest request);
}
