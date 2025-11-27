package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import valid.uph.opcs.entity.PsWmFormSequenceFailed;
import valid.uph.opcs.model.request.UnusedFormRequest;
import valid.uph.opcs.model.request.WmFormSequenceFailedRequest;
import valid.uph.opcs.model.response.BaseValueResponse;
import valid.uph.opcs.service.impl.PsWmFormSequenceFailedService;

/**
 * The type PsWmFormSequenceFailed controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wmformsequencefailed")
public class PsWmFormSequenceFailedController {

    private final PsWmFormSequenceFailedService psWmFormSequenceService;

    /**
     * Delete a PsWmFormSequenceFailed record by request.
     *
     * @param request The request of the PsWmFormSequenceFailed entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a PsWmFormSequenceFailed record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Record deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Record not found")
    })
    @DeleteMapping("/delete-unused")
    public ResponseEntity<BaseValueResponse> deleteWpExclude(
        @RequestBody @Valid UnusedFormRequest request) {
        BaseValueResponse response = new BaseValueResponse();
        try {
            psWmFormSequenceService.deleteUnusedForm(request);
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

    @PostMapping
    public ResponseEntity<PsWmFormSequenceFailed> create(@RequestBody WmFormSequenceFailedRequest request) {
        PsWmFormSequenceFailed createdRecord = psWmFormSequenceService.create(request);
        return ResponseEntity.ok(createdRecord);
    }
}
