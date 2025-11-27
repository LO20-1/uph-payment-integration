package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsSfWpReversalDto;
import valid.uph.opcs.model.request.WpReversalRequest;
import valid.uph.opcs.service.impl.PsSfWpReversalService;


/**
 * The type PsSfWpReversal controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wpreversal")
public class PsSfWpReversalController {

    private final PsSfWpReversalService psSfWpReversalService;

    /**
     * Get all PsSfWpReversal records.
     *
     * @return List of PsSfWpReversal
     */
    @Operation(summary = "Get all log", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all log",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfWpReversalDto.class)))
    })
    @PostMapping("/create")
    public ResponseEntity<PsSfWpReversalDto> createReversal(
        @Valid @RequestBody WpReversalRequest request) {
        PsSfWpReversalDto createLog = psSfWpReversalService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createLog);
    }
}
