package valid.uph.webapp.mapper;

import org.mapstruct.Mapper;
import valid.uph.webapp.model.dto.UphAreaMasterDto;
import valid.uph.webapp.model.UphAreaMaster;

@Mapper(componentModel = "spring")
public interface UphAreaMasterMapper {
    UphAreaMasterDto toDto(UphAreaMaster entity);
    UphAreaMaster toEntity(UphAreaMasterDto dto);
}

