package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsMsgCatDefine;
import valid.uph.opcs.model.dto.PsMsgCatDefineDto;
import valid.uph.opcs.model.request.MsgCatDefineRequest;

/**
 * The interface PsMsgCatDefine mapper.
 */
@Mapper(componentModel = "spring", uses = {PsMsgCatDefine.class})
public interface PsMsgCatDefineMapper {
    PsMsgCatDefineDto toDto(PsMsgCatDefine entity);

    PsMsgCatDefine toEntity(MsgCatDefineRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsMsgCatDefine entity, MsgCatDefineRequest request);
}
