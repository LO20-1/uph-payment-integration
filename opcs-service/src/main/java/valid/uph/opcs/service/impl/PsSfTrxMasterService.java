package valid.uph.opcs.service.impl;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfTrxMaster;
import valid.uph.opcs.entity.TransactionMasterProjection;
import valid.uph.opcs.mapper.PsSfTrxMasterMapper;
import valid.uph.opcs.model.dto.PsSfTrxMasterDto;
import valid.uph.opcs.model.dto.TransactionMasterDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.TrxMasterRequest;
import valid.uph.opcs.repository.PsSfTrxMasterRepository;

/**
 * Service implementation for PsSfTrxMaster.
 */
@Slf4j
@Service
public class PsSfTrxMasterService
    extends BaseService<PsSfTrxMaster, PsSfTrxMasterDto, BaseRequest, PsSfTrxMasterMapper, String> {

    private final PsSfTrxMasterRepository psSfTrxMasterrepository;

    public PsSfTrxMasterService(PsSfTrxMasterRepository repository, PsSfTrxMasterMapper mapper) {
        super(repository, mapper, PsSfTrxMaster.class);
        this.psSfTrxMasterrepository = repository;
    }

    @Override
    protected PsSfTrxMaster mapToEntity(BaseRequest request) {
        if (request instanceof TrxMasterRequest trxMasterRequest) {
            log.info("Mapping to entity from request: {}", trxMasterRequest);
            return mapper.toEntity(trxMasterRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfTrxMaster entity, BaseRequest request) {
        log.info("Updating entity of class: {}", entityClass.getSimpleName());
        if (request instanceof TrxMasterRequest trxMasterRequest) {
            log.info("Update data: {}", trxMasterRequest);
            mapper.toUpdate(entity, trxMasterRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfTrxMasterDto mapEntityToDto(PsSfTrxMaster entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof TrxMasterRequest trxMasterRequest) {
            String id = trxMasterRequest.getTransactionId();
            log.info("Extracted ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<TransactionMasterDto> getDokuTransactions(String trxId) {
        log.info("Fetching Doku Transactions for trxId={}", trxId);
        List<TransactionMasterProjection> projections = psSfTrxMasterrepository.findTransactionMaster(trxId);

        List<TransactionMasterDto> result = projections.stream()
            .map(TransactionMasterDto::new)
            .toList();

        log.info("Found {} Doku transaction(s)", result.size());
        return result;
    }
}
