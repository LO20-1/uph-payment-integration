package valid.uph.webapp.controller;

import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.webapp.model.dto.projection.ElapsedTransactionProjection;
import valid.uph.webapp.model.dto.projection.EpaymentTransactionGlProjection;
import valid.uph.webapp.model.dto.projection.EpaymentTransactionProjection;
import valid.uph.webapp.model.dto.projection.SearchByStudentProjection;
import valid.uph.webapp.model.dto.projection.StatusTransactionProjection;
import valid.uph.webapp.model.dto.projection.TransactionDelayProjection;
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsProjection;
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsSummaryProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.ElapsedTransactionFilterRequest;
import valid.uph.webapp.model.request.EpaymentTransactionFilterRequest;
import valid.uph.webapp.model.request.SearchByStudentFilterRequest;
import valid.uph.webapp.model.request.StatusTransactionFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsSummaryFilterRequest;
import valid.uph.webapp.service.reportimpl.ElapsedTransactionService;
import valid.uph.webapp.service.reportimpl.EpaymentTransactionDelayService;
import valid.uph.webapp.service.reportimpl.EpaymentTransactionGlService;
import valid.uph.webapp.service.reportimpl.EpaymentTransactionService;
import valid.uph.webapp.service.reportimpl.StatusTransactionService;
import valid.uph.webapp.service.reportimpl.StudentTransactionService;
import valid.uph.webapp.service.reportimpl.TransactionPaymentOpcsService;
import valid.uph.webapp.service.reportimpl.TransactionPaymentOpcsSummaryService;


@Slf4j
@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
public class ReportController {

    private final EpaymentTransactionService transactionService;
    private final EpaymentTransactionGlService transactionGlService;
    private final EpaymentTransactionDelayService epaymentTransactionDelayService;
    private final ElapsedTransactionService elapsedTransactionService;
    private final StatusTransactionService statusTransactionService;
    private final StudentTransactionService studentTransactionService;
    private final TransactionPaymentOpcsService transactionPaymentOpcsService;
    private final TransactionPaymentOpcsSummaryService transactionPaymentOpcsSummaryService;

