package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfWpReversal;
import valid.uph.opcs.mapper.PsSfWpReversalMapper;
import valid.uph.opcs.model.dto.PsSfWpReversalDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpReversalRequest;
import valid.uph.opcs.repository.PsSfWpReversalRepository;

@Slf4j
@Service
public class PsSfWpReversalService extends
    BaseService<PsSfWpReversal, PsSfWpReversalDto, BaseRequest, PsSfWpReversalMapper, String> {

    private final PsSfWpReversalRepository psSfWpReversalrepository;

    public PsSfWpReversalService(PsSfWpReversalRepository repository, PsSfWpReversalMapper mapper) {
        super(repository, mapper, PsSfWpReversal.class);
        this.psSfWpReversalrepository = repository;
    }

    @Override
    protected PsSfWpReversal mapToEntity(BaseRequest request) {
        if (request instanceof WpReversalRequest wpReversalRequest) {
            log.info("Mapping WpReversalRequest to entity: {}", wpReversalRequest);
            return mapper.toEntity(wpReversalRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWpReversal entity, BaseRequest request) {
        if (request instanceof WpReversalRequest wpReversalRequest) {
            log.info("Updating PsSfWpReversal entity [{}] with request: {}", entity.getLogId(), wpReversalRequest);
            mapper.toUpdate(entity, wpReversalRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfWpReversalDto mapEntityToDto(PsSfWpReversal entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpReversalRequest wpReversalRequest) {
            String logId = String.valueOf(wpReversalRequest.getLogId());
            log.info("Extracted logId from request: {}", logId);
            return logId;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }
}
