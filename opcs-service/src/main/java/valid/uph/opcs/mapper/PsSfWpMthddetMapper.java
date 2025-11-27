package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWpMthddet;
import valid.uph.opcs.model.dto.PsSfWpMthddetDto;
import valid.uph.opcs.model.request.WpMthddetRequest;

/**
 * The interface PsSfWpMthddet mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWpMthddet.class})
public interface PsSfWpMthddetMapper {

    PsSfWpMthddetDto toDto(PsSfWpMthddet entity);

    PsSfWpMthddet toEntity(WpMthddetRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWpMthddet entity, WpMthddetRequest request);
}
