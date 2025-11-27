package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.persistence.EntityNotFoundException;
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
import valid.uph.opcs.model.dto.PsWmFormSequenceDto;
import valid.uph.opcs.model.request.PaymentFormRequest;
import valid.uph.opcs.model.request.WmFormSequenceRequest;
import valid.uph.opcs.model.response.BaseValueResponse;
import valid.uph.opcs.service.impl.PsWmFormSequenceService;

/**
 * The type PsWmFormSequence controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wmformsequence")
public class PsWmFormSequenceController {

    private final PsWmFormSequenceService psWmFormSequenceService;

    /**
     * Get all PsWmFormSequence records.
     *
     * @return List of PsWmFormSequence
     */
    @Operation(summary = "Get all WP Exclude records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmFormSequenceDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsWmFormSequenceDto>> getAllWpExcludes() {
        List<PsWmFormSequenceDto> records = psWmFormSequenceService.getAll();
        return ResponseEntity.ok(records);
    }

    /**
     * Get PsWmFormSequence by ID.
     *
     * @param id The ID of the PsWmFormSequence entity.
     * @return PsWmFormSequence if found, else 404.
     */
    @Operation(summary = "Get WP Exclude by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmFormSequenceDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsWmFormSequenceDto>> getWpExcludeById(@PathVariable Long id) {
        List<PsWmFormSequenceDto> records = psWmFormSequenceService.getByIdentity(id);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Create a new PsWmFormSequence record.
     *
     * @param request The request data for creating a PsWmFormSequence.
     * @return Created PsWmFormSequenceDto.
     */
    @Operation(summary = "Create a new WP Exclude record", responses = {
        @ApiResponse(responseCode = "201", description = "Record created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmFormSequenceDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsWmFormSequenceDto> createWpExclude(
        @Valid @RequestBody WmFormSequenceRequest request) {
        PsWmFormSequenceDto createdRecord = psWmFormSequenceService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
    }

    /**
     * Update an existing PsWmFormSequence record.
     *
     * @param id      The ID of the PsWmFormSequence entity to update.
     * @param request The update request data.
     * @return Updated PsWmFormSequenceDto if successful, else 404.
     */
    @Operation(summary = "Update an existing WP Exclude record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmFormSequenceDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping
    public ResponseEntity<List<PsWmFormSequenceDto>> updateWpExclude(
        @PathVariable Long id,
        @Valid @RequestBody WmFormSequenceRequest request) {
        List<PsWmFormSequenceDto> updatedRecord = psWmFormSequenceService.update(id, request);
        if (updatedRecord.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedRecord);
    }

    /**
     * Delete a PsWmFormSequence record by ID.
     *
     * @param id The ID of the PsWmFormSequence entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a WP Exclude record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteWpExclude(@PathVariable Long id) {
        psWmFormSequenceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Update an existing PsWmFormSequence record by id.
     *
     * @param id      The ID of the PsWmFormSequence entity to update.
     * @param request The update request data.
     * @return BaseValueResponse if successful, else 404.
     */
    @Operation(summary = "Update an existing PsWmFormSequence record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmFormSequenceDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping("/payment-form/{noreg}")
    public ResponseEntity<BaseValueResponse> updateFormPayment(
        @PathVariable Long id,
        @Valid @RequestBody PaymentFormRequest request) {
        BaseValueResponse response = new BaseValueResponse();

        try {
            psWmFormSequenceService.updatePaymentForm(id, request);
            response.setSuccess(true);
            return ResponseEntity.ok(response);
        } catch (EntityNotFoundException e) {
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        } catch (Exception e) {
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
