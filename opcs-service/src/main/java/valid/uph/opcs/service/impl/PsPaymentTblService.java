package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsPaymentTbl;
import valid.uph.opcs.mapper.PsPaymentTblMapper;
import valid.uph.opcs.model.dto.PsPaymentTblDto;
import valid.uph.opcs.model.dto.PsPaymentTblPaymentDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.PaymentRequest;
import valid.uph.opcs.repository.PsPaymentTblRepository;

/**
 * Service implementation for PsPaymentTbl.
 */
@Slf4j
@Service
public class PsPaymentTblService
    extends BaseService<PsPaymentTbl, PsPaymentTblDto, BaseRequest, PsPaymentTblMapper, Long> {

    private final PsPaymentTblRepository psPaymentTblrepository;

    public PsPaymentTblService(PsPaymentTblRepository repository, PsPaymentTblMapper mapper) {
        super(repository, mapper, PsPaymentTbl.class);
        this.psPaymentTblrepository = repository;
    }

    @Override
    protected PsPaymentTbl mapToEntity(BaseRequest request) {
        if (request instanceof PaymentRequest paymentRequest) {
            log.info("Mapping to entity from request: {}", paymentRequest);
            return mapper.toEntity(paymentRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsPaymentTbl entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof PaymentRequest paymentRequest) {
            log.info("Data to be updated: {}", paymentRequest);
            mapper.toUpdate(entity, paymentRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsPaymentTblDto mapEntityToDto(PsPaymentTbl entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof PaymentRequest paymentRequest) {
            Long id = paymentRequest.getPaymentIdNbr();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsPaymentTblPaymentDto> findByRef1andPaymentAmount(String trxSeqNum) {
        log.info("Finding payment by Ref1 and Amount with trxSeqNum: {}", trxSeqNum);
        List<PsPaymentTblPaymentDto> result = psPaymentTblrepository.findByRef1andPaymentAmount(trxSeqNum);
        log.info("Payments retrieved: {}", result);
        return result;
    }

    public List<PsPaymentTblDto> findByRef1(String trxId) {
        log.info("Finding payment by Ref1: {}", trxId);
        List<PsPaymentTbl> psPaymentTblList = psPaymentTblrepository.findByRef1(trxId);

        List<PsPaymentTblDto> psPaymentTblDtoList = new ArrayList<>();
        for (PsPaymentTbl entity : psPaymentTblList) {
            psPaymentTblDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved payment data: {}", psPaymentTblDtoList);
        return psPaymentTblDtoList;
    }
}
