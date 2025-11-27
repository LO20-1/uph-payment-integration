package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsCsxEpayVw;
import valid.uph.opcs.model.dto.PsCsxEpayVwDto;
import valid.uph.opcs.model.request.CsxEpayVwRequest;

/**
 * Mapper for converting between PsCsxEpayVw entity, DTO, and update request objects.
 */
@Mapper(componentModel = "spring")
public interface PsCsxEpayVwMapper {

    PsCsxEpayVw toEntity(CsxEpayVwRequest request);

    PsCsxEpayVwDto toDto(PsCsxEpayVw entity);

    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "campusId", source = "request.campusId")
    @Mapping(target = "accountNbr", source = "request.accountNbr")
    @Mapping(target = "accountBalance", source = "request.accountBalance")
    @Mapping(target = "itemAmt", source = "request.itemAmt")
    @Mapping(target = "appliedAmt", source = "request.appliedAmt")
    @Mapping(target = "dueDt", source = "request.dueDt")
    @Mapping(target = "itemTerm", source = "request.itemTerm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsCsxEpayVw entity, CsxEpayVwRequest request);
}
