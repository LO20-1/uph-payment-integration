package valid.uph.opcs.service.impl;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsWpSuspect;
import valid.uph.opcs.entity.SuspectProjection;
import valid.uph.opcs.mapper.PsWpSuspectMapper;
import valid.uph.opcs.model.dto.PsWpSuspectDto;
import valid.uph.opcs.model.dto.SuspectDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpSuspectRequest;
import valid.uph.opcs.repository.PsWpSuspectRepository;

/**
 * Service implementation for PsWpSuspect.
 */
@Slf4j
@Service
public class PsWpSuspectService extends
    BaseService<PsWpSuspect, PsWpSuspectDto, BaseRequest, PsWpSuspectMapper, Long> {

    private final PsWpSuspectRepository psWpSuspectrepository;

    public PsWpSuspectService(PsWpSuspectRepository repository,
                              PsWpSuspectMapper mapper) {
        super(repository, mapper, PsWpSuspect.class);
        this.psWpSuspectrepository = repository;
    }

    @Override
    protected PsWpSuspect mapToEntity(BaseRequest request) {
        if (request instanceof WpSuspectRequest wpSuspectRequest) {
            log.info("Mapping WpSuspectRequest to entity: {}", wpSuspectRequest);
            return mapper.toEntity(wpSuspectRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsWpSuspect entity, BaseRequest request) {
        if (request instanceof WpSuspectRequest wpSuspectRequest) {
            log.info("Updating PsWpSuspect entity with ID [{}] using request: {}", entity.getLogId(), wpSuspectRequest);
            mapper.toUpdate(entity, wpSuspectRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWpSuspectDto mapEntityToDto(PsWpSuspect entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        if (request instanceof WpSuspectRequest wpSuspectRequest) {
            log.info("Extracting entity ID from WpSuspectRequest: {}", wpSuspectRequest.getLogId());
            return wpSuspectRequest.getLogId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<SuspectDto> findSuspect() {
        log.info("Fetching all suspect projections");
        List<SuspectProjection> projections = psWpSuspectrepository.findSuspect();
        log.info("Found {} suspect entries", projections.size());
        return projections.stream().map(SuspectDto::new).toList();
    }
}
