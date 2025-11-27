package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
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
import valid.uph.opcs.model.dto.PsWebPayLogDto;
import valid.uph.opcs.model.request.WebPayLogRequest;
import valid.uph.opcs.service.impl.PsSfWebPayLogService;

/**
 * The type PsSfWebPayLog controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/webpaylog")
public class PsSfWebPayLogController {

    private final PsSfWebPayLogService psSfWebPayLogService;

    /**
     * Get all PsSfWebPayLog records.
     *
     * @return List of PsSfWebPayLog
     */
    @Operation(summary = "Get all log", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all log",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWebPayLogDto.class)))
    })
    @PostMapping("/create")
    public ResponseEntity<Boolean> createWebPayLog(
        @Valid @RequestBody WebPayLogRequest request) {
        Boolean createLog = psSfWebPayLogService.createManual(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createLog);
    }


    /**
     * Update log records.
     *
     * @return List of PsSfWebPayLog
     */
    @Operation(summary = "update log", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully update log",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsWebPayLogDto.class)))
    })
    @PostMapping("/update-status/{trxId}")
    public ResponseEntity<Boolean> updateStatus(
        @Valid @RequestBody String trxId) {
        Boolean createLog = psSfWebPayLogService.updateStatus(trxId);
        return ResponseEntity.status(HttpStatus.OK).body(createLog);
    }

    /**
     * Get log records.
     *
     * @return List of PsSfWebPayLog
     */
    @Operation(summary = "Get log", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully get log", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PsWebPayLogDto.class)))})
    @GetMapping("/redirect")
    public ResponseEntity<List<PsWebPayLogDto>> getRedirectWebpayLog(@RequestParam String caId,
                                                                     @RequestParam String studentId,
                                                                     @RequestParam String trxId,
                                                                     @RequestParam
                                                                     String eventMsg) {

        List<PsWebPayLogDto> webPayLogDtoList =
            psSfWebPayLogService.getRedirectLog(caId, studentId, trxId, eventMsg);

        return ResponseEntity.status(HttpStatus.OK).body(webPayLogDtoList);
    }

}
