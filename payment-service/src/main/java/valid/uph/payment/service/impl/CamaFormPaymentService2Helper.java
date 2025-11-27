package valid.uph.payment.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import valid.uph.payment.entity.FormUnUsed;
import valid.uph.payment.entity.SystemParameterEPayment;
import valid.uph.payment.repository.FormUnUsedRepository;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;

@Service
@RequiredArgsConstructor
public class CamaFormPaymentService2Helper {
    
    private final SystemParameterEpaymentRepository systemParameterEPaymentRepository;
    private final FormUnUsedRepository formUnUsedRepository;

    @Transactional
    public void updateNoForm(Long noFormulir) {
        if (noFormulir == null) {
            throw new IllegalArgumentException("noFormulir cannot be null");
        }

        List<SystemParameterEPayment> systemParameterEPaymentList =
            systemParameterEPaymentRepository.findByIdentity("RUNNING_NUMBER_FORM");

        if (systemParameterEPaymentList.isEmpty()) {
            throw new IllegalStateException(
                "No system parameters found for identity 'RUNNING_NUMBER_FORM'");
        }

        for (SystemParameterEPayment entity : systemParameterEPaymentList) {
            entity.setParameterValue(String.valueOf(noFormulir));
        }

        systemParameterEPaymentRepository.saveAll(systemParameterEPaymentList);
    }

    @Transactional
    public void deleteAllFormUnused() {
        formUnUsedRepository.deleteAll();
    }

    @Transactional
    public void deleteFormUnused(Long noFormulir) {
        Optional<FormUnUsed> entity = formUnUsedRepository.findById(noFormulir);

        if (entity.isPresent() && entity.get() != null) {
            FormUnUsed target = entity.get();
            formUnUsedRepository.delete(target);
        }
    }
}
