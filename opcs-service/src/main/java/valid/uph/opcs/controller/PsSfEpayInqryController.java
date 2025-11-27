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
import valid.uph.opcs.model.dto.InquiryAcadDto;
import valid.uph.opcs.model.dto.InquiryItemDto;
import valid.uph.opcs.model.dto.PsSfEpayInqryDto;
import valid.uph.opcs.model.request.EpayInquiryRequest;
import valid.uph.opcs.service.impl.PsSfEpayInqryService;


/**
 * The type PsSfEpayInqry controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/epayinqry")
public class PsSfEpayInqryController {

    private final PsSfEpayInqryService psSfEpayInqryService;

    /**
     * Get all PsSfEpayInqry records.
     *
     * @return List of PsSfEpayInqry
     */
    @Operation(summary = "Get all Epay inquiries", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all inquiries",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsSfEpayInqryDto>> getAllEpayInquiries() {
        List<PsSfEpayInqryDto> inquiries = psSfEpayInqryService.getAll();
        return ResponseEntity.ok(inquiries);
    }

    /**
     * Get PsAcadProg by ID.
     *
     * @param id The ID of the PsSfEpayInqry entity.
     * @return PsSfEpayInqry if found, else 404.
     */
    @Operation(summary = "Get Epay inquiry by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved inquiry",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsSfEpayInqryDto>> getEpayInquiryById(@PathVariable String id) {
        List<PsSfEpayInqryDto> inquiry = psSfEpayInqryService.getByIdentity(id);
        if (inquiry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(inquiry);
    }

    /**
     * Create a new PsSfEpayInqry record.
     *
     * @param request The request data for creating a PsAcadProg.
     * @return Created PsSfEpayInqryDto.
     */
    @Operation(summary = "Create a new Epay inquiry", responses = {
        @ApiResponse(responseCode = "201", description = "Inquiry created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsSfEpayInqryDto> createEpayInquiry(
        @Valid @RequestBody EpayInquiryRequest request) {
        PsSfEpayInqryDto createdInquiry = psSfEpayInqryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdInquiry);
    }

    /**
     * Update an existing PsSfEpayInqry record.
     *
     * @param id      The ID of the PsSfEpayInqry entity to update.
     * @param request The update request data.
     * @return Updated PsSfEpayInqryDto if successful, else 404.
     */
    @Operation(summary = "Update an existing Epay inquiry", responses = {
        @ApiResponse(responseCode = "200", description = "Inquiry updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @PutMapping
    public ResponseEntity<List<PsSfEpayInqryDto>> updateEpayInquiry(
        @PathVariable String id,
        @Valid @RequestBody EpayInquiryRequest request) {
        List<PsSfEpayInqryDto> updatedInquiry = psSfEpayInqryService.update(id, request);
        if (updatedInquiry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedInquiry);
    }

    /**
     * Delete a PsAcadProg record by ID.
     *
     * @param id The ID of the PsSfEpayInqry entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete an Epay inquiry by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Inquiry deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteEpayInquiry(@PathVariable String id) {
        psSfEpayInqryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get PsSfInquiry based on acadprog.
     *
     * @param studentId The ID of the PsSfEpayInqry entity.
     * @return PsSfEpayInqry if found, else 404.
     */
    @Operation(summary = "Get inquiry based on acad-prog", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved inquiry",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @GetMapping("/inqry-acad-prog/{studentId}")
    public ResponseEntity<List<InquiryAcadDto>> getInqryByAcadProg(
        @PathVariable String studentId) {
        List<InquiryAcadDto> inquiry = psSfEpayInqryService.getInquiryByAcadProg(studentId);
        if (inquiry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(inquiry);
    }

    /**
     * Get PsSfInquiry by institution and emplid parse.
     *
     * @param institution and @param emplidParse The request of PsSfEpayInqry entity.
     * @return PsSfEpayInqry if found, else 404.
     */
    @Operation(summary = "Get inquiry by institution and emplid parse", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved inquiry",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @GetMapping("/inqry-institution-emplidparse")
    public ResponseEntity<List<InquiryItemDto>> getByInstitutionEmplidParse(
        @RequestParam String institution, @RequestParam String emplidParse) {
        List<InquiryItemDto> inquiry =
            psSfEpayInqryService.getInquiryByInstitutionAndEmplidParse(institution, emplidParse);
        if (inquiry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(inquiry);
    }

    /**
     * Get PsSfInquiry by student id.
     *
     * @param studentId The request of PsSfEpayInqry entity.
     * @return PsSfEpayInqry if found, else 404.
     */
    @Operation(summary = "Get inquiry by institution and emplid parse", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved inquiry",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayInqryDto.class))),
        @ApiResponse(responseCode = "404", description = "Inquiry not found")
    })
    @GetMapping("/inqry-studentid/{studentId}")
    public ResponseEntity<List<PsSfEpayInqryDto>> getByStudentId(
        @PathVariable String studentId) {
        List<PsSfEpayInqryDto> inquiry =
            psSfEpayInqryService.getByStudentId(studentId);
        if (inquiry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(inquiry);
    }

    /**
     * Get single business unit.  
     *
     * @return List of PsSfEpayInqry
     */
    @GetMapping("/business-unit")
    public ResponseEntity<String> getBusinessUnitByStudentOrEmplid(
        @RequestParam(required = false, defaultValue = "")  String studentId,
        @RequestParam(required = false, defaultValue = "")  String emplid
    ) {
        String businessUnit = psSfEpayInqryService
            .getBusinessUnitByStudentOrEmplid(
                studentId,
                emplid
            );
        
        if (businessUnit == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
            
        return ResponseEntity.ok(businessUnit);
    }
}
