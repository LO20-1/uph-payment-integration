package valid.uph.webapp.service.user;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import valid.uph.webapp.model.UserPrivilegeMenu;
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.model.UserRole;
import valid.uph.webapp.model.UserRolePrivilege;
import valid.uph.webapp.model.dto.UserPrivilegeDto;
import valid.uph.webapp.model.dto.projection.UserPrivilegeMenuViewProjection;
import valid.uph.webapp.model.request.user.UserRolePrivilegeRequest;
import valid.uph.webapp.model.response.RolePrivilegeResponse;
import valid.uph.webapp.repository.UserProfileRepository;
import valid.uph.webapp.repository.UserRolePrivilegeRepository;

@Service
@RequiredArgsConstructor
public class UserRolePrivilegeService {

    private final UserRolePrivilegeRepository userRolePrivilegeRepository;
    private final UserProfileRepository userProfileRepository;

    public Page<RolePrivilegeResponse> getAllRolePrivilege(Pageable pageable) {
        Page<UserPrivilegeMenuViewProjection> pageResult =
            userRolePrivilegeRepository.getPaged(pageable);

        List<RolePrivilegeResponse> responses = pageResult.stream()
            .collect(Collectors.groupingBy(UserPrivilegeMenuViewProjection::getRoleId))
            .entrySet().stream()
            .map(roleEntry -> {

                UserRole role = new UserRole();
                role.setRoleId(roleEntry.getKey());
                role.setName(roleEntry.getValue().get(0).getRoleName());

                List<UserPrivilegeDto> privileges = roleEntry.getValue().stream()
                    .collect(Collectors.groupingBy(UserPrivilegeMenuViewProjection::getPrivilegeId))
                    .entrySet().stream()
                    .map(privEntry -> {
                        UserPrivilegeDto privilege = new UserPrivilegeDto();
                        privilege.setPrivilegeId(privEntry.getKey());
                        privilege.setPrivilegeName(privEntry.getValue().get(0).getPrivilegeName());

                        List<UserPrivilegeMenu> menus = privEntry.getValue().stream()
                            .map(p -> new UserPrivilegeMenu(
                                p.getMenuId(),
                                p.getPrivilegeId(),
                                p.getMenuName()
                            ))
                            .collect(Collectors.toList());

                        privilege.setMenus(menus);
                        return privilege;
                    })
                    .collect(Collectors.toList());

                return RolePrivilegeResponse.builder()
                    .role(role)
                    .privileges(privileges)
                    .build();
            })
            .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, responses.size());
    }


    public Page<RolePrivilegeResponse> getAggregatePrivilege(Pageable pageable) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        UserProfile user = userProfileRepository.findByLoweredUserName(username).orElse(null);

        if (user == null) {
            return null;
        }

        Page<UserPrivilegeMenuViewProjection> pageResult =
            userRolePrivilegeRepository.getAggregate(user.getUserId().toString(), pageable);

        List<RolePrivilegeResponse> responses = pageResult.stream()
            .collect(Collectors.groupingBy(UserPrivilegeMenuViewProjection::getRoleId))
            .entrySet().stream()
            .map(roleEntry -> {

                UserRole role = new UserRole();
                role.setRoleId(roleEntry.getKey());
                role.setName(roleEntry.getValue().get(0).getRoleName());


                List<UserPrivilegeDto> privileges = roleEntry.getValue().stream()
                    .collect(Collectors.groupingBy(UserPrivilegeMenuViewProjection::getPrivilegeId))
                    .entrySet().stream()
                    .map(privEntry -> {
                        UserPrivilegeDto privilege = new UserPrivilegeDto();
                        privilege.setPrivilegeId(privEntry.getKey());
                        privilege.setPrivilegeName(privEntry.getValue().get(0).getPrivilegeName());

                        List<UserPrivilegeMenu> menus = privEntry.getValue().stream()
                            .map(p -> new UserPrivilegeMenu(
                                p.getMenuId(),
                                p.getPrivilegeId(),
                                p.getMenuName()
                            ))
                            .collect(Collectors.toList());

                        privilege.setMenus(menus);
                        return privilege;
                    })
                    .collect(Collectors.toList());

                return RolePrivilegeResponse.builder()
                    .role(role)
                    .privileges(privileges)
                    .build();
            })
            .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, responses.size());
    }

    public List<UserRolePrivilege> create(UserRolePrivilegeRequest request) {
        List<UserRolePrivilege> entities = request.getPrivilegeMenuId().stream()
            .map(privId -> {
                UserRolePrivilege entity = new UserRolePrivilege();
                entity.setRoleId(request.getRoleId());
                entity.setPrivilegeMenuId(privId);
                return entity;
            })
            .toList();

        return userRolePrivilegeRepository.saveAll(entities);
    }

    public Optional<UserRolePrivilege> getRolePrivilegeById(Long id) {
        return userRolePrivilegeRepository.getByRoleId(id);
    }

    public void deleteRolePrivilege(UserRolePrivilegeRequest request) {
        userRolePrivilegeRepository.deleteRolePrivilege(
            request.getRoleId(),
            request.getPrivilegeMenuId()
        );
    }

    public List<UserRolePrivilege> update(UserRolePrivilegeRequest request) {
        userRolePrivilegeRepository.deleteByRoleId(request.getRoleId());

        List<UserRolePrivilege> entities = request.getPrivilegeMenuId().stream()
            .map(privId -> {
                UserRolePrivilege entity = new UserRolePrivilege();
                entity.setRoleId(request.getRoleId());
                entity.setPrivilegeMenuId(privId);
                return entity;
            })
            .toList();

        return userRolePrivilegeRepository.saveAll(entities);
    }
}
