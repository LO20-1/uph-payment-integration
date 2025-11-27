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
import valid.uph.opcs.model.dto.PsWmMastersDto;
import valid.uph.opcs.model.request.WmMastersRequest;
import valid.uph.opcs.service.impl.PsWmMastersService;

/**
 * The type PsWmMasters controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wmmasters")
public class PsWmMastersController {

    private final PsWmMastersService psWmMastersService;

    /**
     * Get all PsWmMasters records.
     *
     * @return List of PsWmMasters
     */
    @Operation(summary = "Get all WP Exclude records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmMastersDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsWmMastersDto>> getAllWpExcludes() {
        List<PsWmMastersDto> records = psWmMastersService.getAll();
        return ResponseEntity.ok(records);
    }

    /**
     * Get PsWmMasters by ID.
     *
     * @param id The ID of the PsWmMasters entity.
     * @return PsWmMasters if found, else 404.
     */
    @Operation(summary = "Get WP Exclude by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmMastersDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsWmMastersDto>> getWpExcludeById(@PathVariable Long id) {
        List<PsWmMastersDto> records = psWmMastersService.getByIdentity(id);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Create a new PsWmMasters record.
     *
     * @param request The request data for creating a PsWmMasters.
     * @return Created PsWmMastersDto.
     */
    @Operation(summary = "Create a new WP Exclude record", responses = {
        @ApiResponse(responseCode = "201", description = "Record created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmMastersDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsWmMastersDto> createWpExclude(
        @Valid @RequestBody WmMastersRequest request) {
        PsWmMastersDto createdRecord = psWmMastersService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
    }

    /**
     * Update an existing PsWmMasters record.
     *
     * @param id      The ID of the PsWmMasters entity to update.
     * @param request The update request data.
     * @return Updated PsWmMastersDto if successful, else 404.
     */
    @Operation(summary = "Update an existing WP Exclude record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmMastersDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping
    public ResponseEntity<List<PsWmMastersDto>> updateWpExclude(
        @PathVariable Long id,
        @Valid @RequestBody WmMastersRequest request) {
        List<PsWmMastersDto> updatedRecord = psWmMastersService.update(id, request);
        if (updatedRecord.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedRecord);
    }

    /**
     * Delete a PsWmMasters record by ID.
     *
     * @param id The ID of the PsWmMasters entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a WP Exclude record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteWpExclude(@PathVariable Long id) {
        psWmMastersService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
