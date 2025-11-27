package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfEpayDet;
import valid.uph.opcs.model.dto.PsSfEpayDetDto;
import valid.uph.opcs.model.request.EpayDetRequest;

/**
 * The interface PsSfEpayDet mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfEpayDet.class})
public interface PsSfEpayDetMapper {

    PsSfEpayDetDto toDto(PsSfEpayDet entity);

    PsSfEpayDet toEntity(EpayDetRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfEpayDet entity, EpayDetRequest request);
}
