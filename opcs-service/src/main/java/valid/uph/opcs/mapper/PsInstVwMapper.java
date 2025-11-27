package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsInstVw;
import valid.uph.opcs.model.dto.PsInstVwDto;
import valid.uph.opcs.model.request.InstVwRequest;

/**
 * The interface PsInstVw mapper.
 */
@Mapper(componentModel = "spring", uses = {PsInstVw.class})
public interface PsInstVwMapper {

    PsInstVwDto toDto(PsInstVw entity);

    PsInstVw toEntity(InstVwRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsInstVw entity, InstVwRequest request);
}
