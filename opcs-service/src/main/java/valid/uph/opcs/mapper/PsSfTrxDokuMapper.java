package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfTrxDoku;
import valid.uph.opcs.model.dto.PsSfTrxDokuDto;
import valid.uph.opcs.model.request.TrxDokuRequest;

/**
 * The interface PsSfTrxDoku mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfTrxDoku.class})
public interface PsSfTrxDokuMapper {

    PsSfTrxDokuDto toDto(PsSfTrxDoku entity);

    PsSfTrxDoku toEntity(TrxDokuRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfTrxDoku entity, TrxDokuRequest request);
}
