package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsCsxEpayInqry;
import valid.uph.opcs.model.dto.PsCsxEpayInqryDto;
import valid.uph.opcs.model.request.CsxEpayInqryRequest;

/**
 * Mapper for converting between PsCsxEpayInqry entity, DTO, and update request objects.
 */
@Mapper(componentModel = "spring", uses = {PsCsxEpayVwMapper.class})
public interface PsCsxEpayInqryMapper {

    PsCsxEpayInqry toEntity(CsxEpayInqryRequest request);

    PsCsxEpayInqryDto toDto(PsCsxEpayInqry entity);

    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "campusId", source = "request.campusId")
    @Mapping(target = "name", source = "request.name")
    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "intakeYear", source = "request.intakeYear")
    @Mapping(target = "itemTerm", source = "request.itemTerm")
    @Mapping(target = "accountNbr", source = "request.accountNbr")
    @Mapping(target = "dueAmt", source = "request.dueAmt")
    @Mapping(target = "dueDt", source = "request.dueDt")
    @Mapping(target = "balanceAmt", source = "request.balanceAmt")
    @Mapping(target = "accountNbr1", source = "request.accountNbr1")
    @Mapping(target = "itemAmt1", source = "request.itemAmt1")
    @Mapping(target = "currentTerm", source = "request.currentTerm")
    @Mapping(target = "currentYear", source = "request.currentYear")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsCsxEpayInqry entity, CsxEpayInqryRequest request);
}
