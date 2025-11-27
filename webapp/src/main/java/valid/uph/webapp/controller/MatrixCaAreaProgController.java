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
import valid.uph.webapp.model.MatrixCaAreaProg;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.MatrixCaAreaProgDto;
import valid.uph.webapp.model.key.MatrixCaAreaProgId;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.MatrixCaAreaProgFilterRequest;
import valid.uph.webapp.service.setupimpl.MatrixCaAreaProgService;
import valid.uph.webapp.specification.SpecificationBuilder;

@RestController
@RequestMapping("/api/matrix-ca-area-prog")
@RequiredArgsConstructor
public class MatrixCaAreaProgController {

    private final MatrixCaAreaProgService service;
    private final SpecificationBuilder<MatrixCaAreaProg> specBuilder;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<BasePageResponse<MatrixCaAreaProgDto>> getFiltered(
        @RequestParam(required = false) String field,
        @RequestParam(required = false) LocalDate starDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        MatrixCaAreaProgFilterRequest filter = new MatrixCaAreaProgFilterRequest(field, starDate, endDate);
        return ResponseEntity.ok(BasePageResponse.build(service.findFiltered(filter, pageable)));
    }

    @PostMapping("/filter")
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<BasePageResponse<MatrixCaAreaProgDto>> advanceFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        Specification<MatrixCaAreaProg> spec = specBuilder.build(request.getFilters());
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilter(spec, pageable)));
    }

    @GetMapping("/{caId}/{areaCode}/{acadProg}")
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<MatrixCaAreaProgDto> getByCompositeId(
        @PathVariable String caId,
        @PathVariable String areaCode,
        @PathVariable String acadProg) {
        return ResponseEntity.ok(service.findByCaIdAreaProg(caId, areaCode, acadProg));
    }

    @PostMapping
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<MatrixCaAreaProgDto> create(@RequestBody MatrixCaAreaProgDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<MatrixCaAreaProgDto> update(@RequestBody MatrixCaAreaProgDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @DeleteMapping
    @PreAuthorize("@authHelper.canAccess('Setup Matrix Area')")
    public ResponseEntity<Map<String, Object>> delete(@RequestBody MatrixCaAreaProgId id) {
        Map<String, Object> response = new HashMap<>();
        try {
            service.delete(id);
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
        @RequestParam(required = false) String field,
        @RequestParam(required = false) LocalDate starDate,
        @RequestParam(required = false) LocalDate endDate,
        Pageable pageable
    ) {
        try {
            MatrixCaAreaProgFilterRequest request = new MatrixCaAreaProgFilterRequest(field, starDate, endDate);
            InputStreamResource file = service.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=matrix_area_report.xlsx"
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
            Specification<MatrixCaAreaProg> spec = specBuilder.build(request.getFilters());
            InputStreamResource file = service.export(service.findAdvanceFilter(spec, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=matrix_area_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}
