package valid.uph.webapp.controller;

import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.webapp.model.OpcsQuota;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.OpcsQuotaDto;
import valid.uph.webapp.model.key.OpcsQuotaId;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.OpcsQuotaFilterRequest;
import valid.uph.webapp.service.setupimpl.OpcsQuotaService;
import valid.uph.webapp.specification.SpecificationBuilder;

@RestController
@RequestMapping("/api/opcs-quota")
@RequiredArgsConstructor
public class OpcsQuotaController {

    private final OpcsQuotaService service;
    private final SpecificationBuilder<OpcsQuota> specBuilder;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<BasePageResponse<OpcsQuotaDto>> getFiltered(
        @RequestParam(required = false) String areaCode,
        @RequestParam(required = false) String strm,
        Pageable pageable
    ) {
        OpcsQuotaFilterRequest filterRequest = new OpcsQuotaFilterRequest(areaCode, strm);
        return ResponseEntity.ok(BasePageResponse.build(service.findFiltered(filterRequest, pageable)));
    }

    @PostMapping("/filter")
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<BasePageResponse<OpcsQuotaDto>> advanceFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        Specification<OpcsQuota> spec = specBuilder.build(request.getFilters());
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilter(spec, pageable)));
    }

    @GetMapping("/{areaCode}/{acadProg}/{strm}")
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<OpcsQuotaDto> getById(
        @PathVariable String areaCode,
        @PathVariable String acadProg,
        @PathVariable String strm) {
        OpcsQuotaId id = new OpcsQuotaId(areaCode, acadProg, strm);
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<OpcsQuotaDto> create(@RequestBody OpcsQuotaDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping("/{areaCode}/{acadProg}/{strm}")
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<OpcsQuotaDto> update(
        @PathVariable String areaCode,
        @PathVariable String acadProg,
        @PathVariable String strm,
        @RequestBody OpcsQuotaDto dto
    ) {
        dto.setAreaCode(areaCode);
        dto.setAcadProg(acadProg);
        dto.setStrm(strm);
        return ResponseEntity.ok(service.save(dto));
    }

    @DeleteMapping("/{areaCode}/{acadProg}/{strm}")
    @PreAuthorize("@authHelper.canAccess('Setup Kuota PMB')")
    public ResponseEntity<Map<String, Object>> delete(
        @PathVariable String areaCode,
        @PathVariable String acadProg,
        @PathVariable String strm
    ) {
        Map<String, Object> response = new HashMap<>();
        try {
            service.delete(new OpcsQuotaId(areaCode, acadProg, strm));
            response.put("success", true);
            response.put("message", "Successfully deleted");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to delete: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/export")
    public ResponseEntity<InputStreamResource> export(
        @RequestParam(required = false) String areaCode,
        @RequestParam(required = false) String strm,
        Pageable pageable
    ) {
        try {
            OpcsQuotaFilterRequest request = new OpcsQuotaFilterRequest(areaCode, strm);
            InputStreamResource file = service.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=opcs_quota_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/export")
    public ResponseEntity<InputStreamResource> exportFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        try {
            Specification<OpcsQuota> spec = specBuilder.build(request.getFilters());
            InputStreamResource file = service.export(service.findAdvanceFilter(spec, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=opcs_quota_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}

