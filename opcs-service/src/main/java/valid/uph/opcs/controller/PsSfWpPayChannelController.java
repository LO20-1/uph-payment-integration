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
import valid.uph.opcs.model.dto.PsSfWpPayChannelDto;
import valid.uph.opcs.service.impl.PsSfWpPayChannelService;

/**
 * The type PsSfWpPayChannel controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wppaychannel")
public class PsSfWpPayChannelController {

    private final PsSfWpPayChannelService psSfWpPayChannelService;

    @Operation(summary = "Get email", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved email",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfWpPayChannelDto.class)))
    })
    @GetMapping("/find-channel")
    public ResponseEntity<List<PsSfWpPayChannelDto>> findByCaIdChannel(
        @RequestParam String caId, @RequestParam String payChannel, @RequestParam String flag) {

        List<PsSfWpPayChannelDto> channel =
            psSfWpPayChannelService.findChannel(caId, payChannel, flag);
        return ResponseEntity.ok(channel);
    }
}
