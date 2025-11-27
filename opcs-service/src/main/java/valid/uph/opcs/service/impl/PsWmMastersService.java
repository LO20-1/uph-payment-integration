package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsWmMasters;
import valid.uph.opcs.mapper.PsWmMastersMapper;
import valid.uph.opcs.model.dto.PsWmMastersDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WmMastersRequest;
import valid.uph.opcs.repository.PsWmMastersRepository;

/**
 * Service implementation for PsWmMasters.
 */
@Slf4j
@Service
public class PsWmMastersService
    extends BaseService<PsWmMasters, PsWmMastersDto, BaseRequest, PsWmMastersMapper, Long> {

    public PsWmMastersService(PsWmMastersRepository repository,
                              PsWmMastersMapper mapper) {
        super(repository, mapper, PsWmMasters.class);
    }

    @Override
    protected PsWmMasters mapToEntity(BaseRequest request) {
        if (request instanceof WmMastersRequest wmMastersRequest) {
            log.info("Mapping WmMastersRequest to entity: {}", wmMastersRequest);
            return mapper.toEntity(wmMastersRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsWmMasters entity, BaseRequest request) {
        if (request instanceof WmMastersRequest wmMastersRequest) {
            log.info("Updating entity [id={}] with request: {}", entity.getId(), wmMastersRequest);
            mapper.toUpdate(entity, wmMastersRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWmMastersDto mapEntityToDto(PsWmMasters entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        if (request instanceof WmMastersRequest wmMastersRequest) {
            log.info("Extracting entity ID from request: {}", wmMastersRequest.getId());
            return wmMastersRequest.getId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }
}
