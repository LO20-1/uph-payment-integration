package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.CsxInquiryDto;
import valid.uph.opcs.model.dto.PsCsxEpayInqryDto;
import valid.uph.opcs.model.request.CsxEpayInqryRequest;
import valid.uph.opcs.service.impl.PsCsxEpayInqryService;

/**
 * Controller for managing PsCsxEpayInqry entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/csxepayinquiry")
public class PsCsxEpayInqryController {

    private final PsCsxEpayInqryService psCsxEpayInqryService;

    /**
     * Get all PsCsxEpayInqry records.
     *
     * @return List of PsCsxEpayInqryDto
     */
    @Operation(summary = "Get all PsCsxEpayInqry records", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all PsCsxEpayInqry records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayInqryDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsCsxEpayInqryDto>> getAllPsCsxEpayInqry() {
        List<PsCsxEpayInqryDto> psAcadProgList = psCsxEpayInqryService.getAll();
        return ResponseEntity.ok(psAcadProgList);
    }

    /**
     * Get PsCsxEpayInqry by ID.
     *
     * @param emplid The ID of the PsCsxEpayInqry entity.
     * @return PsCsxEpayInqryDto if found, else 404.
     */
    @Operation(summary = "Get PsCsxEpayInqry by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsCsxEpayInqry by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayInqry not found")
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsCsxEpayInqryDto>> getPsCsxEpayInquiryById(
        @PathVariable String emplid) {
        List<PsCsxEpayInqryDto> psCsxEpayInqryDto = psCsxEpayInqryService.getByIdentity(emplid);
        if (psCsxEpayInqryDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psCsxEpayInqryDto);
    }

    /**
     * Create a new PsCsxEpayInqry record.
     *
     * @param request The request data for creating a PsCsxEpayInqry.
     * @return Created PsCsxEpayInqryDto.
     */
    @Operation(summary = "Create a new PsCsxEpayInqry record", responses = {
        @ApiResponse(responseCode = "201", description = "Successfully created PsCsxEpayInqry record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayInqryDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsCsxEpayInqryDto> createPsCsxEpayInqry(
        @RequestBody @Valid CsxEpayInqryRequest request) {
        PsCsxEpayInqryDto createdPsCsxEpayInquiry = psCsxEpayInqryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPsCsxEpayInquiry);
    }

    /**
     * Update an existing PsCsxEpayInqry record.
     *
     * @param emplid  The ID of the PsCsxEpayInqry entity to update.
     * @param request The update request data.
     * @return Updated PsCsxEpayInqryDto if successful, else 404.
     */
    @Operation(summary = "Update an existing PsCsxEpayInqry record", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully updated PsCsxEpayInqry record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayInqry not found")
    })
    @PutMapping
    public ResponseEntity<List<PsCsxEpayInqryDto>> updatePsCsxEpayInqry(
        @PathVariable String emplid,
        @RequestBody @Valid CsxEpayInqryRequest request) {
        List<PsCsxEpayInqryDto> updated = psCsxEpayInqryService.update(emplid, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a PsCsxEpayInqry record by ID.
     *
     * @param emplid The ID of the PsCsxEpayInqry entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a PsCsxEpayInqry record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Successfully deleted PsCsxEpayInqry record"),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayInqry not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deletePsCsxEpayInqry(@PathVariable String emplid) {
        psCsxEpayInqryService.delete(emplid);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsCsxEpayInqry by emplid.
     *
     * @param emplid The ID of the PsCsxEpayInqry entity.
     * @return PsCsxEpayInqryDto if found, else 404.
     */
    @Operation(summary = "Get PsCsxEpayInqry by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsCsxEpayInqry by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayInqry not found")
    })
    @GetMapping("/student-credit")
    public ResponseEntity<List<CsxInquiryDto>> getPsCreditByEmplid(
        @RequestParam String emplid) {
        List<CsxInquiryDto> psCsxEpayInqryDto = psCsxEpayInqryService.getCreditByEmplid(emplid);
        if (psCsxEpayInqryDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psCsxEpayInqryDto);
    }
}
