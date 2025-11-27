package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsWmFormSequenceFailed;
import valid.uph.opcs.model.dto.PsWmFormSequenceFailedDto;
import valid.uph.opcs.model.request.WmFormSequenceFailedRequest;

/**
 * The interface PsWmFormSequenceFailed mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsWmFormSequenceFailedMapper {

    PsWmFormSequenceFailedDto toDto(PsWmFormSequenceFailed entity);

    PsWmFormSequenceFailed toEntity(WmFormSequenceFailedRequest request);

    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "lastVal", source = "request.lastVal")
    @Mapping(target = "created", source = "request.created")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsWmFormSequenceFailed entity,
                  WmFormSequenceFailedRequest request);
}
