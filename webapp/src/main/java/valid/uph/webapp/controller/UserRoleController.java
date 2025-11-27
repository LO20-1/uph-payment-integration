package valid.uph.webapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;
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
import valid.uph.webapp.enume.MessageEnum;
import valid.uph.webapp.model.UserRole;
import valid.uph.webapp.model.request.user.UserRoleRequest;
import valid.uph.webapp.service.user.UserRoleService;

@RestController
@RequestMapping("/api/user-role")
@RequiredArgsConstructor
public class UserRoleController {

    private final UserRoleService userRoleService;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Get all roles", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get all roles",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRole.class)))
    })
    public ResponseEntity<Page<UserRole>> getAllRoles(Pageable pageable) {
        Page<UserRole> page = userRoleService.getAllRoles(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/create")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Create new role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully create new role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRole.class)))
    })
    public ResponseEntity<UserRole> createRole(@RequestBody UserRoleRequest roleRequest) {
        UserRole role = userRoleService.create(roleRequest);
        return ResponseEntity.ok(role);
    }

    @GetMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Get role by roleId", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get role by roleId",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRole.class)))
    })
    public ResponseEntity<UserRole> getRoleById(@PathVariable Long id) {
        return userRoleService.getRoleById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Update role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully update role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserRole.class)))
    })
    public ResponseEntity<UserRole> updateRole(@RequestBody UserRoleRequest request) {
        UserRole updated = userRoleService.updateRole(request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('Role & Privilege')")
    @Operation(summary = "Delete role", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully delete role",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Void.class)))
    })
    public ResponseEntity<Map<String, Object>> deleteRole(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        Boolean isDeleted = userRoleService.deleteRole(id);

        if (!isDeleted) {
            response.put("status", HttpServletResponse.SC_NOT_MODIFIED);
            response.put("error", "Data issue");
            response.put("message", MessageEnum.FAILED_DELETE_NOT_NULL_ROLE.getValue());
            response.put("path", null);
            return ResponseEntity.badRequest().body(response);
        }

        response.put("status", HttpServletResponse.SC_OK);
        response.put("error", null);
        response.put("message", "Successfully delete role");
        response.put("path", null);
        return ResponseEntity.ok(response);
    }
}