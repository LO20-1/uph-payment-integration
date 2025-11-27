package valid.uph.opcs.mapper;


import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWpReversal;
import valid.uph.opcs.model.dto.PsSfWpReversalDto;
import valid.uph.opcs.model.request.WpReversalRequest;

/**
 * The interface PsSfWpReversal mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWpReversal.class})
public interface PsSfWpReversalMapper {

    PsSfWpReversalDto toDto(PsSfWpReversal entity);

    PsSfWpReversal toEntity(WpReversalRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWpReversal entity, WpReversalRequest request);

}
