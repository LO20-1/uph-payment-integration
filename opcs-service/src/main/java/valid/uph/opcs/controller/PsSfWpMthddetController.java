package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsSfTrxMasterDto;
import valid.uph.opcs.model.dto.PsSfWpMthddetDto;
import valid.uph.opcs.service.impl.PsSfWpMthddetService;

/**
 * The type PsSfWpMthddet controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/mthddet")
public class PsSfWpMthddetController {

    private final PsSfWpMthddetService psSfWpMthddetService;

    /**
     * Get all PsSfWpMthddet records.
     *
     * @return List of PsSfWpMthddet
     */
    @Operation(summary = "Get CaId", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved CaId",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxMasterDto.class)))
    })
    @GetMapping("/get-caid")
    public ResponseEntity<List<PsSfWpMthddetDto>> getCaId(
        @RequestParam String flag, @RequestParam String paymentMethodId) {
        List<PsSfWpMthddetDto> methodId =
            psSfWpMthddetService.getByPaymentMethodId(flag, paymentMethodId);
        return ResponseEntity.ok(methodId);
    }
}
