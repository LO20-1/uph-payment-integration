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
import valid.uph.opcs.model.dto.PsNimHistoryDto;
import valid.uph.opcs.model.request.NimHistoryRequest;
import valid.uph.opcs.service.impl.PsNimHistoryService;

/**
 * The type PsNimHistoryController.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/nimhistory")
public class PsNimHistoryController {

    private final PsNimHistoryService psNimHistoryService;

    /**
     * Get all PsNimHistory records.
     *
     * @return List of PsNimHistoryDto
     */
    @Operation(summary = "Get all NIM history records", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all NIM history records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsNimHistoryDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsNimHistoryDto>> getAllNimHistories() {
        List<PsNimHistoryDto> nimHistories = psNimHistoryService.getAll();
        return ResponseEntity.ok(nimHistories);
    }

    /**
     * Get PsNimHistory by ID.
     *
     * @param businessUnit The ID of the PsNimHistory entity.
     * @return PsAcadProgDto if found, else 404.
     */
    @Operation(summary = "Get NIM history record by Business Unit", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved NIM history record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsNimHistoryDto.class))),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @GetMapping("/{businessUnit}")
    public ResponseEntity<List<PsNimHistoryDto>> getNimHistoryByBusinessUnit(
        @PathVariable String businessUnit) {
        List<PsNimHistoryDto> nimHistory = psNimHistoryService.getByIdentity(businessUnit);
        if (nimHistory == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(nimHistory);
    }

    /**
     * Create a new PsNimHistory record.
     *
     * @param request The request data for creating a PsNimHistory.
     * @return Created PsNimHistoryDto.
     */
    @Operation(summary = "Create a new NIM history record", responses = {
        @ApiResponse(responseCode = "201", description = "NIM history record created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsNimHistoryDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsNimHistoryDto> createNimHistory(
        @Valid @RequestBody NimHistoryRequest request) {
        PsNimHistoryDto createdNimHistory = psNimHistoryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNimHistory);
    }

    /**
     * Update an existing PsNimHistory record.
     *
     * @param businessUnit The ID of the PsNimHistory entity to update.
     * @param request      The update request data.
     * @return Updated PsNimHistoryDto if successful, else 404.
     */
    @Operation(summary = "Update an existing NIM history record", responses = {
        @ApiResponse(responseCode = "200", description = "NIM history record updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsNimHistoryDto.class))),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @PutMapping
    public ResponseEntity<List<PsNimHistoryDto>> updateNimHistory(
        @PathVariable String businessUnit,
        @Valid @RequestBody NimHistoryRequest request) {
        List<PsNimHistoryDto> updatedNimHistory = psNimHistoryService.update(businessUnit, request);
        if (updatedNimHistory == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedNimHistory);
    }

    /**
     * Delete a PsNimHistory record by ID.
     *
     * @param businessUnit The ID of the PsNimHistory entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a NIM history record by Business Unit", responses = {
        @ApiResponse(responseCode = "204", description = "NIM history record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteNimHistory(@PathVariable String businessUnit) {
        psNimHistoryService.delete(businessUnit);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsNimHistory record from running number.
     *
     * @param studentId The student id.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Get NIM history by Nbr Id", responses = {
        @ApiResponse(responseCode = "204", description = "NIM history record fetched"),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @GetMapping("/nim-nbrid/{studentId}")
    public ResponseEntity<List<PsNimHistoryDto>> getNimHistoryByNbr(
        @PathVariable String studentId) {
        List<PsNimHistoryDto> nimHistoryDto = psNimHistoryService.getByNbrId(studentId);
        if (nimHistoryDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(nimHistoryDto);
    }

    /**
     * Get PsNimHistory record by campus and check is it the newest.
     *
     * @param campusId The campus id.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Get NIM history by Nbr Id", responses = {
        @ApiResponse(responseCode = "204", description = "NIM history record fetched"),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @GetMapping("/nim-campusid/{campusId}")
    public ResponseEntity<List<PsNimHistoryDto>> getLatestNimHistory(
        @PathVariable String campusId) {
        List<PsNimHistoryDto> nimHistoryDto = psNimHistoryService.getLatestNim(campusId);
        if (nimHistoryDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(nimHistoryDto);
    }

    /**
     * Get PsNimHistory record for inquiry (suruchi).
     *
     * @param campusId & @param studentId The request.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Get NIM history", responses = {
        @ApiResponse(responseCode = "204", description = "NIM history record fetched"),
        @ApiResponse(responseCode = "404", description = "NIM history record not found")
    })
    @GetMapping("/nim-inquiry")
    public ResponseEntity<List<PsNimHistoryDto>> getLatestNimForInquiry(
        @RequestParam String campusId, @RequestParam String studentId) {
        List<PsNimHistoryDto> nimHistoryDto =
            psNimHistoryService.getLatestForInquiry(campusId, studentId);
        if (nimHistoryDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(nimHistoryDto);
    }
}
