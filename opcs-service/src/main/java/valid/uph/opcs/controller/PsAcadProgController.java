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
import valid.uph.opcs.model.dto.PsAcadProgDto;
import valid.uph.opcs.model.request.AcadProgPersonalDataRequest;
import valid.uph.opcs.model.request.AcadProgRequest;
import valid.uph.opcs.service.impl.PsAcadProgService;

/**
 * Controller for managing PsAcadProg entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/acadprog")
public class PsAcadProgController {

    private final PsAcadProgService psAcadProgService;

    /**
     * Get all PsAcadProg records.
     *
     * @return List of PsAcadProgDto
     */
    @Operation(summary = "Get all PsAcadProg records", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all PsAcadProg records",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsAcadProgDto>> getAllPsAcadProg() {
        List<PsAcadProgDto> psAcadProgList = psAcadProgService.getAll();
        return ResponseEntity.ok(psAcadProgList);
    }

    /**
     * Get PsAcadProg by ID.
     *
     * @param emplid The ID of the PsAcadProg entity.
     * @return PsAcadProgDto if found, else 404.
     */
    @Operation(summary = "Get PsAcadProg by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsAcadProg by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PsAcadProg not found")
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsAcadProgDto>> getPsAcadProgById(@PathVariable String emplid) {
        List<PsAcadProgDto> psAcadProgDto = psAcadProgService.getByIdentity(emplid);
        if (psAcadProgDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psAcadProgDto);
    }

    /**
     * Create a new PsAcadProg record.
     *
     * @param request The request data for creating a PsAcadProg.
     * @return Created PsAcadProgDto.
     */
    @Operation(summary = "Create a new PsAcadProg record", responses = {
        @ApiResponse(responseCode = "201", description = "Successfully created PsAcadProg record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsAcadProgDto> createPsAcadProg(
        @RequestBody @Valid AcadProgRequest request) {
        PsAcadProgDto createdPsAcadProg = psAcadProgService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPsAcadProg);
    }

    /**
     * Update an existing PsAcadProg record.
     *
     * @param emplid  The ID of the PsAcadProg entity to update.
     * @param request The update request data.
     * @return Updated PsAcadProgDto if successful, else 404.
     */
    @Operation(summary = "Update an existing PsAcadProg record", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully updated PsAcadProg record",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PsAcadProg not found")
    })
    @PutMapping
    public ResponseEntity<List<PsAcadProgDto>> updatePsAcadProg(
        @PathVariable String emplid,
        @RequestBody @Valid AcadProgRequest request) {
        List<PsAcadProgDto> updatedPsAcadProg = psAcadProgService.update(emplid, request);
        if (updatedPsAcadProg == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedPsAcadProg);
    }

    /**
     * Delete a PsAcadProg record by ID.
     *
     * @param emplid The ID of the PsAcadProg entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a PsAcadProg record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Successfully deleted PsAcadProg record"),
        @ApiResponse(responseCode = "404", description = "PsAcadProg not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deletePsAcadProg(@PathVariable String emplid) {
        psAcadProgService.delete(emplid);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsAcadProg by current emplid and campus id.
     *
     * @param request The request of the PsAcadProg entity.
     * @return PsAcadProgDto if found, else 404.
     */
    @Operation(summary = "Get PsAcadProg by current emplid", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsAcadProg by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PsAcadProg not found")
    })
    @GetMapping("/acadprog-current-emplid")
    public ResponseEntity<List<InquiryAcadDto>> getPsAcadProgByCurrentEmplid(
        @Valid @RequestBody AcadProgPersonalDataRequest request) {
        List<InquiryAcadDto> psAcadProgDtoList =
            psAcadProgService.getAcadProgByCurrentEmplid(request);

        if (psAcadProgDtoList == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psAcadProgDtoList);
    }

    /**
     * Get PsAcadProg data to insert to header ocs2.
     *
     * @param emplid The emplid of the PsAcadProg entity.
     * @return PsAcadProgDto if found, else 404.
     */
    @Operation(summary = "Get PsAcadProg by current emplid", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PsAcadProg by ID",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PsAcadProg not found")
    })
    @GetMapping("/acadprog-data-headerocs2/{emplid}")
    public ResponseEntity<List<PsAcadProgDto>> getDataForHeaderOcs2(
        @PathVariable String emplid) {
        List<PsAcadProgDto> psAcadProgDtoList =
            psAcadProgService.getDataForHeaderOcs2(emplid);

        if (psAcadProgDtoList == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psAcadProgDtoList);
    }
}
