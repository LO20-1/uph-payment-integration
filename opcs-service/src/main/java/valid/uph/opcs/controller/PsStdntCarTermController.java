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
import valid.uph.opcs.model.dto.PsStdntCarTermDto;
import valid.uph.opcs.model.request.StdntCarTermRequest;
import valid.uph.opcs.service.impl.PsStdntCarTermService;

/**
 * The type PsStdntCarTermController.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/stdntcarterm")
public class PsStdntCarTermController {

    private final PsStdntCarTermService psStdntCarTermService;

    /**
     * Get all PsStdntCarTerm records.
     *
     * @return List of PsStdntCarTerm
     */
    @Operation(summary = "Get all student car terms", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all car terms",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsStdntCarTermDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsStdntCarTermDto>> getAllStudentCarTerms() {
        List<PsStdntCarTermDto> carTerms = psStdntCarTermService.getAll();
        return ResponseEntity.ok(carTerms);
    }

    /**
     * Get PsStdntCarTerm by ID.
     *
     * @param id The ID of the PsStdntCarTerm entity.
     * @return PsStdntCarTerm if found, else 404.
     */
    @Operation(summary = "Get student car term by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved car term",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsStdntCarTermDto.class))),
        @ApiResponse(responseCode = "404", description = "Car term not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsStdntCarTermDto>> getStudentCarTermById(@PathVariable String id) {
        List<PsStdntCarTermDto> carTerm = psStdntCarTermService.getByIdentity(id);
        if (carTerm == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(carTerm);
    }

    /**
     * Create a new PsStdntCarTerm record.
     *
     * @param request The request data for creating a PsStdntCarTerm.
     * @return Created PsStdntCarTermDto.
     */
    @Operation(summary = "Create a new student car term", responses = {
        @ApiResponse(responseCode = "201", description = "Car term created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsStdntCarTermDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsStdntCarTermDto> createStudentCarTerm(
        @Valid @RequestBody StdntCarTermRequest request) {
        PsStdntCarTermDto createdCarTerm = psStdntCarTermService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCarTerm);
    }

    /**
     * Update an existing PsStdntCarTerm record.
     *
     * @param id      The ID of the PsStdntCarTerm entity to update.
     * @param request The update request data.
     * @return Updated PsStdntCarTermDto if successful, else 404.
     */
    @Operation(summary = "Update an existing student car term", responses = {
        @ApiResponse(responseCode = "200", description = "Car term updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsStdntCarTermDto.class))),
        @ApiResponse(responseCode = "404", description = "Car term not found")
    })
    @PutMapping
    public ResponseEntity<List<PsStdntCarTermDto>> updateStudentCarTerm(
        @PathVariable String id,
        @Valid @RequestBody StdntCarTermRequest request) {
        List<PsStdntCarTermDto> updatedCarTerm = psStdntCarTermService.update(id, request);
        if (updatedCarTerm == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedCarTerm);
    }

    /**
     * Delete a PsStdntCarTerm record by ID.
     *
     * @param id The ID of the PsStdntCarTerm entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a student car term by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Car term deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Car term not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteStudentCarTerm(@PathVariable String id) {
        psStdntCarTermService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
