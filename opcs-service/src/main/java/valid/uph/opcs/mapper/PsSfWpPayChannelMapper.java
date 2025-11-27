package valid.uph.opcs.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import valid.uph.opcs.entity.PsSfWpPayChannel;
import valid.uph.opcs.model.dto.PsSfWpPayChannelDto;
import valid.uph.opcs.model.request.WpPayChannelRequest;

/**
 * The interface PsSfWpPayChannel mapper.
 */
@Mapper(componentModel = "spring", uses = {PsSfWpPayChannel.class})
public interface PsSfWpPayChannelMapper {

    PsSfWpPayChannelDto toDto(PsSfWpPayChannel entity);

    PsSfWpPayChannel toEntity(WpPayChannelRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget PsSfWpPayChannel entity, WpPayChannelRequest request);
}
