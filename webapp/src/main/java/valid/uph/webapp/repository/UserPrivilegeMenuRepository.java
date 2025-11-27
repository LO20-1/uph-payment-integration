package valid.uph.webapp.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.webapp.model.UserPrivilegeMenu;
import valid.uph.webapp.model.dto.projection.MenuGroupedViewProjection;

public interface UserPrivilegeMenuRepository extends JpaRepository<UserPrivilegeMenu, Long> {

    @Query(value = """
        SELECT DISTINCT
               up.privilege_id AS privilegeId,
               up.privilege_name AS privilegeName,
               upm.privilege_menu_id AS privilegeMenuId,
               upm.privilege_menu_name AS privilegeMenuName
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id  = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        ORDER BY up.privilege_id
        """, countQuery = """
        SELECT COUNT(*) FROM (
            SELECT DISTINCT up.privilege_id
            FROM user_privilege_menu upm
            JOIN user_privilege up
                 ON upm.privilege_id = up.privilege_id
            JOIN user_role_privilege urp
                 ON urp.privilege_menu_id  = upm.privilege_menu_id
            JOIN user_role ur
                 ON ur.role_id = urp.role_id
        ) AS count_alias
        """, nativeQuery = true)
    Page<MenuGroupedViewProjection> getPaged(Pageable pageable);

    @Query(value = """
        SELECT DISTINCT
            up.privilege_id AS privilegeId,
            up.privilege_name AS privilegeName,
            upm.privilege_menu_id AS privilegeMenuId,
            upm.privilege_menu_name AS privilegeMenuName
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id  = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        WHERE ur.role_id = :roleId
        ORDER BY up.privilege_id
        """, countQuery = """
        SELECT COUNT(DISTINCT up.privilege_id)
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id  = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        WHERE ur.role_id = :roleId
        """, nativeQuery = true)
    Page<MenuGroupedViewProjection> getByRoleId(Pageable pageable, @Param("roleId") Long roleId);


    @Query(value = """
                     SELECT up.privilege_id AS privilegeId,
                     up.privilege_name AS privilegeName,
                     upm.privilege_menu_id AS privilegeMenuId,
                     upm.privilege_menu_name AS privilegeMenuName
        FROM epayment.dbo.user_privilege_menu upm
        JOIN epayment.dbo.user_privilege up
                ON upm.privilege_id = up.privilege_id
        JOIN epayment.dbo.user_role_privilege urp
        		ON urp.privilege_menu_id  = upm.privilege_menu_id
        JOIN epayment.dbo.user_role ur
        		ON ur.role_id = urp.role_id
            WHERE ur.role_id = :roleId
        """, nativeQuery = true)
    List<MenuGroupedViewProjection> getMenuGrouped(@Param("roleId") Long roleId);
}