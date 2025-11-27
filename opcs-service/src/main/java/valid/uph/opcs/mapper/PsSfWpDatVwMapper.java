package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWebPayLog;
import valid.uph.opcs.entity.PsSfWpDatVw;
import valid.uph.opcs.model.dto.PsSfWpDatVwDto;
import valid.uph.opcs.model.request.WpDatVwRequest;

/**
 * The interface PsWebPayLog mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWebPayLog.class})
public interface PsSfWpDatVwMapper {

    PsSfWpDatVwDto toDto(PsSfWpDatVw entity);

    PsSfWpDatVw toEntity(WpDatVwRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWpDatVw entity, WpDatVwRequest request);
}
