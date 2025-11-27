package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWebPayLog;
import valid.uph.opcs.model.dto.PsWebPayLogDto;
import valid.uph.opcs.model.request.WebPayLogRequest;

/**
 * The interface PsWebPayLog mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWebPayLog.class})
public interface PsWebPayLogMapper {

    PsWebPayLogDto toDto(PsSfWebPayLog entity);

    PsSfWebPayLog toEntity(WebPayLogRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWebPayLog entity, WebPayLogRequest request);
}
