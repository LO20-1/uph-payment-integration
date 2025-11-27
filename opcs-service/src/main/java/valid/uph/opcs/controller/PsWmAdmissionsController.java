package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

import java.time.LocalDate;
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
import valid.uph.opcs.model.dto.AdmissionFormDto;
import valid.uph.opcs.model.dto.PsWmAdmissionsDto;
import valid.uph.opcs.model.request.AdmissionPaymentRequest;
import valid.uph.opcs.model.request.WmAdmissionNoRegRequest;
import valid.uph.opcs.model.request.WmAdmissionRequest;
import valid.uph.opcs.model.response.BaseValueResponse;
import valid.uph.opcs.service.impl.PsWmAdmissionsService;

/**
 * The type PsWmAdmissions controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wmadmissions")
public class PsWmAdmissionsController {

    private final PsWmAdmissionsService psWmAdmissionsService;

    /**
     * Get all PsWmAdmissions records.
     *
     * @return List of PsWmAdmissions
     */
    @Operation(summary = "Get all WP Exclude records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsWmAdmissionsDto>> getAllWmAdmissions() {
        List<PsWmAdmissionsDto> records = psWmAdmissionsService.getAll();
        return ResponseEntity.ok(records);
    }

    /**
     * Get PsWmAdmissions by ID.
     *
     * @param id The ID of the PsWmAdmissions entity.
     * @return PsWmAdmissions if found, else 404.
     */
    @Operation(summary = "Get WP Exclude by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsWmAdmissionsDto>> getWmAdmissionsById(@PathVariable Long id) {
        List<PsWmAdmissionsDto> records = psWmAdmissionsService.getByIdentity(id);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Create a new PsWmAdmissions record.
     *
     * @param request The request data for creating a PsWmAdmissions.
     * @return Created PsWmAdmissionsDto.
     */
    @Operation(summary = "Create a new WP Exclude record", responses = {
        @ApiResponse(responseCode = "201", description = "Record created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsWmAdmissionsDto> createWmAdmissions(
        @Valid @RequestBody WmAdmissionRequest request) {
        PsWmAdmissionsDto createdRecord = psWmAdmissionsService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
    }

    /**
     * Update an existing PsWmAdmissions record.
     *
     * @param id      The ID of the PsWmAdmissions entity to update.
     * @param request The update request data.
     * @return Updated PsWmAdmissionsDto if successful, else 404.
     */
    @Operation(summary = "Update an existing WP Exclude record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping
    public ResponseEntity<List<PsWmAdmissionsDto>> updateWmAdmissions(
        @PathVariable Long id,
        @Valid @RequestBody WmAdmissionRequest request) {
        List<PsWmAdmissionsDto> updatedRecord = psWmAdmissionsService.update(id, request);
        if (updatedRecord.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedRecord);
    }

    /**
     * Delete a PsWmAdmissions record by ID.
     *
     * @param id The ID of the PsWmAdmissions entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a WP Exclude record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteWmAdmissions(@PathVariable Long id) {
        psWmAdmissionsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsWmAdmissions by no reg.
     *
     * @param request the request of the PsWmAdmissions entity.
     * @return AdmissionFormDto if found, else 404.
     */
    @Operation(summary = "Get WM Admissions by no reg", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/wm-admission-noreg")
    public ResponseEntity<List<AdmissionFormDto>> getWmAdmissionsByNoReg(
        @Valid @RequestBody WmAdmissionNoRegRequest request) {
        List<AdmissionFormDto> records = psWmAdmissionsService.getAdmissionByNoreg(request);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Get PsWmAdmissions by no reg.
     *
     * @param noreg the noreg of the PsWmAdmissions entity.
     * @return PsWmAdmissions if found, else 404.
     */
    @Operation(summary = "Get WM Admissions by no reg", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @GetMapping("/noreg/{noreg}")
    public ResponseEntity<List<PsWmAdmissionsDto>> getByNoReg(
        @PathVariable String noreg) {
        List<PsWmAdmissionsDto> records = psWmAdmissionsService.getByNoreg(noreg);
        if (records.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(records);
    }

    /**
     * Update an existing PsWmAdmissions record by noreg.
     *
     * @param noreg   The ID of the PsWmAdmissions entity to update.
     * @param request The update request data.
     * @return BaseValueResponse if successful, else 404.
     */
    @Operation(summary = "Update an existing WP Exclude record", responses = {
        @ApiResponse(responseCode = "200", description = "Record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWmAdmissionsDto.class))),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @PutMapping("/payment-admission/{noreg}")
    public ResponseEntity<BaseValueResponse> updateAdmissionsByNoreg(
        @PathVariable String noreg,
        @Valid @RequestBody AdmissionPaymentRequest request) {
        BaseValueResponse response = new BaseValueResponse();

        try {
            psWmAdmissionsService.updateByNoreg(noreg, request);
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

    @PutMapping("/payment-admission-reversal/{noreg}")
    public ResponseEntity<BaseValueResponse> updateReversalAdmissionsByNoreg(
        @PathVariable String noreg,
        @RequestParam LocalDate date
    ) {
        BaseValueResponse response = new BaseValueResponse();

        try {
            psWmAdmissionsService.updateReversalByNoreg(noreg, date);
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
