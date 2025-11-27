package valid.uph.webapp.mapper;

import org.mapstruct.*;
import valid.uph.webapp.model.dto.CaMasterDto;
import valid.uph.webapp.model.CaMaster;

@Mapper(componentModel = "spring")
public interface CaMasterMapper {
    CaMasterDto toDto(CaMaster entity);
    CaMaster toEntity(CaMasterDto dto);
}
