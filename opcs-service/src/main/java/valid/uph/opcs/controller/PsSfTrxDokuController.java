package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsSfTrxDokuDto;
import valid.uph.opcs.model.request.TrxDokuRequest;
import valid.uph.opcs.model.request.UpdateDokuStatusRequest;
import valid.uph.opcs.service.impl.PsSfTrxDokuService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/dokutrx")
public class PsSfTrxDokuController {

    private final PsSfTrxDokuService psSfTrxDokuService;

    @Operation(summary = "Get current transaction", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved transaction",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxDokuDto.class)))
    })
    @GetMapping("/current-trx")
    public ResponseEntity<List<PsSfTrxDokuDto>> getCurrentTransaction(
        @RequestParam String trxId, @RequestParam String sessionId,
        @RequestParam BigDecimal amount, @RequestParam Long effSeq) {

        List<PsSfTrxDokuDto> transactions =
            psSfTrxDokuService.getCurrentTransaction(trxId, sessionId, amount, effSeq);
        return ResponseEntity.ok(transactions);
    }

    @Operation(summary = "Get current transaction", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved transaction",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxDokuDto.class)))
    })
    @GetMapping("/current-max-trx")
    public ResponseEntity<List<PsSfTrxDokuDto>> getCurrentMaxTransaction(
        @RequestParam String trxId) {

        List<PsSfTrxDokuDto> transactions = psSfTrxDokuService.getCurrentMaxTransaction(trxId);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Create a new PsSfTrxDoku record.
     *
     * @param request The request data for creating a PsSfTrxDoku.
     * @return Created PsSfTrxDokuDto.
     */
    @Operation(summary = "Create a new PsSfTrxDoku", responses = {
        @ApiResponse(responseCode = "201", description = "PsSfTrxDoku created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxDokuDto.class)))
    })
    @PostMapping("/create")
    public ResponseEntity<PsSfTrxDokuDto> createTrxDoku(
        @Valid @RequestBody TrxDokuRequest request) {
        PsSfTrxDokuDto createTrxDoku = psSfTrxDokuService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createTrxDoku);
    }

    @Operation(summary = "Get current transaction", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved transaction",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxDokuDto.class)))
    })
    @GetMapping("/extra-admin")
    public ResponseEntity<List<PsSfTrxDokuDto>> getExtraAdmin(
        @RequestParam String trxId, @RequestParam Long effseq) {

        List<PsSfTrxDokuDto> transactions = psSfTrxDokuService.getExtraAdmin(trxId, effseq);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Update PsSfTrxDoku record.
     *
     * @param request The request data for creating a PsSfTrxDoku.
     * @return Created PsSfTrxDokuDto.
     */
    @Operation(summary = "Update a new PsSfTrxDoku", responses = {
        @ApiResponse(responseCode = "201", description = "PsSfTrxDoku updated successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxDokuDto.class)))
    })
    @PostMapping("/update-status")
    public ResponseEntity<Boolean> updateStatus(
        @Valid @RequestBody UpdateDokuStatusRequest request) {
        Boolean updateTrxDoku = psSfTrxDokuService.updateStatus(request);
        return ResponseEntity.status(HttpStatus.OK).body(updateTrxDoku);
    }

}