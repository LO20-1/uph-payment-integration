package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsPersonalData;
import valid.uph.opcs.model.dto.PsPersonalDataDto;
import valid.uph.opcs.model.request.PersonalDataRequest;

/**
 * Mapper for converting between PsPersonalData entity, DTO, and request objects.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsPersonalDataMapper {

    PsPersonalData toEntity(PersonalDataRequest request);

    PsPersonalDataDto toDto(PsPersonalData entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsPersonalData entity, PersonalDataRequest request);
}
