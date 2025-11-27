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

import valid.uph.opcs.entity.PsPersonalData;
import valid.uph.opcs.model.dto.PsPersonalDataDto;
import valid.uph.opcs.model.request.PersonalDataRequest;
import valid.uph.opcs.service.impl.PsPersonalDataService;

/**
 * The type PsPersonalData controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/personaldata")
public class PsPersonalDataController {

    private final PsPersonalDataService psPersonalDataService;

    /**
     * Get all PsPersonalData records.
     *
     * @return List of PsPersonalData
     */
    @Operation(summary = "Get all personal data", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all personal data",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPersonalDataDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsPersonalDataDto>> getAllPersonalData() {
        List<PsPersonalDataDto> personalData = psPersonalDataService.getAll();
        return ResponseEntity.ok(personalData);
    }

    /**
     * Get PsPersonalData by ID.
     *
     * @param id The ID of the PsPersonalData entity.
     * @return PsPersonalData if found, else 404.
     */
    @Operation(summary = "Get personal data by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved personal data",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPersonalDataDto.class))),
        @ApiResponse(responseCode = "404", description = "Personal data not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsPersonalDataDto>> getPersonalDataById(@PathVariable String id) {
        List<PsPersonalDataDto> personalData = psPersonalDataService.getByIdentity(id);
        if (personalData == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(personalData);
    }

    /**
     * Create a new PsPersonalData record.
     *
     * @param request The request data for creating a PsPersonalData.
     * @return Created PsPersonalDataDto.
     */
    @Operation(summary = "Create a new personal data record", responses = {
        @ApiResponse(responseCode = "201", description = "Personal data created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPersonalDataDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsPersonalDataDto> createPersonalData(
        @Valid @RequestBody PersonalDataRequest request) {
        PsPersonalDataDto createdPersonalData = psPersonalDataService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPersonalData);
    }

    /**
     * Update an existing PsPersonalData record.
     *
     * @param id      The ID of the PsPersonalData entity to update.
     * @param request The update request data.
     * @return Updated PsPersonalDataDto if successful, else 404.
     */
    @Operation(summary = "Update an existing personal data record", responses = {
        @ApiResponse(responseCode = "200", description = "Personal data updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPersonalDataDto.class))),
        @ApiResponse(responseCode = "404", description = "Personal data not found")
    })
    @PutMapping
    public ResponseEntity<List<PsPersonalDataDto>> updatePersonalData(
        @PathVariable String id,
        @Valid @RequestBody PersonalDataRequest request) {
        List<PsPersonalDataDto> updatedPersonalData = psPersonalDataService.update(id, request);
        if (updatedPersonalData == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedPersonalData);
    }

    /**
     * Delete a PsPersonalData record by ID.
     *
     * @param id The ID of the PsPersonalData entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete personal data by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Personal data deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Personal data not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deletePersonalData(@PathVariable String id) {
        psPersonalDataService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<PsPersonalData> getPersonalData(
            @RequestParam(required = true) String emplid,
            @RequestParam(required = true) String campusId) {
        
        if (emplid == null && campusId == null) {
            return ResponseEntity.badRequest().build();
        }

        PsPersonalData personalData = psPersonalDataService.getByIdOrCampusId(emplid, campusId);

        return personalData != null 
            ? ResponseEntity.ok(personalData) 
            : ResponseEntity.notFound().build();
    }
}
