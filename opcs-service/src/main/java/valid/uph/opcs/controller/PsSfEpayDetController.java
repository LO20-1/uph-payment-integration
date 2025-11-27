package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsSfEpayDetDto;
import valid.uph.opcs.service.impl.PsSfEpayDetService;

/**
 * The type PsSfEpayDet controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/epaydet")
public class PsSfEpayDetController {

    private final PsSfEpayDetService psSfEpayDetService;

    /**
     * Get all PsSfEpayDet records.
     *
     * @return List of PsSfEpayDet
     */
    @Operation(summary = "Get by id", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved by id",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfEpayDetDto.class)))
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsSfEpayDetDto>> getById(
        @PathVariable String emplid) {
        List<PsSfEpayDetDto> data = psSfEpayDetService.findByIdentity(emplid);
        return ResponseEntity.ok(data);
    }
}
