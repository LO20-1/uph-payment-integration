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
import valid.uph.opcs.model.dto.DokuChannelDto;
import valid.uph.opcs.model.dto.PsSfCaIdDto;
import valid.uph.opcs.service.impl.PsSfCaIdService;

/**
 * The type PsSfCaId controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/sfcaid")
public class PsSfCaIdController {

    private final PsSfCaIdService psSfCaIdService;

    /**
     * Get all PsSfCaId records.
     *
     * @return List of PsSfCaId
     */
    @Operation(summary = "Get channel id", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all channel id",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfCaIdDto.class)))
    })
    @GetMapping("/channelid")
    public ResponseEntity<List<DokuChannelDto>> getChannelId(
        @RequestParam String institution, @RequestParam String caId, @RequestParam String flag) {
        List<DokuChannelDto> transactions =
            psSfCaIdService.getChannelId(institution, caId, flag);
        return ResponseEntity.ok(transactions);
    }
}
