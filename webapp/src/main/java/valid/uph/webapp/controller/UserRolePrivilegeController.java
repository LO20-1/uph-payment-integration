package valid.uph.webapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.webapp.model.UserRolePrivilege;
import valid.uph.webapp.model.request.user.UserRolePrivilegeRequest;
import valid.uph.webapp.model.response.RolePrivilegeResponse;
import valid.uph.webapp.service.user.UserRolePrivilegeService;

@RestController
@RequestMapping("/api/user-role-privilege")
@RequiredArgsConstructor
public class UserRolePrivilegeController {

    private final UserRolePrivilegeService userRolePrivilegeService;

    @GetMapping("/privilege-list-all")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Get all privileges group by role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get all privileges group by role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = RolePrivilegeResponse.class)))
    })
    public ResponseEntity<Page<RolePrivilegeResponse>> getAllRolePrivilege(
        Pageable pageable) {
        Page<RolePrivilegeResponse> page = userRolePrivilegeService.getAllRolePrivilege(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/privilege-list-user")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Get all privileges group by role based on logged in user", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get all privileges group by role based on logged in user",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = RolePrivilegeResponse.class)))
    })
    public ResponseEntity<Page<RolePrivilegeResponse>> getAllAggregateRolePrivilege(
        Pageable pageable) {
        Page<RolePrivilegeResponse> page =
            userRolePrivilegeService.getAggregatePrivilege(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/create")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Create new privileges to a role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully create new privileges to a role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRolePrivilege.class)))
    })
    public ResponseEntity<List<UserRolePrivilege>> createRole(
        @RequestBody UserRolePrivilegeRequest roleRequest) {
        List<UserRolePrivilege> role = userRolePrivilegeService.create(roleRequest);
        return ResponseEntity.ok(role);
    }

    @DeleteMapping("/remove")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Delete privileges from a role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully delete privileges from a role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Void.class)))
    })
    public ResponseEntity<Void> deleteRolePrivilege(
        @PathVariable UserRolePrivilegeRequest roleRequest) {
        userRolePrivilegeService.deleteRolePrivilege(roleRequest);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Update privileges to a role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully update new privileges to a role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRolePrivilege.class)))
    })
    public ResponseEntity<List<UserRolePrivilege>> updateRole(
        @RequestBody UserRolePrivilegeRequest roleRequest) {
        List<UserRolePrivilege> role = userRolePrivilegeService.update(roleRequest);
        return ResponseEntity.ok(role);
    }
}