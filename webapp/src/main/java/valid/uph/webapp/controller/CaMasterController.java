package valid.uph.webapp.controller;

import java.time.LocalDate;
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
import valid.uph.webapp.model.CaMaster;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.CaMasterDto;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.CaMasterFilterRequest;
import valid.uph.webapp.service.setupimpl.CaMasterService;
import valid.uph.webapp.specification.SpecificationBuilder;

@RestController
@RequestMapping("/api/ca-master")
@RequiredArgsConstructor
public class CaMasterController {

    private final CaMasterService caMasterService;
    private final SpecificationBuilder<CaMaster> specBuilder;
    
    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<BasePageResponse<CaMasterDto>> getFiltered(
        @RequestParam(required = false) String provider,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        CaMasterFilterRequest filter = new CaMasterFilterRequest(provider, startDate, endDate);
        return ResponseEntity.ok(BasePageResponse.build(caMasterService.findFiltered(filter, pageable)));
    }

    @PostMapping("/filter")
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<BasePageResponse<CaMasterDto>> advanceFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        Specification<CaMaster> spec = specBuilder.build(request.getFilters());
        return ResponseEntity.ok(BasePageResponse.build(caMasterService.findAdvanceFilter(spec, pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<CaMasterDto> getById(@PathVariable("id") String caId) {
        return ResponseEntity.ok(caMasterService.findById(caId));
    }

    @PostMapping
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<CaMasterDto> create(@RequestBody CaMasterDto dto) {
        return ResponseEntity.ok(caMasterService.save(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<CaMasterDto> update(@PathVariable("id") String caId, @RequestBody CaMasterDto dto) {
        dto.setCaId(caId);
        return ResponseEntity.ok(caMasterService.save(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Bank')")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable("id") String caId) {
        Map<String, Object> response = new HashMap<>();
        try {
            caMasterService.delete(caId);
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
        @RequestParam(required = false) String provider,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        try {
            CaMasterFilterRequest request = new CaMasterFilterRequest(provider, startDate, endDate);
            InputStreamResource file = caMasterService.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=master_bank_report.xlsx"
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
            Specification<CaMaster> spec = specBuilder.build(request.getFilters());
            InputStreamResource file = caMasterService.export(caMasterService.findAdvanceFilter(spec, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=master_bank_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}
