package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfEpayInqry;
import valid.uph.opcs.model.dto.PsSfEpayInqryDto;
import valid.uph.opcs.model.request.EpayInquiryRequest;

/**
 * The interface PsSfEpayInqry mapper.
 */
@Mapper(componentModel = "spring", uses = {PsAdmApplProgMapper.class})
public interface PsSfEpayInqryMapper {

    PsSfEpayInqryDto toDto(PsSfEpayInqry entity);

    PsSfEpayInqry toEntity(EpayInquiryRequest request);

    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "campusId", source = "request.campusId")
    @Mapping(target = "name", source = "request.name")
    @Mapping(target = "acadCareer", source = "request.acadCareer")
    @Mapping(target = "acadProg", source = "request.acadProg")
    @Mapping(target = "acadYear", source = "request.acadYear")
    @Mapping(target = "strm", source = "request.strm")
    @Mapping(target = "acadYearCl", source = "request.acadYearCl")
    @Mapping(target = "itemType", source = "request.itemType")
    @Mapping(target = "itemNbr", source = "request.itemNbr")
    @Mapping(target = "descr", source = "request.descr")
    @Mapping(target = "usffmaamt", source = "request.usffmaamt")
    @Mapping(target = "dueDt", source = "request.dueDt")
    @Mapping(target = "businessUnit", source = "request.businessUnit")
    @Mapping(target = "sccRowAddDttm", source = "request.sccRowAddDttm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfEpayInqry entity, EpayInquiryRequest request);

}
