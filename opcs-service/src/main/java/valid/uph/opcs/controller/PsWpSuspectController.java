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
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsWpSuspectDto;
import valid.uph.opcs.model.dto.SuspectDto;
import valid.uph.opcs.service.impl.PsWpSuspectService;

/**
 * The type PsWpSuspect controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wpsuspect")
public class PsWpSuspectController {

    private final PsWpSuspectService psWpSuspectService;

    /**
     * Get all PsWpSuspect records.
     *
     * @return List of PsWpSuspect
     */
    @Operation(summary = "Get all wp suspect records", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWpSuspectDto.class)))
    })
    @GetMapping("/find-suspect")
    public ResponseEntity<List<SuspectDto>> getSuspect() {
        List<SuspectDto> records = psWpSuspectService.findSuspect();
        return ResponseEntity.ok(records);
    }
}
