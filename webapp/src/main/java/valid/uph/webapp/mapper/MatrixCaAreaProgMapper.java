package valid.uph.webapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import valid.uph.webapp.model.dto.MatrixCaAreaProgDto;
import valid.uph.webapp.model.MatrixCaAreaProg;

@Mapper(componentModel = "spring")
public interface MatrixCaAreaProgMapper {
    @Mapping(source = "id.caId", target = "caId")
    @Mapping(source = "id.areaCode", target = "areaCode")
    @Mapping(source = "id.acadProg", target = "acadProg")
    @Mapping(source = "id.beginEffectiveDate", target = "beginEffectiveDate")
    @Mapping(source = "id.endEffectiveDate", target = "endEffectiveDate")
    MatrixCaAreaProgDto toDto(MatrixCaAreaProg entity);

    @Mapping(target = "id.caId", source = "caId")
    @Mapping(target = "id.areaCode", source = "areaCode")
    @Mapping(target = "id.acadProg", source = "acadProg")
    @Mapping(target = "id.beginEffectiveDate", source = "beginEffectiveDate")
    @Mapping(target = "id.endEffectiveDate", source = "endEffectiveDate")
    MatrixCaAreaProg toEntity(MatrixCaAreaProgDto dto);
}

