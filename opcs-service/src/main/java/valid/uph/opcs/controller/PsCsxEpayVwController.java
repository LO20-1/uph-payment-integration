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
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsCsxEpayVwDto;
import valid.uph.opcs.model.request.CsxEpayVwRequest;
import valid.uph.opcs.service.impl.PsCsxEpayVwService;

/**
 * Controller for managing PsCsxEpayVw entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/csxepayvw")
public class PsCsxEpayVwController {

    private final PsCsxEpayVwService psCsxEpayVwService;

    /**
     * Get all PsCsxEpayVw records.
     *
     * @return List of PsCsxEpayVwDto
     */
    @Operation(summary = "Get all PsCsxEpayVw records", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all PsCsxEpayVw records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayVwDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsCsxEpayVwDto>> getAllPsCsxEpayVw() {
        List<PsCsxEpayVwDto> psCsxEpayVwDtos = psCsxEpayVwService.getAll();
        return ResponseEntity.ok(psCsxEpayVwDtos);
    }

    /**
     * Get PsCsxEpayVw by ID.
     *
     * @param emplid The ID of the PsCsxEpayVw entity.
     * @return PsCsxEpayVwDto if found, else 404.
     */
    @Operation(summary = "Get PsCsxEpayVw by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsCsxEpayVw by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayVwDto.class))),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayVw not found")
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsCsxEpayVwDto>> getPsCsxEpayVwById(
        @PathVariable String emplid) {
        List<PsCsxEpayVwDto> psCsxEpayVwDtos = psCsxEpayVwService.getByIdentity(emplid);
        if (psCsxEpayVwDtos == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psCsxEpayVwDtos);
    }

    /**
     * Create a new PsCsxEpayVw record.
     *
     * @param request The request data for creating a PsCsxEpayVw.
     * @return Created PsCsxEpayVwDto.
     */
    @Operation(summary = "Create a new PsCsxEpayVw record", responses = {
        @ApiResponse(responseCode = "201", description = "Successfully created PsCsxEpayVw record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayVwDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsCsxEpayVwDto> createPsCsxEpayVw(
        @RequestBody @Valid CsxEpayVwRequest request) {
        PsCsxEpayVwDto created = psCsxEpayVwService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing PsCsxEpayVw record.
     *
     * @param emplid  The ID of the PsCsxEpayVw entity to update.
     * @param request The update request data.
     * @return Updated PsCsxEpayVwDto if successful, else 404.
     */
    @Operation(summary = "Update an existing PsCsxEpayVw record", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully updated PsCsxEpayVw record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsCsxEpayVwDto.class))),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayVw not found")
    })
    @PutMapping
    public ResponseEntity<List<PsCsxEpayVwDto>> updatePsCsxEpayVw(
        @PathVariable String emplid,
        @RequestBody @Valid CsxEpayVwRequest request) {
        List<PsCsxEpayVwDto> updated = psCsxEpayVwService.update(emplid, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a PsCsxEpayVw record by ID.
     *
     * @param emplid The ID of the PsCsxEpayVw entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a PsCsxEpayVw record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Successfully deleted PsCsxEpayVw record"),
        @ApiResponse(responseCode = "404", description = "PsCsxEpayVw not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deletePsCsxEpayVw(@PathVariable String emplid) {
        psCsxEpayVwService.delete(emplid);
        return ResponseEntity.noContent().build();
    }
}
