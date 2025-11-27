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
import valid.uph.opcs.model.dto.PsSfWpDatVwDto;
import valid.uph.opcs.service.impl.PsSfWpDatVwService;

/**
 * The type PsSfWpDatVw controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/wpdat")
public class PsSfWpDatVwController {

    private final PsSfWpDatVwService psSfWpDatVwService;

    /**
     * Get all PsSfWpDatVw records.
     *
     * @return List of PsSfWpDatVw
     */
    @Operation(summary = "Get by id", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved by id",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsSfTrxMasterDto.class)))
    })
    @GetMapping("/{emplid}")
    public ResponseEntity<List<PsSfWpDatVwDto>> getById(
        @PathVariable String emplid) {
        List<PsSfWpDatVwDto> data = psSfWpDatVwService.findByIdentity(emplid);
        return ResponseEntity.ok(data);
    }
}
