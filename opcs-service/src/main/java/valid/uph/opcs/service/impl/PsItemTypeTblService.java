package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsItemTypeTbl;
import valid.uph.opcs.mapper.PsItemTypeTblMapper;
import valid.uph.opcs.model.dto.PsItemTypeTblDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.ItemTypeRequest;
import valid.uph.opcs.repository.PsItemTypeTblRepository;

/**
 * Service implementation for PsItemTypeTbl.
 */
@Slf4j
@Service
public class PsItemTypeTblService
    extends BaseService<PsItemTypeTbl, PsItemTypeTblDto, BaseRequest, PsItemTypeTblMapper, String> {

    public PsItemTypeTblService(PsItemTypeTblRepository repository, PsItemTypeTblMapper mapper) {
        super(repository, mapper, PsItemTypeTbl.class);
    }

    @Override
    protected PsItemTypeTbl mapToEntity(BaseRequest request) {
        if (request instanceof ItemTypeRequest itemTypeRequest) {
            log.info("Mapping to entity from request: {}", itemTypeRequest);
            return mapper.toEntity(itemTypeRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsItemTypeTbl entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof ItemTypeRequest itemTypeRequest) {
            log.info("Data to be updated: {}", itemTypeRequest);
            mapper.toUpdate(entity, itemTypeRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsItemTypeTblDto mapEntityToDto(PsItemTypeTbl entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof ItemTypeRequest itemTypeRequest) {
            log.info("ID: {}", itemTypeRequest.getSetId());
            return itemTypeRequest.getSetId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }
}
