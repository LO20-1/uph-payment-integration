package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsWmFormSequence;
import valid.uph.opcs.mapper.PsWmFormSequenceMapper;
import valid.uph.opcs.model.dto.PsWmFormSequenceDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.PaymentFormRequest;
import valid.uph.opcs.model.request.WmFormSequenceRequest;
import valid.uph.opcs.repository.PsWmFormSequenceRepository;

/**
 * Service implementation for PsWmFormSequence.
 */
@Slf4j
@Service
public class PsWmFormSequenceService
    extends BaseService<PsWmFormSequence, PsWmFormSequenceDto, BaseRequest,
        PsWmFormSequenceMapper, Long> {

    private final PsWmFormSequenceRepository psWmFormSequencerepository;

    public PsWmFormSequenceService(PsWmFormSequenceRepository repository,
                                   PsWmFormSequenceMapper mapper) {
        super(repository, mapper, PsWmFormSequence.class);
        this.psWmFormSequencerepository = repository;
    }

    @Override
    protected PsWmFormSequence mapToEntity(BaseRequest request) {
        if (request instanceof WmFormSequenceRequest wmFormSequenceRequest) {
            log.info("Mapping WmFormSequenceRequest to entity: {}", wmFormSequenceRequest);
            return mapper.toEntity(wmFormSequenceRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsWmFormSequence entity, BaseRequest request) {
        if (request instanceof WmFormSequenceRequest wmFormSequenceRequest) {
            log.info("Updating entity [id={}] with request: {}", entity.getId(), wmFormSequenceRequest);
            mapper.toUpdate(entity, wmFormSequenceRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWmFormSequenceDto mapEntityToDto(PsWmFormSequence entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        if (request instanceof WmFormSequenceRequest wmFormSequenceRequest) {
            log.info("Extracting entity ID from request: {}", wmFormSequenceRequest.getId());
            return wmFormSequenceRequest.getId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public void updatePaymentForm(Long id, PaymentFormRequest request) {
        log.info("Updating form payment [id={}] with request: {}", id, request);
        psWmFormSequencerepository.updateFormPayment(id, request.getLastCtrNumber(), request.getLastCtrRstDt());
    }
}
