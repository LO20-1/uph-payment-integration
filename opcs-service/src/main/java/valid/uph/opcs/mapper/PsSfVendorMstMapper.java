package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfVendorMst;
import valid.uph.opcs.model.dto.PsSfVendorMstDto;
import valid.uph.opcs.model.request.VendorMstRequest;

/**
 * The interface PsSfVendorMst mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsSfVendorMstMapper {

    PsSfVendorMstDto toDto(PsSfVendorMst entity);

    PsSfVendorMst toEntity(VendorMstRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfVendorMst entity, VendorMstRequest request);
}
