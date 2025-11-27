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
import valid.uph.opcs.model.dto.PsSfWpEmailDto;
import valid.uph.opcs.service.impl.PsSfWpEmailService;

/**
 * The type PsSfWpEmail controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wpemail")
public class PsSfWpEmailController {

    private final PsSfWpEmailService psSfWpEmailService;

    @Operation(summary = "Get email", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved email",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfWpEmailDto.class)))
    })
    @GetMapping("/find-inst")
    public ResponseEntity<List<PsSfWpEmailDto>> findByInst(
        @RequestParam String institution, @RequestParam String acadCareer,
        @RequestParam String type) {

        List<PsSfWpEmailDto> transactions =
            psSfWpEmailService.findByInst(institution, acadCareer, type);
        return ResponseEntity.ok(transactions);
    }
}
