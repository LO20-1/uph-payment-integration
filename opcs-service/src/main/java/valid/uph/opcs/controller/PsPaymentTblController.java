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
import valid.uph.opcs.model.dto.PsPaymentTblDto;
import valid.uph.opcs.model.dto.PsPaymentTblPaymentDto;
import valid.uph.opcs.model.request.PaymentRequest;
import valid.uph.opcs.service.impl.PsPaymentTblService;


/**
 * The type PsPaymentTbl controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/payment")
public class PsPaymentTblController {

    private final PsPaymentTblService psPaymentTblService;

    /**
     * Get all PsPaymentTbl records.
     *
     * @return List of PsPaymentTbl
     */
    @Operation(summary = "Get all Payment records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all payments",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPaymentTblDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<PsPaymentTblDto>> getAllPayments() {
        List<PsPaymentTblDto> payments = psPaymentTblService.getAll();
        return ResponseEntity.ok(payments);
    }

    /**
     * Get PsPaymentTbl by ID.
     *
     * @param id The ID of the PsPaymentTbl entity.
     * @return PsPaymentTbl if found, else 404.
     */
    @Operation(summary = "Get Payment by ID", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved payment",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPaymentTblDto.class))),
        @ApiResponse(responseCode = "404", description = "Payment not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<PsPaymentTblDto>> getPaymentById(@PathVariable Long id) {
        List<PsPaymentTblDto> payment = psPaymentTblService.getByIdentity(id);
        if (payment.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(payment);
    }

    /**
     * Create a new PsPaymentTbl record.
     *
     * @param request The request data for creating a PsPaymentTbl.
     * @return Created PsPaymentTblDto.
     */
    @Operation(summary = "Create a new Payment record", responses = {
        @ApiResponse(responseCode = "201", description = "Payment created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPaymentTblDto.class)))
    })
    @PostMapping
    public ResponseEntity<PsPaymentTblDto> createPayment(
        @Valid @RequestBody PaymentRequest request) {
        PsPaymentTblDto createdPayment = psPaymentTblService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPayment);
    }

    /**
     * Update an existing PsPaymentTbl record.
     *
     * @param id      The ID of the PsPaymentTbl entity to update.
     * @param request The update request data.
     * @return Updated PsPaymentTblDto if successful, else 404.
     */
    @Operation(summary = "Update an existing Payment record", responses = {
        @ApiResponse(responseCode = "200", description = "Payment updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsPaymentTblDto.class))),
        @ApiResponse(responseCode = "404", description = "Payment not found")
    })
    @PutMapping
    public ResponseEntity<List<PsPaymentTblDto>> updatePayment(
        @PathVariable Long id,
        @Valid @RequestBody PaymentRequest request) {
        List<PsPaymentTblDto> updatedPayment = psPaymentTblService.update(id, request);
        if (updatedPayment.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedPayment);
    }

    /**
     * Delete a PsPaymentTbl record by ID.
     *
     * @param id The ID of the PsPaymentTbl entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete a Payment record by ID", responses = {
        @ApiResponse(responseCode = "204", description = "Payment deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Payment not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        psPaymentTblService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("trxSeqNum/{trxSeqNum}")
    public ResponseEntity<List<PsPaymentTblPaymentDto>>
    getByRef1andPaymentAmount(@PathVariable String trxSeqNum) {
        List<PsPaymentTblPaymentDto> list =
            psPaymentTblService.findByRef1andPaymentAmount(trxSeqNum);
        return ResponseEntity.ok(list);
    }

    @GetMapping("get-unposted/{trxId}")
    public ResponseEntity<List<PsPaymentTblDto>> getUnpostedPayment(
        @PathVariable String trxId) {
        List<PsPaymentTblDto> list = psPaymentTblService.findByRef1(trxId);
        return ResponseEntity.ok(list);
    }

}
