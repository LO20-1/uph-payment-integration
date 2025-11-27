package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfCaId;
import valid.uph.opcs.model.dto.PsSfCaIdDto;
import valid.uph.opcs.model.request.SfCaIdRequest;

/**
 * The interface PsSfCaId mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfCaId.class})
public interface PsSfCaIdMapper {

    PsSfCaIdDto toDto(PsSfCaId entity);

    PsSfCaId toEntity(SfCaIdRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfCaId entity, SfCaIdRequest request);
}
