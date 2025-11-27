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
import valid.uph.webapp.model.BeasiswaBlock;
import valid.uph.webapp.model.dto.BasePageResponse;
import valid.uph.webapp.model.dto.BeasiswaBlockDto;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.BeasiswaBlockFilterRequest;
import valid.uph.webapp.service.setupimpl.BeasiswaBlockService;
import valid.uph.webapp.specification.SpecificationBuilder;

@RestController
@RequestMapping("/api/beasiswa-block")
@RequiredArgsConstructor
public class BeasiswaBlockController {

    private final BeasiswaBlockService service;
    private final SpecificationBuilder<BeasiswaBlock> specBuilder;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<BasePageResponse<BeasiswaBlockDto>> getFiltered(
        @RequestParam(required = false) String studentId,
        Pageable pageable
    ) {
        BeasiswaBlockFilterRequest filter = new BeasiswaBlockFilterRequest(studentId);
        return ResponseEntity.ok(BasePageResponse.build(service.findFiltered(filter, pageable)));
    }

    @PostMapping("/filter")
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<BasePageResponse<BeasiswaBlockDto>> advanceFilter(
        @RequestBody AdvancedFilterRequest request,
        Pageable pageable
    ) {
        Specification<BeasiswaBlock> spec = specBuilder.build(request.getFilters());
        return ResponseEntity.ok(BasePageResponse.build(service.findAdvanceFilter(spec, pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<BeasiswaBlockDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<BeasiswaBlockDto> create(@RequestBody BeasiswaBlockDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<BeasiswaBlockDto> update(@PathVariable String id, @RequestBody BeasiswaBlockDto dto) {
        dto.setStudentId(id);
        return ResponseEntity.ok(service.save(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Setup Block ePayment')")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        Map<String, Object> res = new HashMap<>();
        try {
            service.delete(id);
            res.put("success", true);
            res.put("message", "Successfully deleted");
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            res.put("success", false);
            res.put("message", "Failed to delete: " + e.getMessage());
            return ResponseEntity.badRequest().body(res);
        }
    }

    @GetMapping("/export")
    public ResponseEntity<InputStreamResource> export(
        @RequestParam(required = false) String studentId,
        Pageable pageable
    ) {
        try {
            BeasiswaBlockFilterRequest request = new BeasiswaBlockFilterRequest(studentId);

            InputStreamResource file = service.export(request, pageable);
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=beasiswa_block_report.xlsx"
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
            Specification<BeasiswaBlock> spec = specBuilder.build(request.getFilters());
            InputStreamResource file = service.export(service.findAdvanceFilter(spec, pageable));
            return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION, 
                    "attachment; filename=beasiswa_block_report.xlsx"
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(null);
        }
    }
}

