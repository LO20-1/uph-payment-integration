package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PaymentFormDataDto;
import valid.uph.opcs.model.dto.PsAcadProgDto;
import valid.uph.opcs.service.impl.PaymentFormDataService;

/**
 * Controller for managing PaymentFormData entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/paymentform")
public class PaymentFormController {

    private final PaymentFormDataService paymentFormDataService;

    /**
     * Get PaymentFormData.
     *
     * @param noreg The noreg of the PaymentFormData entity.
     * @return PaymentFormDataDto if found, else 404.
     */
    @Operation(summary = "Get PaymentFormData by noreg", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PaymentFormData by noreg",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PaymentFormData not found")
    })
    @GetMapping("/getform/{noreg}")
    public ResponseEntity<List<PaymentFormDataDto>> getPaymentForm(
        @PathVariable String noreg) {
        List<PaymentFormDataDto> paymentFormDataDtos = paymentFormDataService.getPaymentForm(noreg);

        if (paymentFormDataDtos == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(paymentFormDataDtos);
    }

    /**
     * Get PaymentFormData.
     *
     * @param noreg The noreg of the PaymentFormData entity.
     * @return PaymentFormDataDto if found, else 404.
     */
    @Operation(summary = "Get PaymentFormData by noreg", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved PaymentFormData by noreg",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsAcadProgDto.class))),
        @ApiResponse(responseCode = "404", description = "PaymentFormData not found")
    })
    @GetMapping("/getform2/{noreg}")
    public ResponseEntity<List<PaymentFormDataDto>> getPaymentForm2(
        @PathVariable String noreg) {
        List<PaymentFormDataDto> paymentFormDataDtos =
            paymentFormDataService.getPaymentForm2(noreg);

        if (paymentFormDataDtos == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(paymentFormDataDtos);
    }
}
