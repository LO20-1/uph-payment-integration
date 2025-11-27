package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsStdntCarTerm;
import valid.uph.opcs.mapper.PsStdntCarTermMapper;
import valid.uph.opcs.model.dto.PsStdntCarTermDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.StdntCarTermRequest;
import valid.uph.opcs.repository.PsStdntCarTermRepository;

/**
 * Service implementation for PsStdntCarTerm.
 */
@Slf4j
@Service
public class PsStdntCarTermService
    extends BaseService<PsStdntCarTerm, PsStdntCarTermDto, BaseRequest, PsStdntCarTermMapper, String> {

    public PsStdntCarTermService(PsStdntCarTermRepository repository, PsStdntCarTermMapper mapper) {
        super(repository, mapper, PsStdntCarTerm.class);
    }

    @Override
    protected PsStdntCarTerm mapToEntity(BaseRequest request) {
        if (request instanceof StdntCarTermRequest stdntCarTermRequest) {
            log.info("Mapping StdntCarTermRequest to entity: {}", stdntCarTermRequest);
            return mapper.toEntity(stdntCarTermRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsStdntCarTerm entity, BaseRequest request) {
        if (request instanceof StdntCarTermRequest stdntCarTermRequest) {
            log.info("Updating PsStdntCarTerm entity [{}] with request: {}", entity.getEmplid(), stdntCarTermRequest);
            mapper.toUpdate(entity, stdntCarTermRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsStdntCarTermDto mapEntityToDto(PsStdntCarTerm entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof StdntCarTermRequest stdntCarTermRequest) {
            String emplid = stdntCarTermRequest.getEmplid();
            log.info("Extracted emplid from request: {}", emplid);
            return emplid;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }
}