    @GetMapping("/epayment")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment')")
    public Page<EpaymentTransactionProjection> getEpaymentTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return transactionService.getReport(request, pageable);
    }

    @PostMapping("/epayment-filter")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment')")
    public Page<EpaymentTransactionProjection> getEpaymentTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return transactionService.getReportAdvacedFilter(request, filter, pageable);
    }
    
    @GetMapping("/epayment-gl")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment-GL')")
    public Page<EpaymentTransactionGlProjection> getEpaymentTransactionGl(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return transactionGlService.getReport(request, pageable);
    }

    @PostMapping("/epayment-gl-filter")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment-GL')")
    public Page<EpaymentTransactionGlProjection> getEpaymentTransactionGl(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return transactionGlService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/status")
    @PreAuthorize("@authHelper.canAccess('Data by Status')")
    public Page<StatusTransactionProjection> getStatusTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String status,
        Pageable pageable
    ) {
        StatusTransactionFilterRequest request = new StatusTransactionFilterRequest(startDate, endDate, status);
        return statusTransactionService.getReport(request, pageable);
    }

    @PostMapping("/status-filter")
    @PreAuthorize("@authHelper.canAccess('Data by Status')")
    public Page<StatusTransactionProjection> getStatusTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String status,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        StatusTransactionFilterRequest request = new StatusTransactionFilterRequest(startDate, endDate, status);
        return statusTransactionService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/student")
    @PreAuthorize("@authHelper.canAccess('Data by Student')")
    public Page<SearchByStudentProjection> getStudentTransaction(
        @RequestParam(required = false) String studentId,
        Pageable pageable
    ) {
        SearchByStudentFilterRequest request = new SearchByStudentFilterRequest(studentId);
        return studentTransactionService.getReport(request, pageable);
    }

    @PostMapping("/student-filter")
    @PreAuthorize("@authHelper.canAccess('Data by Student')")
    public Page<SearchByStudentProjection> getStudentTransaction(
        @RequestParam(required = false) String studentId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        SearchByStudentFilterRequest request = new SearchByStudentFilterRequest(studentId);
        return studentTransactionService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/elapsed")
    @PreAuthorize("@authHelper.canAccess('Waktu Proses Transaksi')")
    public Page<ElapsedTransactionProjection> getElapsedTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        ElapsedTransactionFilterRequest request = new ElapsedTransactionFilterRequest(startDate, endDate);
        return elapsedTransactionService.getReport(request, pageable);
    }

    @PostMapping("/elapsed-filter")
    @PreAuthorize("@authHelper.canAccess('Waktu Proses Transaksi')")
    public Page<ElapsedTransactionProjection> getElapsedFileredTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        ElapsedTransactionFilterRequest request = new ElapsedTransactionFilterRequest(startDate, endDate);
        return elapsedTransactionService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/delay")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment Delay')")
    public Page<TransactionDelayProjection> getEpaymentTransactionDelay(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return epaymentTransactionDelayService.getReport(request, pageable);
    }

    @PostMapping("/delay-filter")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment Delay')")
    public Page<TransactionDelayProjection> getEpaymentTransactionDelay(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        return epaymentTransactionDelayService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/opcs")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS')")
    public Page<TransactionPaymentOpcsProjection> getTransactionPaymentOpcs(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        TransactionPaymentOpcsFilterRequest request = new TransactionPaymentOpcsFilterRequest(startDate, endDate);
        return transactionPaymentOpcsService.getReport(request, pageable);
    }

    @PostMapping("/opcs-filter")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS')")
    public Page<TransactionPaymentOpcsProjection> getTransactionPaymentOpcs(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        TransactionPaymentOpcsFilterRequest request = new TransactionPaymentOpcsFilterRequest(startDate, endDate);
        return transactionPaymentOpcsService.getReportAdvacedFilter(request, filter, pageable);
    }

    @GetMapping("/opcs-summary")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS Summary')")
    public Page<TransactionPaymentOpcsSummaryProjection> getTransactionPaymentOpcsSummary(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String bu,
        Pageable pageable
    ) {
        TransactionPaymentOpcsSummaryFilterRequest request = new TransactionPaymentOpcsSummaryFilterRequest(startDate, endDate, bu);
        return transactionPaymentOpcsSummaryService.getReport(request, pageable);
    }

    @PostMapping("/opcs-summary-filter")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS Summary')")
    public Page<TransactionPaymentOpcsSummaryProjection> getTransactionPaymentOpcsSummary(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String bu,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        TransactionPaymentOpcsSummaryFilterRequest request = new TransactionPaymentOpcsSummaryFilterRequest(startDate, endDate, bu);
        return transactionPaymentOpcsSummaryService.getReportAdvacedFilter(request, filter, pageable);
    }
    
    @GetMapping("/epayment/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = transactionService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=epayment_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/epayment/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {

        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = transactionService.export(transactionService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=epayment_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/epayment-gl/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment-GL')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransactionGL(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = transactionGlService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=epayment_transactionGl_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/epayment-gl/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi ePayment-GL')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransactionGL(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = transactionGlService.export(transactionGlService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=epayment_transactionGl_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/status/export")
    @PreAuthorize("@authHelper.canAccess('Data by Status')")
    public ResponseEntity<InputStreamResource> exportStatusTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String status,
        Pageable pageable
    ) {
        StatusTransactionFilterRequest request = new StatusTransactionFilterRequest(startDate, endDate, status);
        try {
            InputStreamResource file = statusTransactionService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=status_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/status/export")
    @PreAuthorize("@authHelper.canAccess('Data by Status')")
    public ResponseEntity<InputStreamResource> exportStatusTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String status,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        StatusTransactionFilterRequest request = new StatusTransactionFilterRequest(startDate, endDate, status);
        try {
            InputStreamResource file = statusTransactionService.export(statusTransactionService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=status_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/student/export")
    @PreAuthorize("@authHelper.canAccess('Data by Student')")
    public ResponseEntity<InputStreamResource> exportStudentTransaction(
        @RequestParam(required = false) String studentId,
        Pageable pageable
    ) {
        SearchByStudentFilterRequest request = new SearchByStudentFilterRequest(studentId);
        try {
            InputStreamResource file = studentTransactionService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=student_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/student/export")
    @PreAuthorize("@authHelper.canAccess('Data by Student')")
    public ResponseEntity<InputStreamResource> exportStudentTransaction(
        @RequestParam(required = false) String studentId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        SearchByStudentFilterRequest request = new SearchByStudentFilterRequest(studentId);
        try {
            InputStreamResource file = studentTransactionService.export(studentTransactionService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=student_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/elapsed/export")
    @PreAuthorize("@authHelper.canAccess('Waktu Proses Transaksi')")
    public ResponseEntity<InputStreamResource> exportElapsedTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        ElapsedTransactionFilterRequest request = new ElapsedTransactionFilterRequest(startDate, endDate);
        try {
            InputStreamResource file = elapsedTransactionService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=elapsed_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/elapsed/export")
    @PreAuthorize("@authHelper.canAccess('Waktu Proses Transaksi')")
    public ResponseEntity<InputStreamResource> exportElapsedTransaction(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        ElapsedTransactionFilterRequest request = new ElapsedTransactionFilterRequest(startDate, endDate);
        try {
            InputStreamResource file = elapsedTransactionService.export(elapsedTransactionService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=elapsed_transaction_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/delay/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment Delay')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransactionDelay(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = epaymentTransactionDelayService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_delay_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/delay/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment Delay')")
    public ResponseEntity<InputStreamResource> exportEpaymentTransactionDelay(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String caId,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        EpaymentTransactionFilterRequest request = new EpaymentTransactionFilterRequest(startDate, endDate, caId);
        try {
            InputStreamResource file = epaymentTransactionDelayService.export(epaymentTransactionDelayService.getReport(request, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_delay_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/opcs/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS')")
    public ResponseEntity<InputStreamResource> exportTransactionPaymentOpcs(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        TransactionPaymentOpcsFilterRequest request = new TransactionPaymentOpcsFilterRequest(startDate, endDate);
        try {
            InputStreamResource file = transactionPaymentOpcsService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_opcs_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/opcs/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS')")
    public ResponseEntity<InputStreamResource> exportTransactionPaymentOpcs(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        TransactionPaymentOpcsFilterRequest request = new TransactionPaymentOpcsFilterRequest(startDate, endDate);
        try {
            InputStreamResource file = transactionPaymentOpcsService.export(transactionPaymentOpcsService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_opcs_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @GetMapping("/opcs-summary/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS Summary')")
    public ResponseEntity<InputStreamResource> exportTransactionPaymentOpcsSummary(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String bu,
        Pageable pageable
    ) {
        TransactionPaymentOpcsSummaryFilterRequest request = new TransactionPaymentOpcsSummaryFilterRequest(startDate, endDate, bu);
        try {
            InputStreamResource file = transactionPaymentOpcsSummaryService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_opcs_summary_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/opcs-summary/export")
    @PreAuthorize("@authHelper.canAccess('Transaksi Payment in OPCS Summary')")
    public ResponseEntity<InputStreamResource> exportTransactionPaymentOpcsSummary(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestParam(required = false) String bu,
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        TransactionPaymentOpcsSummaryFilterRequest request = new TransactionPaymentOpcsSummaryFilterRequest(startDate, endDate, bu);
        try {
            InputStreamResource file = transactionPaymentOpcsSummaryService.export(transactionPaymentOpcsSummaryService.getReportAdvacedFilter(request, filter, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=transaction_opcs_summary_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}

