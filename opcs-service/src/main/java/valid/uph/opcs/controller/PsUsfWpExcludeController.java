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
import valid.uph.opcs.model.dto.PsUsfWpExcludeDto;
import valid.uph.opcs.model.request.ValidateExcludeRequest;
import valid.uph.opcs.model.request.WmMastersRequest;
import valid.uph.opcs.model.request.WpExcludeRequest;
import valid.uph.opcs.service.impl.PsUsfWpExcludeService;

/**
 * The type PsUsfWpExclude controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wpexclude")
public class PsUsfWpExcludeController {

    private final PsUsfWpExcludeService psUsfWpExcludeService;

    /**
     * Get all PsUsfWpExclude records.
     *
     * @return List of PsUsfWpExclude
     */
    @Operation(summary = "Get all WP Exclude records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsUsfWpExcludeDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsUsfWpExcludeDto>> getAllWpExcludes() {
        List<PsUsfWpExcludeDto> records = psUsfWpExcludeService.getAll();
        return ResponseEntity.ok(records);
    }

    /**
     * Get PsUsfWpExclude by ID.
     *
     * @param id The ID of the PsUsfWpExclude entity.
     * @return PsUsfWpExclude if found, else 404.
     */
    @Operation(summary = "Get WP Exclude by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsUsfWpExcludeDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsUsfWpExcludeDto>> getWpExcludeById(@PathVariable String id) {
        List<PsUsfWpExcludeDto> records = psUsfWpExcludeService.getByIdentity(id);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Create a new PsUsfWpExclude record.
     *
     * @param request The request data for creating a PsUsfWpExclude.
     * @return Created PsUsfWpExcludeDto.
     */
    @Operation(summary = "Create a new WP Exclude record", responses = {
        @ApiResponse(responseCode = "201", description = "Record created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsUsfWpExcludeDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsUsfWpExcludeDto> createWpExclude(
        @Valid @RequestBody WpExcludeRequest request) {
        PsUsfWpExcludeDto createdRecord = psUsfWpExcludeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
    }

    /**
     * Update an existing PsUsfWpExclude record.
     *
     * @param id      The ID of the PsUsfWpExclude entity to update.
     * @param request The update request data.
     * @return Updated PsUsfWpExcludeDto if successful, else 404.
     */
    @Operation(summary = "Update an existing WP Exclude record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsUsfWpExcludeDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping
    public ResponseEntity<List<PsUsfWpExcludeDto>> updateWpExclude(
        @PathVariable String id,
        @Valid @RequestBody WmMastersRequest request) {
        List<PsUsfWpExcludeDto> updatedRecord = psUsfWpExcludeService.update(id, request);
        if (updatedRecord.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedRecord);
    }

    /**
     * Delete a PsUsfWpExclude record by ID.
     *
     * @param id The ID of the PsUsfWpExclude entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a WP Exclude record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteWpExclude(@PathVariable String id) {
        psUsfWpExcludeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsUsfWpExclude by student id, emplid or current emplid from nim history.
     *
     * @param request The request of the PsUsfWpExclude entity.
     * @return PsUsfWpExclude if found, else 404.
     */
    @Operation(summary = "Get WP Exclude", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsUsfWpExcludeDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PostMapping("/get-exclude-emplid")
    public ResponseEntity<List<PsUsfWpExcludeDto>> getValidatedEmplid(
        @Valid @RequestBody ValidateExcludeRequest request) {
        List<PsUsfWpExcludeDto> records = psUsfWpExcludeService.getValidatedEmplid(request);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

}
