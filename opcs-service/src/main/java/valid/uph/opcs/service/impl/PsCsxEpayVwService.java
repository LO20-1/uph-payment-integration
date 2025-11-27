package valid.uph.opcs.service.impl;

import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.PsCsxEpayVw;
import valid.uph.opcs.mapper.PsCsxEpayVwMapper;
import valid.uph.opcs.model.dto.PsCsxEpayVwDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.CsxEpayVwRequest;
import valid.uph.opcs.repository.PsCsxEpayVwRepository;

/**
 * Service implementation for PsCsxEpayVw.
 */
@Slf4j
@Service
public class PsCsxEpayVwService extends
    BaseService<PsCsxEpayVw, PsCsxEpayVwDto, BaseRequest, PsCsxEpayVwMapper, String> {

    private final PsCsxEpayVwRepository psCsxEpayVwrepository;

    public PsCsxEpayVwService(PsCsxEpayVwRepository repository, PsCsxEpayVwMapper mapper) {
        super(repository, mapper, PsCsxEpayVw.class);
        this.psCsxEpayVwrepository = repository;
    }

    @Override
    protected PsCsxEpayVw mapToEntity(BaseRequest request) {
        if (request instanceof CsxEpayVwRequest csxEpayVwRequest) {
            log.info("Mapping to entity from request: {}", csxEpayVwRequest);
            return mapper.toEntity(csxEpayVwRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsCsxEpayVw entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof CsxEpayVwRequest csxEpayVwRequest) {
            log.info("Data to be updated: {}", csxEpayVwRequest);
            mapper.toUpdate(entity, csxEpayVwRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsCsxEpayVwDto mapEntityToDto(PsCsxEpayVw entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof CsxEpayVwRequest csxEpayVwRequest) {
            log.info("ID: {}", csxEpayVwRequest.getEmplid());
            return csxEpayVwRequest.getEmplid();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }
}
