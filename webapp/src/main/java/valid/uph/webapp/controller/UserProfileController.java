package valid.uph.webapp.controller;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.model.dto.projection.UserProfileViewSafeProjection;
import valid.uph.webapp.model.request.auth.RegisterDto;
import valid.uph.webapp.model.request.auth.UpdateUserDto;
import valid.uph.webapp.service.UserProfileService;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @GetMapping
    @PreAuthorize("@authHelper.canAccess('User')")
    public ResponseEntity<Page<UserProfileViewSafeProjection>> getAllUsers(Pageable pageable) {
        Page<UserProfileViewSafeProjection> page = userProfileService.getAllProfiles(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/register")
    @PreAuthorize("@authHelper.canAccess('User')")
    public ResponseEntity<UserProfile> register(@RequestBody RegisterDto registerDto) {
        Boolean userExisted = userProfileService.isUserExisted(registerDto);
        if (!userExisted) {
            UserProfile user = userProfileService.register(registerDto);
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.CONFLICT);
    }
    

    @GetMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('User')")
    public ResponseEntity<UserProfileViewSafeProjection> getUserById(@PathVariable UUID id) {
        return userProfileService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('User')")
    public ResponseEntity<UserProfileViewSafeProjection> updateUser(@PathVariable UUID id,
                                                                    @RequestBody
                                                                    UpdateUserDto request) {
        return userProfileService.updateUser(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@authHelper.canAccess('User')")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        userProfileService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
