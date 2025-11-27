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
import valid.uph.webapp.model.UphAreaMaster;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.UphAreaMasterDto;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.UphAreaMasterFilterRequest;
import valid.uph.webapp.service.setupimpl.UphAreaMasterService;
import valid.uph.webapp.specification.SpecificationBuilder;

@RestController
@RequestMapping("/api/uph-area-master")
@RequiredArgsConstructor
public class UphAreaMasterController {

    private final UphAreaMasterService service;
    private final SpecificationBuilder<UphAreaMaster> specBuilder;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<BasePageResponse<UphAreaMasterDto>> getFiltered(
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        UphAreaMasterFilterRequest filter = UphAreaMasterFilterRequest.builder()
            .beginEffectiveDate(startDate)
            .endEffectiveDate(endDate)
            .build();

        return ResponseEntity.ok(BasePageResponse.build(service.findFiltered(filter, pageable)));
    }

    @PostMapping("/filter")
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<BasePageResponse<UphAreaMasterDto>> advanceFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        Specification<UphAreaMaster> spec = specBuilder.build(request.getFilters());
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilter(spec, pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<UphAreaMasterDto> getById(@PathVariable("id") String caId) {
        return ResponseEntity.ok(service.findById(caId));
    }

    @PostMapping
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<UphAreaMasterDto> create(@RequestBody UphAreaMasterDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<UphAreaMasterDto> update(@PathVariable("id") String areaCode, @RequestBody UphAreaMasterDto dto) {
        dto.setAreaCode(areaCode);
        return ResponseEntity.ok(service.save(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Master Area')")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable("id") String caId) {
        Map<String, Object> response = new HashMap<>();
        try {
            service.delete(caId);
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
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        try {
            UphAreaMasterFilterRequest request = UphAreaMasterFilterRequest.builder()
                .beginEffectiveDate(startDate)
                .endEffectiveDate(endDate)
                .build();
            InputStreamResource file = service.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=master_area_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }

    @PostMapping("/export")
    public ResponseEntity<InputStreamResource> export(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        try {
            Specification<UphAreaMaster> spec = specBuilder.build(request.getFilters());
            InputStreamResource file = service.export(service.findAdvanceFilter(spec, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=master_area_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}
