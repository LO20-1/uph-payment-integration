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
import valid.uph.opcs.model.dto.PsSfVendorMstDto;
import valid.uph.opcs.service.impl.PsSfVendorMstService;

/**
 * The type PsSfVendorMst controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/vendormst")
public class PsSfVendorMstController {

    private final PsSfVendorMstService psSfVendorMstService;

    /**
     * Get all PsSfVendorMst records.
     *
     * @return List of PsSfVendorMst
     */
    @Operation(summary = "Get all vendor records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfVendorMstDto.class)))
    })
    @GetMapping("/find-shared-key")
    public ResponseEntity<List<PsSfVendorMstDto>> getSharedKey(@RequestParam String institution,
                                                               @RequestParam String bank) {
        List<PsSfVendorMstDto> records = psSfVendorMstService.findSharedKey(institution, bank);
        return ResponseEntity.ok(records);
    }

    /**
     * Get all PsSfVendorMst records.
     *
     * @return List of PsSfVendorMst
     */
    @Operation(summary = "Get all vendor records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfVendorMstDto.class)))
    })
    @GetMapping("/redirect-shared-key")
    public ResponseEntity<PsSfVendorMstDto> getRedirectSharedKey(
        @RequestParam String institution,
        @RequestParam String caId,
        @RequestParam String flag) {

        PsSfVendorMstDto records =
            psSfVendorMstService.findSharedKeyRedirect(institution, caId, flag);

        return ResponseEntity.ok(records);
    }
}
