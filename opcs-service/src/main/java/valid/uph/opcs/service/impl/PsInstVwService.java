package valid.uph.opcs.service.impl;

import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.PsInstVw;
import valid.uph.opcs.mapper.PsInstVwMapper;
import valid.uph.opcs.model.dto.PsInstVwDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.InstVwRequest;
import valid.uph.opcs.repository.PsInstVwRepository;

@Slf4j
@Service
public class PsInstVwService
    extends BaseService<PsInstVw, PsInstVwDto, BaseRequest, PsInstVwMapper, String> {

    private final PsInstVwRepository psInstVwrepository;

    public PsInstVwService(PsInstVwRepository repository, PsInstVwMapper mapper) {
        super(repository, mapper, PsInstVw.class);
        this.psInstVwrepository = repository;
    }

    @Override
    protected PsInstVw mapToEntity(BaseRequest request) {
        if (request instanceof InstVwRequest instVwRequest) {
            log.info("Mapping to entity from request: {}", instVwRequest);
            return mapper.toEntity(instVwRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsInstVw entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof InstVwRequest instVwRequest) {
            log.info("Data to be updated: {}", instVwRequest);
            mapper.toUpdate(entity, instVwRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsInstVwDto mapEntityToDto(PsInstVw entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof InstVwRequest instVwRequest) {
            log.info("ID: {}", instVwRequest.getInstitution());
            return instVwRequest.getInstitution();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public PsInstVwDto findByInst(String inst) {
        log.info("Retrieving PsInstVw by institution: {}", inst);
        PsInstVw psInstVw = psInstVwrepository.findDescrFormal(inst);
        PsInstVwDto dto = mapEntityToDto(psInstVw);
        log.info("Data retrieved: {}", dto);
        return dto;
    }
}
