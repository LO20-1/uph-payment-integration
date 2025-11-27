package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.PaymentFormData;
import valid.uph.opcs.mapper.PaymentFormDataMapper;
import valid.uph.opcs.model.dto.PaymentFormDataDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.PaymentFormDataRepository;

/**
 * Service implementation for PsWmAdmissions.
 */
@Slf4j
@Service
public class PaymentFormDataService extends
    BaseService<PaymentFormData, PaymentFormDataDto, BaseRequest, PaymentFormDataMapper, String> {

     private final PaymentFormDataRepository paymentFormDataRepository;

    public PaymentFormDataService(
        PaymentFormDataRepository repository,
        PaymentFormDataMapper mapper
    ) {
        super(repository, mapper, PaymentFormData.class);
        this.paymentFormDataRepository = repository;
    }

    @Override
    protected PaymentFormData mapToEntity(BaseRequest request) {
        return null;
    }

    @Override
    protected void updateEntityFromRequest(PaymentFormData entity, BaseRequest request) {
        log.info("updateEntityFromRequest has not been implemented yet");
    }

    @Override
    protected PaymentFormDataDto mapEntityToDto(PaymentFormData entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        return "";
    }

    public List<PaymentFormDataDto> getPaymentForm(String noreg) {
        log.info("Retriving paymentForm from table {}, with noreg: {}", entityClass.getSimpleName(), noreg);
        List<PaymentFormData> paymentFormDataList =
            paymentFormDataRepository.findPaymentFormDataByNoReg(noreg);
        List<PaymentFormDataDto> paymentFormDataDtos = new ArrayList<>();

        for (PaymentFormData entity : paymentFormDataList) {
            paymentFormDataDtos.add(mapper.toDto(entity));
        }

        log.info("data retrived: {}", paymentFormDataDtos);
        return paymentFormDataDtos;
    }

    public List<PaymentFormDataDto> getPaymentForm2(String noreg) {
        log.info("Retriving getPaymentForm2 from table {}, with noreg: {}", entityClass.getSimpleName(), noreg);
        List<PaymentFormData> paymentFormDataList =
            paymentFormDataRepository.findBasicPaymentFormDataByNoReg(noreg);
        List<PaymentFormDataDto> paymentFormDataDtos = new ArrayList<>();

        for (PaymentFormData entity : paymentFormDataList) {
            paymentFormDataDtos.add(mapper.toDto(entity));
        }

        log.info("data retrived: {}", paymentFormDataDtos);
        return paymentFormDataDtos;
    }
}
