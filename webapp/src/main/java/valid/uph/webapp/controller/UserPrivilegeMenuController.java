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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.webapp.model.UserPrivilegeMenu;
import valid.uph.webapp.model.dto.projection.MenuGroupedViewProjection;
import valid.uph.webapp.model.request.user.UserPrivilegeMenuRequest;
import valid.uph.webapp.model.response.PrivilegeMenuResponse;
import valid.uph.webapp.service.user.UserPrivilegeMenuService;

@RestController
@RequestMapping("/api/user-privilege-menu")
@RequiredArgsConstructor
public class UserPrivilegeMenuController {

    private final UserPrivilegeMenuService userPrivilegeMenuService;

    @GetMapping
    @Operation(summary = "Get all privilege menus", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get all privilege menus",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = MenuGroupedViewProjection.class)))
    })
    public ResponseEntity<Page<PrivilegeMenuResponse>> getAllRolePrivilege(
        Pageable pageable) {
        Page<PrivilegeMenuResponse> page = userPrivilegeMenuService.getAllMenu(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/create")
    @Operation(summary = "Create privilege menu (create new sub menu)", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully create privilege menu",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserPrivilegeMenu.class)))
    })
    public ResponseEntity<UserPrivilegeMenu> createMenu(
        @RequestBody UserPrivilegeMenuRequest request) {
        UserPrivilegeMenu menu = userPrivilegeMenuService.create(request);
        return ResponseEntity.ok(menu);
    }

    @GetMapping("/{roleId}")
    @Operation(summary = "Get privilege menu based on roleId", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get privilege menu based roleId",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = MenuGroupedViewProjection.class)))
    })
    public ResponseEntity<Page<PrivilegeMenuResponse>> getMenuByRoleId(Pageable pageable,
                                                                       @PathVariable Long roleId) {
        Page<PrivilegeMenuResponse> page =
            userPrivilegeMenuService.getMenyByRoleId(pageable, roleId);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/logged-in")
    @Operation(summary = "Get privilege menu based on role logged in (show all menus based on logged in user role)", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully get privilege menu based on role logged in",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = MenuGroupedViewProjection.class)))
    })
    public ResponseEntity<Page<PrivilegeMenuResponse>> getMenuLoggedin(Pageable pageable) {
        Page<PrivilegeMenuResponse> page =
            userPrivilegeMenuService.getMenuLoggedin(pageable);
        return ResponseEntity.ok(page);
    }

    @DeleteMapping("/remove")
    @Operation(summary = "Delete privilege menu (delete sub menu)", responses = {
        @ApiResponse(responseCode = "200",
            description = "Successfully delete privilege menu",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Void.class)))
    })
    public ResponseEntity<Void> deleteRolePrivilege(
        @PathVariable UserPrivilegeMenuRequest request) {
        userPrivilegeMenuService.deleteMenu(request);
        return ResponseEntity.noContent().build();
    }
}
