package valid.uph.webapp.service.user;

import java.util.Collections;
import java.util.List;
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
import valid.uph.webapp.model.dto.UserPrivilegeDto;
import valid.uph.webapp.model.dto.projection.MenuGroupedViewProjection;
import valid.uph.webapp.model.request.user.UserPrivilegeMenuRequest;
import valid.uph.webapp.model.response.PrivilegeMenuResponse;
import valid.uph.webapp.repository.UserPrivilegeMenuRepository;
import valid.uph.webapp.repository.UserProfileRepository;

@Service
@RequiredArgsConstructor
public class UserPrivilegeMenuService {

    private final UserPrivilegeMenuRepository userPrivilegeMenuRepository;

    private final UserProfileRepository userProfileRepository;

    public Page<PrivilegeMenuResponse> getAllMenu(Pageable pageable) {
        Page<MenuGroupedViewProjection> pageResult = userPrivilegeMenuRepository.getPaged(pageable);

        List<PrivilegeMenuResponse> responses = pageResult.stream()
            .collect(Collectors.groupingBy(MenuGroupedViewProjection::getPrivilegeId)).entrySet()
            .stream().map(privilegeEntry -> {
                Long privilegeId = privilegeEntry.getKey();
                List<MenuGroupedViewProjection> menusForPrivilege = privilegeEntry.getValue();

                UserPrivilegeDto privilegeDto = new UserPrivilegeDto();
                privilegeDto.setPrivilegeId(privilegeId);
                privilegeDto.setPrivilegeName(privilegeEntry.getValue().get(0).getPrivilegeName());

                List<UserPrivilegeMenu> menuList = menusForPrivilege.stream().map(
                    p -> new UserPrivilegeMenu(p.getPrivilegeMenuId(), p.getPrivilegeId(),
                        p.getPrivilegeMenuName())).collect(Collectors.toList());

                privilegeDto.setMenus(menuList);

                return PrivilegeMenuResponse.builder()
                    .privilegeList(Collections.singletonList(privilegeDto)).build();
            }).collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, responses.size());
    }

    public UserPrivilegeMenu create(UserPrivilegeMenuRequest request) {
        UserPrivilegeMenu menu = new UserPrivilegeMenu();
        menu.setPrivilegeId(request.getPrivilegeId());
        menu.setPrivilegeMenuName(request.getPrivilegeMenuName());

        return userPrivilegeMenuRepository.save(menu);
    }

    public Page<PrivilegeMenuResponse> getMenyByRoleId(Pageable pageable, Long roleId) {
        Page<MenuGroupedViewProjection> pageResult =
            userPrivilegeMenuRepository.getByRoleId(pageable, roleId);

        List<PrivilegeMenuResponse> responses = pageResult.stream()
            .collect(Collectors.groupingBy(MenuGroupedViewProjection::getPrivilegeId)).entrySet()
            .stream().map(privilegeEntry -> {
                Long privilegeId = privilegeEntry.getKey();
                List<MenuGroupedViewProjection> menusForPrivilege = privilegeEntry.getValue();

                UserPrivilegeDto privilegeDto = new UserPrivilegeDto();
                privilegeDto.setPrivilegeId(privilegeId);
                privilegeDto.setPrivilegeName(privilegeEntry.getValue().get(0).getPrivilegeName());

                List<UserPrivilegeMenu> menuList = menusForPrivilege.stream().map(
                    p -> new UserPrivilegeMenu(p.getPrivilegeMenuId(), p.getPrivilegeId(),
                        p.getPrivilegeMenuName())).collect(Collectors.toList());

                privilegeDto.setMenus(menuList);

                return PrivilegeMenuResponse.builder()
                    .privilegeList(Collections.singletonList(privilegeDto)).build();
            }).collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, responses.size());
    }

    public Page<PrivilegeMenuResponse> getMenuLoggedin(Pageable pageable) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        UserProfile user = userProfileRepository.findByLoweredUserName(username).orElse(null);

        if (user == null) {
            return null;
        }

        Page<MenuGroupedViewProjection> pageResult =
            userPrivilegeMenuRepository.getByRoleId(pageable, user.getRoleId());

        List<PrivilegeMenuResponse> responses = pageResult.stream()
            .collect(Collectors.groupingBy(MenuGroupedViewProjection::getPrivilegeId)).entrySet()
            .stream().map(privilegeEntry -> {
                Long privilegeId = privilegeEntry.getKey();
                List<MenuGroupedViewProjection> menusForPrivilege = privilegeEntry.getValue();

                UserPrivilegeDto privilegeDto = new UserPrivilegeDto();
                privilegeDto.setPrivilegeId(privilegeId);
                privilegeDto.setPrivilegeName(privilegeEntry.getValue().get(0).getPrivilegeName());

                List<UserPrivilegeMenu> menuList = menusForPrivilege.stream().map(
                    p -> new UserPrivilegeMenu(p.getPrivilegeMenuId(), p.getPrivilegeId(),
                        p.getPrivilegeMenuName())).collect(Collectors.toList());

                privilegeDto.setMenus(menuList);

                return PrivilegeMenuResponse.builder()
                    .privilegeList(Collections.singletonList(privilegeDto)).build();
            }).collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, responses.size());
    }

    public UserPrivilegeMenu updateMenu(UserPrivilegeMenuRequest request) {
        return null;
    }

    public void deleteMenu(UserPrivilegeMenuRequest request) {
    }

}
