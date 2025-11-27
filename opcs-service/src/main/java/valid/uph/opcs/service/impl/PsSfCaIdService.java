package valid.uph.opcs.service.impl;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.DokuChannelProjection;
import valid.uph.opcs.entity.PsSfCaId;
import valid.uph.opcs.mapper.PsSfCaIdMapper;
import valid.uph.opcs.model.dto.DokuChannelDto;
import valid.uph.opcs.model.dto.PsSfCaIdDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.SfCaIdRequest;
import valid.uph.opcs.repository.PsSfCaIdRepository;

/**
 * Service implementation for PsSfCaId.
 */
@Slf4j
@Service
public class PsSfCaIdService
    extends BaseService<PsSfCaId, PsSfCaIdDto, BaseRequest, PsSfCaIdMapper, String> {

    private final PsSfCaIdRepository psSfCaIdrepository;

    public PsSfCaIdService(PsSfCaIdRepository repository, PsSfCaIdMapper mapper) {
        super(repository, mapper, PsSfCaId.class);
        this.psSfCaIdrepository = repository;
    }

    @Override
    protected PsSfCaId mapToEntity(BaseRequest request) {
        if (request instanceof SfCaIdRequest sfCaIdRequest) {
            log.info("Mapping to entity from request: {}", sfCaIdRequest);
            return mapper.toEntity(sfCaIdRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfCaId entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof SfCaIdRequest sfCaIdRequest) {
            log.info("Data to be updated: {}", sfCaIdRequest);
            mapper.toUpdate(entity, sfCaIdRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfCaIdDto mapEntityToDto(PsSfCaId entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof SfCaIdRequest sfCaIdRequest) {
            String id = sfCaIdRequest.getChannelId();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<DokuChannelDto> getChannelId(String institution, String caId, String flag) {
        log.info("Retrieving channel ID with institution: {}, caId: {}, flag: {}", institution, caId, flag);
        List<DokuChannelProjection> projections = psSfCaIdrepository.findChannelId(institution, caId, flag);
        List<DokuChannelDto> dtoList = projections.stream().map(DokuChannelDto::new).toList();
        log.info("Retrieved channel data: {}", dtoList);
        return dtoList;
    }
}
