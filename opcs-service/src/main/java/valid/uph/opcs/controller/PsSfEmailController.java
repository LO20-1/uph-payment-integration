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
import valid.uph.opcs.model.dto.PsEmailAddressDto;
import valid.uph.opcs.service.impl.PsSfEmailService;

/**
 * The type PsSfEmail controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/email")
public class PsSfEmailController {

    private final PsSfEmailService psSfEmailService;

    @Operation(summary = "Get email", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved email",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsEmailAddressDto.class)))
    })
    @GetMapping("/find-email")
    public ResponseEntity<List<PsEmailAddressDto>> findEmailByIdAndFlag(
        @RequestParam String emplid, @RequestParam String prefFlag) {

        List<PsEmailAddressDto> transactions = psSfEmailService.findEmailById(prefFlag, emplid);
        return ResponseEntity.ok(transactions);
    }
}
