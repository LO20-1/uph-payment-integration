package valid.uph.opcs.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import valid.uph.opcs.entity.PsSfTrxDoku;
import valid.uph.opcs.mapper.PsSfTrxDokuMapper;
import valid.uph.opcs.model.dto.PsSfTrxDokuDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.TrxDokuRequest;
import valid.uph.opcs.model.request.UpdateDokuStatusRequest;
import valid.uph.opcs.repository.PsSfTrxDokuRepository;

@Slf4j
@Service
public class PsSfTrxDokuService
    extends BaseService<PsSfTrxDoku, PsSfTrxDokuDto, BaseRequest, PsSfTrxDokuMapper, String> {

    private final PsSfTrxDokuRepository psSfTrxDokurepository;

    public PsSfTrxDokuService(PsSfTrxDokuRepository repository, PsSfTrxDokuMapper mapper) {
        super(repository, mapper, PsSfTrxDoku.class);
        this.psSfTrxDokurepository = repository;
    }

    @Override
    protected PsSfTrxDoku mapToEntity(BaseRequest request) {
        if (request instanceof TrxDokuRequest trxDokuRequest) {
            log.info("Mapping to entity from request: {}", trxDokuRequest);
            return mapper.toEntity(trxDokuRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfTrxDoku entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof TrxDokuRequest trxDokuRequest) {
            log.info("Data to be updated: {}", trxDokuRequest);
            mapper.toUpdate(entity, trxDokuRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfTrxDokuDto mapEntityToDto(PsSfTrxDoku entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof TrxDokuRequest trxDokuRequest) {
            String id = trxDokuRequest.getTransactionId();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfTrxDokuDto> getCurrentTransaction(String trxId, String sessionId,
                                                      BigDecimal amount, Long effSeq) {
        log.info("Finding current transaction for trxId={}, sessionId={}, amount={}, effSeq={}",
                 trxId, sessionId, amount, effSeq);
        List<PsSfTrxDoku> dokuTrxList =
            psSfTrxDokurepository.findCurrentTransaction(trxId, sessionId, amount, effSeq);

        List<PsSfTrxDokuDto> result = new ArrayList<>();
        for (PsSfTrxDoku entity : dokuTrxList) {
            result.add(mapper.toDto(entity));
        }

        log.info("Found {} transaction(s)", result.size());
        return result;
    }

    public List<PsSfTrxDokuDto> getCurrentMaxTransaction(String trxId) {
        log.info("Finding current max transaction for trxId={}", trxId);
        List<PsSfTrxDoku> dokuTrxList = psSfTrxDokurepository.findCurrentMaxTransaction(trxId);
        List<PsSfTrxDokuDto> result = new ArrayList<>();
        for (PsSfTrxDoku entity : dokuTrxList) {
            result.add(mapper.toDto(entity));
        }
        log.info("Found {} max transaction(s)", result.size());
        return result;
    }

    public List<PsSfTrxDokuDto> getExtraAdmin(String trxId, Long effseq) {
        log.info("Finding extra admin records for trxId={}, effSeq={}", trxId, effseq);
        List<PsSfTrxDoku> dokuTrxList = psSfTrxDokurepository.findExtraAdmin(trxId, effseq);
        List<PsSfTrxDokuDto> result = new ArrayList<>();
        for (PsSfTrxDoku entity : dokuTrxList) {
            result.add(mapper.toDto(entity));
        }
        log.info("Found {} extra admin record(s)", result.size());
        return result;
    }

    @Transactional
    public Boolean updateStatus(UpdateDokuStatusRequest request) {
        log.info("Updating status for trxId={}, approvalCode={}", request.getTransactionId(), request.getApprovalCode());
        try {
            psSfTrxDokurepository.updateStatus(
                request.getApprovalCode(),
                request.getPaymentCode(),
                request.getBankNm(),
                String.valueOf(request.getPaymentDateTime()),
                request.getTransactionId()
            );
            log.info("Status updated successfully for trxId={}", request.getTransactionId());
            return true;
        } catch (Exception ex) {
            log.error("Failed to update status for trxId={}", request.getTransactionId(), ex);
            return false;
        }
    }

    public PsSfTrxDokuDto create(TrxDokuRequest request) {
        log.info("Creating new transaction: {}", request);
        PsSfTrxDoku entity = mapToEntity(request);

        if (entity.getAmount() == null) {
            entity.setAmount(BigDecimal.ZERO);
            log.info("Amount is null, setting default value to 0");
        }

        PsSfTrxDoku savedEntity = repository.save(entity);
        log.info("Transaction saved with ID: {}", savedEntity.getTransactionId());

        return convertToDto(savedEntity);
    }
}
