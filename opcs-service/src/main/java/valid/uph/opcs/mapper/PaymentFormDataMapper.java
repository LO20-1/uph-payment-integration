package valid.uph.opcs.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import valid.uph.opcs.entity.PaymentFormData;
import valid.uph.opcs.model.dto.PaymentFormDataDto;


/**
 * Mapper for converting between PsAcadProg entity, DTO, and update request objects.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentFormDataMapper {

    PaymentFormDataDto toDto(PaymentFormData entity);

}
