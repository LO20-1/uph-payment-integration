package valid.uph.webapp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
import valid.uph.webapp.service.toolimpl.ToolServiceimpl;

@RestController
@RequestMapping("/api/tools")
@RequiredArgsConstructor
public class ToolController {

    private final ToolServiceimpl service;

    @PostMapping("/inquiry")
    @PreAuthorize("@authHelper.canAccess('Test Inquiry')")
    public ResponseEntity<BaseValueResponse> handleInquiry(@RequestBody InquiryRequest request) {
        BaseValueResponse response = service.handleInquiry(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/payment")
    @PreAuthorize("@authHelper.canAccess('Payment')")
    public ResponseEntity<BaseValueResponse> processPayment(
            @RequestBody PaymentRequest request
    ) {
        BaseValueResponse response = service.processPayment(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reversal")
    @PreAuthorize("@authHelper.canAccess('Reversal')")
    public ResponseEntity<BaseValueResponse> reversePayment(@RequestBody ReversalRequest request) {
        BaseValueResponse response = service.reversePayment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/monitor-inquiry")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<InquiryTransactionProjection>> getInquiries(Pageable pageable) {
        return ResponseEntity.ok(service.getPagedInquiries(pageable));
    }

    @PostMapping("/monitor-inquiry")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<InquiryTransactionProjection>> getInquiries(@RequestBody InquiryFilterRequest request,Pageable pageable) {
        return ResponseEntity.ok(service.getPagedInquiries(request, pageable));
    }

    @GetMapping("/monitor-payment")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<PaymentTransactionProjection>> getPayments(Pageable pageable) {
        return ResponseEntity.ok(service.getPagedPayments(pageable));
    }

    @PostMapping("/monitor-payment")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<PaymentTransactionProjection>> getPayments(@RequestBody PaymentFilterRequest request, Pageable pageable) {
        return ResponseEntity.ok(service.getPagedPayments(request, pageable));
    }

    @GetMapping("/monitor-reversal")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<ReversalTransactionProjection>> getReversals(Pageable pageable) {
        return ResponseEntity.ok(service.getPagedReversals(pageable));
    }

    @PostMapping("/monitor-reversal")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<ReversalTransactionProjection>> getReversals(@RequestBody PaymentFilterRequest request, Pageable pageable) {
        return ResponseEntity.ok(service.getPagedReversals(request, pageable));
    }

    @GetMapping("/monitor-payment-delay")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<PaymentDelayTransactionProjection>> getTransactions(Pageable pageable) {
        return ResponseEntity.ok(service.getPagedDelayPayments(pageable));
    }

    @PostMapping("/monitor-payment-delay")
    @PreAuthorize("@authHelper.canAccess('Monitoring')")
    public ResponseEntity<Page<PaymentDelayTransactionProjection>> getTransactions(@RequestBody PaymentFilterRequest request, Pageable pageable) {
        return ResponseEntity.ok(service.getPagedDelayPayments(request, pageable));
    }
}
