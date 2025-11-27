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
import valid.uph.opcs.model.dto.PsSfTrxMasterDto;
import valid.uph.opcs.model.dto.TransactionMasterDto;
import valid.uph.opcs.service.impl.PsSfTrxMasterService;

/**
 * The type PsSfTrxMaster controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/trxmaster")
public class PsSfTrxMasterController {

    private final PsSfTrxMasterService psSfTrxMasterService;

    /**
     * Get all PsSfTrxMaster records.
     *
     * @return List of PsSfTrxMaster
     */
    @Operation(summary = "Get doku transactions", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved all doku transactions", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PsSfTrxMasterDto.class)))})
    @GetMapping("/doku-transactions/{trxId}")
    public ResponseEntity<List<TransactionMasterDto>> getDokuTransactions(
        @PathVariable String trxId) {
        List<TransactionMasterDto> transactions = psSfTrxMasterService.getDokuTransactions(trxId);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Get all PsSfTrxMaster records.
     *
     * @return List of PsSfTrxMaster
     */
    @Operation(summary = "Get doku transactions by transaction id", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved doku transactions", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PsSfTrxMasterDto.class)))})
    @GetMapping("/{transactionid}")
    public ResponseEntity<PsSfTrxMasterDto> getById(@PathVariable String transactionid) {
        List<PsSfTrxMasterDto> transactionList = psSfTrxMasterService.getByIdentity(transactionid);
        PsSfTrxMasterDto transactions = null;

        if (!transactionList.isEmpty()) {
            transactions = transactionList.get(0);
        }
        return ResponseEntity.ok(transactions);
    }
}
