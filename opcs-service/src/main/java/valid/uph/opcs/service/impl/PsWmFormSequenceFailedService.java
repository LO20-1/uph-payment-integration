package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsWmFormSequenceFailed;
import valid.uph.opcs.mapper.PsWmFormSequenceFailedMapper;
import valid.uph.opcs.model.dto.PsWmFormSequenceFailedDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.UnusedFormRequest;
import valid.uph.opcs.model.request.WmFormSequenceFailedRequest;
import valid.uph.opcs.repository.PsWmFormSequenceFailedRepository;

/**
 * Service implementation for PsWmFormSequenceFailed.
 */
@Slf4j
@Service
public class PsWmFormSequenceFailedService extends
    BaseService<PsWmFormSequenceFailed, PsWmFormSequenceFailedDto, BaseRequest,
        PsWmFormSequenceFailedMapper, Long> {

    private final PsWmFormSequenceFailedRepository psWmFormSequenceFailedrepository;

    public PsWmFormSequenceFailedService(PsWmFormSequenceFailedRepository repository,
                                         PsWmFormSequenceFailedMapper mapper) {
        super(repository, mapper, PsWmFormSequenceFailed.class);
        this.psWmFormSequenceFailedrepository = repository;
    }

    @Override
    protected PsWmFormSequenceFailed mapToEntity(BaseRequest request) {
        if (request instanceof WmFormSequenceFailedRequest wmFormSequenceFailedRequest) {
            log.info("Mapping WmFormSequenceFailedRequest to entity: {}", wmFormSequenceFailedRequest);
            return mapper.toEntity(wmFormSequenceFailedRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsWmFormSequenceFailed entity, BaseRequest request) {
        if (request instanceof WmFormSequenceFailedRequest wmFormSequenceFailedRequest) {
            log.info("Updating entity [id={}] with request: {}", entity.getId(), wmFormSequenceFailedRequest);
            mapper.toUpdate(entity, wmFormSequenceFailedRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWmFormSequenceFailedDto mapEntityToDto(PsWmFormSequenceFailed entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        if (request instanceof WmFormSequenceFailedRequest wmFormSequenceFailedRequest) {
            log.info("Extracting entity ID from request: {}", wmFormSequenceFailedRequest.getId());
            return wmFormSequenceFailedRequest.getId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public PsWmFormSequenceFailed create(WmFormSequenceFailedRequest request) {
        log.info("Creating new PsWmFormSequenceFailed entry: {}", request);
        return repository.save(
            PsWmFormSequenceFailed.builder()
                .id(request.getId())
                .lastVal(request.getLastVal())
                .created(request.getCreated())
                .build()
        );
    }

    public void deleteUnusedForm(UnusedFormRequest request) {
        log.info("Deleting unused form with id={}, formUnused={}",
                 request.getFormUnusedId(), request.getFormUnused());
        psWmFormSequenceFailedrepository.deleteUnusedForm(request.getFormUnusedId(), request.getFormUnused());
    }
}
