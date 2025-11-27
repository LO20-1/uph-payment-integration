package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsUSfWpExclude;
import valid.uph.opcs.mapper.PsUsfWpExcludeMapper;
import valid.uph.opcs.model.dto.PsUsfWpExcludeDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.ValidateExcludeRequest;
import valid.uph.opcs.model.request.WpExcludeRequest;
import valid.uph.opcs.repository.PsUsfWpExcludeRepository;

/**
 * Service implementation for PsUSfWpExclude.
 */
@Slf4j
@Service
public class PsUsfWpExcludeService
    extends BaseService<PsUSfWpExclude, PsUsfWpExcludeDto, BaseRequest, PsUsfWpExcludeMapper, String> {

    private final PsUsfWpExcludeRepository psUsfWpExcluderepository;

    public PsUsfWpExcludeService(PsUsfWpExcludeRepository repository, PsUsfWpExcludeMapper mapper) {
        super(repository, mapper, PsUSfWpExclude.class);
        this.psUsfWpExcluderepository = repository;
    }

    @Override
    protected PsUSfWpExclude mapToEntity(BaseRequest request) {
        if (request instanceof WpExcludeRequest wpExcludeRequest) {
            log.info("Mapping WpExcludeRequest to entity: {}", wpExcludeRequest);
            return mapper.toEntity(wpExcludeRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsUSfWpExclude entity, BaseRequest request) {
        if (request instanceof WpExcludeRequest wpExcludeRequest) {
            log.info("Updating PsUSfWpExclude entity [{}] with request: {}", entity.getEmplid(), wpExcludeRequest);
            mapper.toUpdate(entity, wpExcludeRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsUsfWpExcludeDto mapEntityToDto(PsUSfWpExclude entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpExcludeRequest wpExcludeRequest) {
            log.info("Extracting entity ID from WpExcludeRequest: {}", wpExcludeRequest.getEmplid());
            return wpExcludeRequest.getEmplid();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsUsfWpExcludeDto> getValidatedEmplid(ValidateExcludeRequest request) {
        log.info("Validating Exclude Emplid with params: studentId={}, emplid={}, currentEmplid={}",
            request.getStudentId(), request.getEmplid(), request.getCurrentEmplid());

        List<PsUSfWpExclude> psUSfWpExcludeList =
            psUsfWpExcluderepository.getExcludeEmplid(request.getStudentId(), request.getEmplid(),
                request.getCurrentEmplid());

        List<PsUsfWpExcludeDto> psUsfWpExcludeDtoList = new ArrayList<>();

        for (PsUSfWpExclude entity : psUSfWpExcludeList) {
            psUsfWpExcludeDtoList.add(mapper.toDto(entity));
        }

        return psUsfWpExcludeDtoList;
    }
}
