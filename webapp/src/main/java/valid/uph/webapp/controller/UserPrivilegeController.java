package valid.uph.webapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.webapp.model.UserPrivilege;
import valid.uph.webapp.model.request.user.UserPrivilegeRequest;
import valid.uph.webapp.service.user.UserPrivilegeService;

@RestController
@RequestMapping("/api/user-privilege")
@RequiredArgsConstructor
public class UserPrivilegeController {

    private final UserPrivilegeService userPrivilegeService;

    @GetMapping
    @Operation(summary = "Get all Privileges", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved all Privileges",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserPrivilege.class)))
    })
    public ResponseEntity<Page<UserPrivilege>> getAllPrivileges(Pageable pageable) {
        Page<UserPrivilege> page = userPrivilegeService.getAllPrivileges(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/create")
    @Operation(summary = "Create new privilege (create new master menu)", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully create privilege",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserPrivilege.class)))
    })
    public ResponseEntity<UserPrivilege> createPrivileges(
        @RequestBody UserPrivilegeRequest privilegeRequest) {
        UserPrivilege privilege = userPrivilegeService.create(privilegeRequest);
        return ResponseEntity.ok(privilege);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get privileges by privilegeId", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully retrieved Privileges by privilegeId",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserPrivilege.class)))
    })
    public ResponseEntity<UserPrivilege> getPrivilegeById(@PathVariable Long id) {
        return userPrivilegeService.getPrivilegeById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    @Operation(summary = "Update privilege", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully update Privilege",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserPrivilege.class)))
    })
    public ResponseEntity<UserPrivilege> updatePrivilege(
        @RequestBody UserPrivilegeRequest request) {
        UserPrivilege updated = userPrivilegeService.updatePrivilege(request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete privilege", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully delete Privilege",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Void.class)))
    })
    public ResponseEntity<Void> deletePrivilege(@PathVariable Long id) {
        userPrivilegeService.deletePrivilege(id);
        return ResponseEntity.noContent().build();
    }
}
