package valid.uph.webapp.mapper;

import org.mapstruct.Mapper;
import valid.uph.webapp.model.BeasiswaBlock;
import valid.uph.webapp.model.dto.BeasiswaBlockDto;

@Mapper(componentModel = "spring")
public interface BeasiswaBlockMapper {
    BeasiswaBlockDto toDto(BeasiswaBlock entity);
    BeasiswaBlock toEntity(BeasiswaBlockDto dto);
}
