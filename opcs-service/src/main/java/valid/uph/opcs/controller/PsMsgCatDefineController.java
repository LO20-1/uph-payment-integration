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
import valid.uph.opcs.model.dto.PsMsgCatDefineDto;
import valid.uph.opcs.service.impl.PsMsgCatDefineService;

/**
 * The type PsMsgCatDefine controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/msgdefine")
public class PsMsgCatDefineController {

    private final PsMsgCatDefineService psMsgCatDefineService;

    @Operation(summary = "Get email", responses = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved email",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PsMsgCatDefineDto.class)))
    })
    @GetMapping("/email-descr")
    public ResponseEntity<List<PsMsgCatDefineDto>> findByNbr(@RequestParam Long setNbr,
                                                             @RequestParam String msgNbr) {
        List<PsMsgCatDefineDto> email =
            psMsgCatDefineService.findByNbr(setNbr, msgNbr);
        return ResponseEntity.ok(email);
    }
}
