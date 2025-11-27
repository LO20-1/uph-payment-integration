package valid.uph.webapp.controller;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import valid.uph.webapp.model.BatchReconcileResult;
import valid.uph.webapp.model.ReconsileResult;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.ReconsileResultDto;
import valid.uph.webapp.model.dto.projection.BatchReconcileResultProjection;
import valid.uph.webapp.model.dto.projection.ReconcileFileDetail;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.ReconsileRequestDto;
import valid.uph.webapp.model.request.ReconsileResultsRequest;
import valid.uph.webapp.service.ReconciledService;

@Slf4j
@RestController
@RequestMapping("/api/reconsile")
@RequiredArgsConstructor
public class ReconsileController {

    private final ReconciledService service;

    @PostMapping("/upload/bca")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<List<ReconsileResultDto>> uploadBcaRecap(
        @RequestParam(value = "sybFile", required = false) MultipartFile[] syb,
        @RequestParam(value = "bankFile", required = false) MultipartFile[] bank,
        @RequestParam("startDate") String startDateStr,
        @RequestParam("endDate") String endDateStr
    ) {
        List<ReconsileResultDto> result = null;
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            result = service.uploadBankBcaRecap(syb, bank, "BCA", startDate, endDate);
        } catch (Exception e) {
            log.info("Error while uploading bca reconcile file with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
         
        return ResponseEntity.ok(result);
    }

    @PostMapping("/upload/bcava")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<List<ReconsileResultDto>> uploadBcavaRecap(
        @RequestParam(value = "sybFile", required = false) MultipartFile[] syb,
        @RequestParam(value = "bankFile", required = false) MultipartFile[] bank,
        @RequestParam("startDate") String startDateStr,
        @RequestParam("endDate") String endDateStr
    ) {
        List<ReconsileResultDto> result = null;
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            result = service.uploadBankBcavaRecap(syb, bank, "BCAVA", startDate, endDate);
        } catch (Exception e) {
            log.info("Error while uploading bcava reconcile file with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
         
        return ResponseEntity.ok(result);
    }

    @PostMapping("/upload/mandiri")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<List<ReconsileResultDto>> uploadMandiriRecap(
        @RequestParam(value = "sybFile", required = false) MultipartFile[] syb,
        @RequestParam(value = "bankFile", required = false) MultipartFile[] bank,
        @RequestParam("startDate") String startDateStr,
        @RequestParam("endDate") String endDateStr
    ) {
        List<ReconsileResultDto> result = null;
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            result = service.uploadBankMadiriRecap(syb, bank, "MANDIRI", startDate, endDate);
        } catch (Exception e) {
            log.info("Error while uploading mandiri reconcile file with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
         
        return ResponseEntity.ok(result);
    }

    @PostMapping("/upload/nobu")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<List<ReconsileResultDto>> uploadMandiriRecap(
        @RequestParam(value = "bankFile", required = false) MultipartFile[] bank,
        @RequestParam("startDate") String startDateStr,
        @RequestParam("endDate") String endDateStr
    ) {
        List<ReconsileResultDto> result = null;
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            result = service.uploadBankNobuRecap(bank, "NOBU", startDate, endDate);
        } catch (Exception e) {
            log.info("Error while uploading mandiri reconcile file with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
         
        return ResponseEntity.ok(result);
    }

    @PostMapping("/reconsile-bca")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BatchReconcileResult> reconsileBcaRecap(
        @RequestBody ReconsileRequestDto request
    ) {
        try {
            LocalDate.parse(request.getStartDate());
            LocalDate.parse(request.getEndDate());
        } catch (Exception e) {
            log.info("Error while reconciling bca with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        BatchReconcileResult result = service.reconsileSybRecap(request,"BCA");
        return ResponseEntity.ok(result);
    }

    @PostMapping("/reconsile-mandiri")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BatchReconcileResult> reconsileMandiribRecap(
        @RequestBody ReconsileRequestDto request
    ) {
        try {
            LocalDate.parse(request.getStartDate());
            LocalDate.parse(request.getEndDate());
        } catch (Exception e) {
            
            log.info("Error while reconciling mandiri with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        BatchReconcileResult result = service.reconsileSybRecap(request, "MANDIRI");
        return ResponseEntity.ok(result);
    }

    @PostMapping("/reconsile-bcava")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BatchReconcileResult> reconsileBcavaRecap(
        @RequestBody ReconsileRequestDto request
    ) {
        try {
            LocalDate.parse(request.getStartDate());
            LocalDate.parse(request.getEndDate());
        } catch (Exception e) {
            
            log.info("Error while reconciling bcava with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        BatchReconcileResult result = service.reconsileSybRecap(request,"BCAVA");
        return ResponseEntity.ok(result);
    }

    @PostMapping("/reconsile-nobu")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BatchReconcileResult> reconsileBankRecap(
        @RequestBody ReconsileRequestDto request
    ) {
        try {
            LocalDate.parse(request.getStartDate());
            LocalDate.parse(request.getEndDate());
        } catch (Exception e) {
            
            log.info("Error while reconciling nobu with messgae: {} {}", e.getMessage(), e.getStackTrace());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        BatchReconcileResult result = service.reconsileBankRecap(request, "NOBU");
        return ResponseEntity.ok(result);
    }

    @GetMapping("/reconsiled")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BasePageResponse<ReconsileResult>> getUploadedReconciliation(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String bankProvider,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate trxDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate validationDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @PageableDefault(
            size = 10, 
            sort = {"transactionDate", "transactionRef"}, 
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        ReconsileResultsRequest request = new ReconsileResultsRequest(status, bankProvider, trxDate, validationDate, startDate, endDate);
        return ResponseEntity.ok(BasePageResponse.build(service.getFilteredReconsiliationResults(request, pageable)));
    }

    @GetMapping("/reconsiled/export")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<InputStreamResource> getExportReconciliation(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String bankProvider,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate trxDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate validationDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @PageableDefault(
            size = 10, 
            sort = {"transactionDate", "transactionRef"}, 
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        ReconsileResultsRequest request = new ReconsileResultsRequest(status, bankProvider, trxDate, validationDate, startDate, endDate);

        try {
            InputStreamResource file = service.exportReconsileResults(service.getFilteredReconsiliationResults(request, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=reconcile_result.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/reconciled-filter")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BasePageResponse<ReconsileResult>> advanceFilterReconcileResult(
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        ReconsileResultsRequest request = new ReconsileResultsRequest();
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilterReconcileResult(request, filter, pageable)));
    }

    @PostMapping("/reconciled-filter/export")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<InputStreamResource> exportAdvanceFilterReconcileResult(
        @RequestBody AdvancedFilterRequest filter,
        Pageable pageable
    ) {
        ReconsileResultsRequest request = new ReconsileResultsRequest();

        try {
            InputStreamResource file = service.exportReconsileResults(service.findAdvanceFilterReconcileResult(request, filter, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=reconcile_result.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
     
    @GetMapping("/batch-reconcile-result")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BasePageResponse<BatchReconcileResultProjection>> getReconciliationData(
        @PageableDefault(size = 10, sort = "startDate", direction = Sort.Direction.DESC) Pageable pageable,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @RequestParam(required = false) String batchStatus,
        @RequestParam(required = false) String bankProvider
    ) {
        Page<BatchReconcileResultProjection> result = service.findBatchReconcileResult(startDate, endDate, batchStatus, bankProvider, pageable);
        return ResponseEntity.ok(BasePageResponse.build(result));
    }

    @GetMapping("/batch-reconcile-result/export")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<InputStreamResource> getExportBatchReconciliation(
        @PageableDefault(size = 10, sort = "startDate", direction = Sort.Direction.DESC) Pageable pageable,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @RequestParam(required = false) String batchStatus,
        @RequestParam(required = false) String bankProvider
    ) {
        try {
            InputStreamResource file = service.exportBatchReconcileResults(service.findBatchReconcileResult(startDate, endDate, batchStatus, bankProvider, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=batch_reconcile_result.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/batch-reconcile-result-filter")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BasePageResponse<BatchReconcileResultProjection>> advanceFilterBatchReconcileResult(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceBatchReconcileResult(request, pageable)));
    }

    @PostMapping("/batch-reconcile-result-filter/export")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<InputStreamResource> getExportFilterBatchReconciliation(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        try {
            InputStreamResource file = service.exportBatchReconcileResults(service.findAdvanceBatchReconcileResult(request, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=batch_reconcile_result.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
    
    @GetMapping("/file-detail")
    @PreAuthorize("@authHelper.canAccess('Reconcilitation')")
    public ResponseEntity<BasePageResponse<ReconcileFileDetail>> findReconocileFileDetail(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @RequestParam(required = false) String bankProvider,
        @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(BasePageResponse.build(service.findReconocileFileDetail(startDate, endDate, bankProvider, pageable)));
    }

    @GetMapping("/file-detail/export")
    public ResponseEntity<InputStreamResource> exportReconocileFileDetail(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @RequestParam(required = false) String bankProvider,
        @PageableDefault(size = 10) Pageable pageable
    ) {
        try {
            InputStreamResource file = service.exportReconcileFileDetail(service.findReconocileFileDetail(startDate, endDate, bankProvider, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=reconcile_file_detail.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/file-detail-filter")
    public ResponseEntity<BasePageResponse<ReconcileFileDetail>> advanceFilterFileDetailReconcileResult(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilterFileReconcileDetailResult(request, pageable)));
    }

    @PostMapping("/file-detail-filter/export")
    public ResponseEntity<InputStreamResource> exportReconocileFileDetail(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        try {
            InputStreamResource file = service.exportReconcileFileDetail(service.findAdvanceFilterFileReconcileDetailResult(request, pageable).getContent());
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=reconcile_file_detail.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}
