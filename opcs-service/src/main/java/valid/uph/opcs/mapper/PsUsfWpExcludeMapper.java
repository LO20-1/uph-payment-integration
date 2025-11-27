package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsUSfWpExclude;
import valid.uph.opcs.model.dto.PsUsfWpExcludeDto;
import valid.uph.opcs.model.request.WpExcludeRequest;

/**
 * The interface PsUSfWpExclude mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsUsfWpExcludeMapper {

    PsUsfWpExcludeDto toDto(PsUSfWpExclude entity);

    PsUSfWpExclude toEntity(WpExcludeRequest request);

    @Mapping(target = "emplid", source = "request.emplid")
    @Mapping(target = "sccRowAddDttm", source = "request.sccRowAddDttm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsUSfWpExclude entity, WpExcludeRequest request);

}
