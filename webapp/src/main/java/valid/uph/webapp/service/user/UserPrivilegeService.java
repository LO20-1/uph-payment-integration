package valid.uph.webapp.service.user;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import valid.uph.webapp.model.UserPrivilege;
import valid.uph.webapp.model.request.user.UserPrivilegeRequest;
import valid.uph.webapp.repository.UserPrivilegeRepository;

@Service
@RequiredArgsConstructor
public class UserPrivilegeService {

    private final UserPrivilegeRepository userPrivilegeRepository;

    public Page<UserPrivilege> getAllPrivileges(Pageable pageable) {
        return userPrivilegeRepository.getPaged(pageable);
    }

    public UserPrivilege create(UserPrivilegeRequest request) {
        UserPrivilege privilege = new UserPrivilege();
        privilege.setPrivilegeName(request.getPrivilegeName());

        return userPrivilegeRepository.save(privilege);
    }

    public Optional<UserPrivilege> getPrivilegeById(Long id) {
        return userPrivilegeRepository.getByPrivilegeId(id);
    }

    public UserPrivilege updatePrivilege(UserPrivilegeRequest request) {
        UserPrivilege privilege =
            userPrivilegeRepository.getByPrivilegeId(request.getPrivilegeId()).orElseGet(null);
        privilege.setPrivilegeName(request.getPrivilegeName());

        return userPrivilegeRepository.save(privilege);
    }

    public void deletePrivilege(Long privilegeId) {
        userPrivilegeRepository.deleteById(privilegeId);
    }
}
