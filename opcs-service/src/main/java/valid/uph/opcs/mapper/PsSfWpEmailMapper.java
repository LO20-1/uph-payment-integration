package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWpEmail;
import valid.uph.opcs.model.dto.PsSfWpEmailDto;
import valid.uph.opcs.model.request.WpEmailRequest;

/**
 * The interface PsSfWpEmail mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWpEmail.class})
public interface PsSfWpEmailMapper {

    PsSfWpEmailDto toDto(PsSfWpEmail entity);

    PsSfWpEmail toEntity(WpEmailRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWpEmail entity, WpEmailRequest request);
}
