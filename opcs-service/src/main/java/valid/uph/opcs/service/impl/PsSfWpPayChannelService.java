package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfWpPayChannel;
import valid.uph.opcs.mapper.PsSfWpPayChannelMapper;
import valid.uph.opcs.model.dto.PsSfWpPayChannelDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpPayChannelRequest;
import valid.uph.opcs.repository.PsSfWpPayChannelRepository;

@Slf4j
@Service
public class PsSfWpPayChannelService extends
    BaseService<PsSfWpPayChannel, PsSfWpPayChannelDto, BaseRequest, PsSfWpPayChannelMapper, String> {

    private final PsSfWpPayChannelRepository psSfWpPayChannelrepository;

    public PsSfWpPayChannelService(PsSfWpPayChannelRepository repository,
                                   PsSfWpPayChannelMapper mapper) {
        super(repository, mapper, PsSfWpPayChannel.class);
        this.psSfWpPayChannelrepository = repository;
    }

    @Override
    protected PsSfWpPayChannel mapToEntity(BaseRequest request) {
        if (request instanceof WpPayChannelRequest wpPayChannelRequest) {
            log.info("Mapping WpPayChannelRequest to entity: {}", wpPayChannelRequest);
            return mapper.toEntity(wpPayChannelRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWpPayChannel entity, BaseRequest request) {
        if (request instanceof WpPayChannelRequest wpPayChannelRequest) {
            log.info("Updating entity {} with data: {}", entity, wpPayChannelRequest);
            mapper.toUpdate(entity, wpPayChannelRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfWpPayChannelDto mapEntityToDto(PsSfWpPayChannel entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpPayChannelRequest wpPayChannelRequest) {
            String caId = wpPayChannelRequest.getCaId();
            log.info("Extracted CaId from request: {}", caId);
            return caId;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfWpPayChannelDto> findChannel(String caId, String payChannel, String flag) {
        log.info("Finding channel with caId={}, payChannel={}, flag={}", caId, payChannel, flag);

        List<PsSfWpPayChannel> channelList = psSfWpPayChannelrepository.findChannel(caId, payChannel, flag);
        List<PsSfWpPayChannelDto> channelDtoList = new ArrayList<>();

        for (PsSfWpPayChannel entity : channelList) {
            channelDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved {} PsSfWpPayChannelDto entries", channelDtoList.size());
        return channelDtoList;
    }
}
