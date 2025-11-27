package valid.uph.webapp.service.toolimpl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import lombok.RequiredArgsConstructor;
import valid.uph.webapp.config.properties.PaymentServiceProperties;
import valid.uph.webapp.model.BaseValueResponse;
import valid.uph.webapp.model.dto.projection.InquiryTransactionProjection;
import valid.uph.webapp.model.dto.projection.PaymentDelayTransactionProjection;
import valid.uph.webapp.model.dto.projection.PaymentTransactionProjection;
import valid.uph.webapp.model.dto.projection.ReversalTransactionProjection;
import valid.uph.webapp.model.request.InquiryFilterRequest;
import valid.uph.webapp.model.request.PaymentFilterRequest;
import valid.uph.webapp.model.request.tools.InquiryRequest;
import valid.uph.webapp.model.request.tools.PaymentRequest;
import valid.uph.webapp.model.request.tools.ReversalRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ToolService;

@Service
@RequiredArgsConstructor
public class ToolServiceimpl implements ToolService{

    private final RestTemplate restTemplate;
    private final PaymentServiceProperties paymentServiceProperties;
    private final ReportingRepository reportingRepository;

    @Override
    public BaseValueResponse handleInquiry(InquiryRequest request) {
        String url = paymentServiceProperties.getBaseUrl() + "/epayment/inquiry";
        HttpHeaders headers = new HttpHeaders();

        headers.set("REST-Framework-Version", paymentServiceProperties.getRestFrameworkVersion());
        headers.set("x-api-key", paymentServiceProperties.getXApiKey());
        
        HttpEntity<InquiryRequest> payload = new HttpEntity<>(request, headers);

        ResponseEntity<BaseValueResponse> responseEntityList =
        restTemplate.exchange(url, HttpMethod.POST, payload,
            BaseValueResponse.class);
        
        BaseValueResponse response = responseEntityList.getBody();
        if (!response.getSuccess()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, response.getMessage());
        }
        
        return response;
    }

    @Override
    public BaseValueResponse processPayment(PaymentRequest request) {
        String url = paymentServiceProperties.getBaseUrl() + "/epayment/payment-manual";
        HttpHeaders headers = new HttpHeaders();

        headers.set("REST-Framework-Version", paymentServiceProperties.getRestFrameworkVersion());
        headers.set("x-api-key", paymentServiceProperties.getXApiKey());
        
        HttpEntity<PaymentRequest> payload = new HttpEntity<>(request, headers);

        ResponseEntity<BaseValueResponse> responseEntityList =
        restTemplate.exchange(url, HttpMethod.POST, payload,
            BaseValueResponse.class);

        BaseValueResponse response = responseEntityList.getBody();
        if (!response.getSuccess()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, response.getMessage());
        }
            
        return responseEntityList.getBody();
    }

    @Override
    public BaseValueResponse reversePayment(ReversalRequest request) {
        String url = paymentServiceProperties.getBaseUrl() + "/epayment/reverse-payment-manual";
        HttpHeaders headers = new HttpHeaders();

        headers.set("REST-Framework-Version", paymentServiceProperties.getRestFrameworkVersion());
        headers.set("x-api-key", paymentServiceProperties.getXApiKey());
        
        HttpEntity<ReversalRequest> payload = new HttpEntity<>(request, headers);

        ResponseEntity<BaseValueResponse> responseEntityList =
        restTemplate.exchange(url, HttpMethod.POST, payload,
            BaseValueResponse.class);
        
        BaseValueResponse response = responseEntityList.getBody();
        if (!response.getSuccess()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, response.getMessage());
        }
        
        return responseEntityList.getBody();
    }

    public Page<PaymentDelayTransactionProjection> getPagedDelayPayments(Pageable pageable) {
        return reportingRepository.findPagedPaymentDelayTransactions(pageable);
    }

     public Page<PaymentDelayTransactionProjection> getPagedDelayPayments(PaymentFilterRequest request, Pageable pageable) {
        return reportingRepository.findPagedPaymentDelayTransactions(request, pageable);
    }
    
    public Page<InquiryTransactionProjection> getPagedInquiries(Pageable pageable) {
        return reportingRepository.findPagedInquiryTransactions(pageable);
    }

    public Page<InquiryTransactionProjection> getPagedInquiries(InquiryFilterRequest request, Pageable pageable) {
        return reportingRepository.findPagedInquiryTransactions(request, pageable);
    }

    public Page<ReversalTransactionProjection> getPagedReversals(Pageable pageable) {
        return reportingRepository.findPagedReversals(pageable);
    }

    public Page<ReversalTransactionProjection> getPagedReversals(PaymentFilterRequest request, Pageable pageable) {
        return reportingRepository.findPagedReversals(request, pageable);
    }

    public Page<PaymentTransactionProjection> getPagedPayments(Pageable pageable) {
        return reportingRepository.findPagedPayments(pageable);
    }

    public Page<PaymentTransactionProjection> getPagedPayments(PaymentFilterRequest request, Pageable pageable) {
        return reportingRepository.findPagedPayments(request, pageable);
    }
}
