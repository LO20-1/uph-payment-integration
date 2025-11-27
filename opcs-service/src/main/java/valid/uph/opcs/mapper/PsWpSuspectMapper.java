package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsWpSuspect;
import valid.uph.opcs.model.dto.PsWpSuspectDto;
import valid.uph.opcs.model.request.WpSuspectRequest;

/**
 * The interface PsWpSuspect mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsWpSuspectMapper {
    PsWpSuspectDto toDto(PsWpSuspect entity);

    PsWpSuspect toEntity(WpSuspectRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsWpSuspect entity, WpSuspectRequest request);
}
