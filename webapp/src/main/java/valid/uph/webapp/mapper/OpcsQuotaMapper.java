package valid.uph.webapp.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import valid.uph.webapp.model.OpcsQuota;
import valid.uph.webapp.model.dto.OpcsQuotaDto;

@Mapper(componentModel = "spring")
public interface OpcsQuotaMapper {
    @Mapping(target = "id.areaCode", source = "areaCode")
    @Mapping(target = "id.acadProg", source = "acadProg")
    @Mapping(target = "id.strm", source = "strm")
    OpcsQuota toEntity(OpcsQuotaDto dto);

    @Mapping(source = "id.areaCode", target = "areaCode")
    @Mapping(source = "id.acadProg", target = "acadProg")
    @Mapping(source = "id.strm", target = "strm")
    OpcsQuotaDto toDto(OpcsQuota entity);
    
    List<OpcsQuotaDto> toDtoList(List<OpcsQuota> list);
}
