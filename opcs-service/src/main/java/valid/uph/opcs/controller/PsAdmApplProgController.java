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
import valid.uph.opcs.model.dto.InquiryAcadDto;
import valid.uph.opcs.model.dto.PsAdmApplProgDto;
import valid.uph.opcs.model.request.AcadProgActionRequest;
import valid.uph.opcs.model.request.AcadProgPersonalDataRequest;
import valid.uph.opcs.model.request.AdmApplProgRequest;
import valid.uph.opcs.service.impl.PsAdmApplProgService;

/**
 * The type PsAdmApplProg controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/admapplprog")
public class PsAdmApplProgController {

    private final PsAdmApplProgService psAdmApplProgService;

    /**
     * Get all PsAdmApplProg records.
     *
     * @return List of PsAdmApplProg
     */
    @Operation(summary = "Get all Admission Application Programs", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all Admission Application Programs",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsAdmApplProgDto>> getAllAdmApplProgs() {
        List<PsAdmApplProgDto> admissionPrograms = psAdmApplProgService.getAll();
        return ResponseEntity.ok(admissionPrograms);
    }

    /**
     * Get PsAdmApplProg by ID.
     *
     * @param emplid The ID of the PsStdntCarTerm entity.
     * @return PsAdmApplProg if found, else 404.
     */
    @Operation(summary = "Get Admission Application Program by ID", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved Admission Application Program",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class))),
        @ApiResponse(responseCode = "404", description = "Admission Application Program not found")
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsAdmApplProgDto>> getAdmApplProgById(
        @PathVariable String emplid) {
        List<PsAdmApplProgDto> admissionProgram = psAdmApplProgService.getByIdentity(emplid);
        if (admissionProgram == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(admissionProgram);
    }

    /**
     * Create a new PsAdmApplProg record.
     *
     * @param request The request data for creating a PsAdmApplProg.
     * @return Created PsAdmApplProgDto.
     */
    @Operation(summary = "Create a new Admission Application Program", responses = {
        @ApiResponse(responseCode = "201",
            description = "Admission Application Program created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsAdmApplProgDto> createAdmApplProg(
        @Valid @RequestBody AdmApplProgRequest request) {
        PsAdmApplProgDto createdAdmissionProgram = psAdmApplProgService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAdmissionProgram);
    }

    /**
     * Update an existing PsAdmApplProg record.
     *
     * @param emplid  The ID of the PsAdmApplProg entity to update.
     * @param request The update request data.
     * @return Updated PsAdmApplProgDto if successful, else 404.
     */
    @Operation(summary = "Update an existing Admission Application Program", responses = {
        @ApiResponse(responseCode = "200",
            description = "Admission Application Program updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class))),
        @ApiResponse(responseCode = "404", description = "Admission Application Program not found")
    })
    @PutMapping
    public ResponseEntity<List<PsAdmApplProgDto>> updateAdmApplProg(
        @PathVariable String emplid,
        @Valid @RequestBody AdmApplProgRequest request) {
        List<PsAdmApplProgDto> updatedAdmissionProgram =
            psAdmApplProgService.update(emplid, request);
        if (updatedAdmissionProgram == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedAdmissionProgram);
    }

    /**
     * Delete a PsAdmApplProg record by ID.
     *
     * @param emplid The ID of the PsAdmApplProg entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete an Admission Application Program by ID", responses = {
        @ApiResponse(responseCode = "204",
            description = "Admission Application Program deleted successfully"),
        @ApiResponse(responseCode = "404",
            description = "Admission Application Program not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteAdmApplProg(
        @PathVariable String emplid) {
        psAdmApplProgService.delete(emplid);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsAdmApplProg by current emplid and campus id.
     *
     * @param request The request of the PsStdntCarTerm entity.
     * @return PsAdmApplProg if found, else 404.
     */
    @Operation(summary = "Get Admission Application Program by current emplid", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved Admission Application Program",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class))),
        @ApiResponse(responseCode = "404", description = "Admission Application Program not found")
    })
    @GetMapping("/admapplprog-current-emplid")
    public ResponseEntity<List<InquiryAcadDto>> getAdmApplProgByCurrentEmplid(
        @Valid @RequestBody AcadProgPersonalDataRequest request) {
        List<InquiryAcadDto> admissionProgram =
            psAdmApplProgService.getAdmApplByCurrentEmplid(request);
        if (admissionProgram == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(admissionProgram);
    }

    /**
     * Get PsAdmApplProg by emplid and acad prog.
     *
     * @param request The request of the PsStdntCarTerm entity.
     * @return PsAdmApplProg if found, else 404.
     */
    @Operation(summary = "Get Admission Application Program by current emplid", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved Admission Application Program",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAdmApplProgDto.class))),
        @ApiResponse(responseCode = "404", description = "Admission Application Program not found")
    })
    @GetMapping("/admapplprog-emplid-acadprog")
    public ResponseEntity<List<PsAdmApplProgDto>> getByEmplidAndAcadProg(
        @Valid @RequestBody AcadProgActionRequest request) {
        List<PsAdmApplProgDto> admissionProgram =
            psAdmApplProgService.getAdmApplByEmplidAcadProg(request);
        if (admissionProgram == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(admissionProgram);
    }

}
