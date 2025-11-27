package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsEmailAddresses;
import valid.uph.opcs.model.dto.PsEmailAddressDto;
import valid.uph.opcs.model.request.EmailAddressesRequest;

/**
 * The interface PsSfEpayDet mapper.
 */
@Mapper(componentModel = "spring", uses = {PsEmailAddresses.class})
public interface PsEmailAddressMapper {
    PsEmailAddressDto toDto(PsEmailAddresses entity);

    PsEmailAddresses toEntity(EmailAddressesRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsEmailAddresses entity, EmailAddressesRequest request);

}
