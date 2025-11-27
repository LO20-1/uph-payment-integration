package valid.uph.webapp.helper;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.repository.UserProfileRepository;
import valid.uph.webapp.repository.UserRolePrivilegeRepository;

@Component("authHelper")
@RequiredArgsConstructor
public class RoleCheckerHelper {

    private final UserProfileRepository userProfileRepository;
    private final UserRolePrivilegeRepository userRolePrivilegeRepository;

    public boolean canAccess(String menu) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UserProfile user = userProfileRepository.findByLoweredUserName(username).orElse(null);

        if (user != null) {
            Boolean isPermitted = userRolePrivilegeRepository.hasAccess(user.getRoleId(), menu);

            return isPermitted;
        }
        return false;
    }
}