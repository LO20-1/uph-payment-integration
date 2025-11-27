package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.opcs.entity.PsSfWebPayLog;
import valid.uph.opcs.mapper.PsWebPayLogMapper;
import valid.uph.opcs.model.dto.PsWebPayLogDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WebPayLogRequest;
import valid.uph.opcs.repository.PsWebPayLogRepository;

@Slf4j
@Service
public class PsSfWebPayLogService
    extends BaseService<PsSfWebPayLog, PsWebPayLogDto, BaseRequest, PsWebPayLogMapper, String> {

    private final PsWebPayLogRepository psWebPayLogrepository;

    public PsSfWebPayLogService(PsWebPayLogRepository repository, PsWebPayLogMapper mapper) {
        super(repository, mapper, PsSfWebPayLog.class);
        this.psWebPayLogrepository = repository;
    }

    @Override
    protected PsSfWebPayLog mapToEntity(BaseRequest request) {
        if (request instanceof WebPayLogRequest webPayLogRequest) {
            log.info("Mapping WebPayLogRequest to entity: {}", webPayLogRequest);
            return mapper.toEntity(webPayLogRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWebPayLog entity, BaseRequest request) {
        if (request instanceof WebPayLogRequest webPayLogRequest) {
            log.info("Updating entity: {}, with request: {}", entity, webPayLogRequest);
            mapper.toUpdate(entity, webPayLogRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWebPayLogDto mapEntityToDto(PsSfWebPayLog entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WebPayLogRequest webPayLogRequest) {
            String trxId = webPayLogRequest.getTransactionId();
            log.info("Extracted transaction ID: {}", trxId);
            return trxId;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    @Transactional
    public Boolean createManual(WebPayLogRequest request) {
        try {
            log.info("Creating manual web pay log: {}", request);
            psWebPayLogrepository.insert(
                request.getCaId(),
                request.getEmplid(),
                request.getTransactionId(),
                request.getMsgEventData(),
                request.getResponseCode(),
                request.getUrl()
            );
            return true;
        } catch (Exception ex) {
            log.error("Error inserting manual WebPayLog: {}", ex.getMessage(), ex);
        }
        return false;
    }

    @Transactional
    public Boolean updateStatus(String trxId) {
        try {
            log.info("Updating status for transaction ID: {}", trxId);
            psWebPayLogrepository.updateStatus(trxId);
            return true;
        } catch (Exception ex) {
            log.error("Error updating status for transaction ID {}: {}", trxId, ex.getMessage(), ex);
        }
        return false;
    }

    public List<PsWebPayLogDto> getRedirectLog(String caId, String studentId, String trxId,
                                               String eventMsg) {
        log.info("Fetching redirect logs with caId={}, studentId={}, trxId={}, eventMsg={}",
                 caId, studentId, trxId, eventMsg);

        List<PsSfWebPayLog> webPayLogList =
            psWebPayLogrepository.findRedirectLog(caId, studentId, trxId, eventMsg);

        List<PsWebPayLogDto> webPayLogDtoList = new ArrayList<>();
        for (PsSfWebPayLog entity : webPayLogList) {
            webPayLogDtoList.add(mapper.toDto(entity));
        }

        log.info("Fetched {} redirect logs", webPayLogDtoList.size());
        return webPayLogDtoList;
    }
}
