package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsEmailAddressDto;
import valid.uph.opcs.model.dto.PsInstVwDto;
import valid.uph.opcs.service.impl.PsInstVwService;

/**
 * Controller for managing PsItemTypeTbl entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/psinstvw")
public class PsInstVwController {

    private final PsInstVwService psInstVwService;

    @Operation(summary = "Get email", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved email",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsEmailAddressDto.class)))
    })
    @GetMapping("/find-inst")
    public ResponseEntity<PsInstVwDto> findInstitution(@RequestParam String inst) {

        PsInstVwDto instVwDtos = psInstVwService.findByInst(inst);
        return ResponseEntity.ok(instVwDtos);
    }
}
