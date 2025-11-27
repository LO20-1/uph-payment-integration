package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfTrxMaster;
import valid.uph.opcs.model.dto.PsSfTrxMasterDto;
import valid.uph.opcs.model.request.TrxMasterRequest;

/**
 * The interface PsSfTrxMaster mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfTrxMaster.class})
public interface PsSfTrxMasterMapper {

    PsSfTrxMasterDto toDto(PsSfTrxMaster entity);

    PsSfTrxMaster toEntity(TrxMasterRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfTrxMaster entity, TrxMasterRequest request);
}
