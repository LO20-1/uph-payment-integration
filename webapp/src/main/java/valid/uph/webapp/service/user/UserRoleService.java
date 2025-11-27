package valid.uph.webapp.service.user;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import valid.uph.webapp.enume.ValidRoles;
import valid.uph.webapp.model.UserRole;
import valid.uph.webapp.model.request.user.UserRoleRequest;
import valid.uph.webapp.repository.UserRoleRepository;

@Service
@RequiredArgsConstructor
public class UserRoleService {

    private final UserRoleRepository userRoleRepository;

    public Page<UserRole> getAllRoles(Pageable pageable) {
        return userRoleRepository.getPaged(pageable);
    }

    public UserRole create(UserRoleRequest request) {
        UserRole role = new UserRole();
        role.setName(request.getRoleName());

        return userRoleRepository.save(role);
    }

    public Optional<UserRole> getRoleById(Long id) {
        return userRoleRepository.getByRoleId(id);
    }

    public UserRole updateRole(UserRoleRequest request) {
        UserRole role = userRoleRepository.getByRoleId(request.getRoleId()).orElseGet(null);
        role.setName(request.getRoleName());

        return userRoleRepository.save(role);
    }

    public Boolean deleteRole(Long roleId) {
        Boolean isRoleSafeToDelete = userRoleRepository.isSafeToDelete(roleId);

        if (!isRoleSafeToDelete) {
            return false;
        }

        UserRole userRole = userRoleRepository.getByRoleId(roleId).get();

        if (!userRole.getName().equals(ValidRoles.ADMIN.getValue())) {
            userRoleRepository.deleteById(roleId);
            return true;
        }

        return false;
    }
}