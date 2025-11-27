package valid.uph.webapp.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.webapp.model.UserRolePrivilege;
import valid.uph.webapp.model.dto.projection.UserPrivilegeMenuViewProjection;

@Repository
public interface UserRolePrivilegeRepository extends JpaRepository<UserRolePrivilege, Long> {

    @Query(value = """
        SELECT ur.role_id AS roleId,
               ur.role_name AS roleName,
               up.privilege_id AS privilegeId,
               up.privilege_name AS privilegeName,
               upm.privilege_menu_id AS menuId,
               upm.privilege_menu_name AS menuName
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        """, countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT ur.role_id, up.privilege_id
            FROM epayment.dbo.user_privilege_menu upm
            JOIN epayment.dbo.user_privilege up
                 ON upm.privilege_id = up.privilege_id
            JOIN epayment.dbo.user_role_privilege urp
                 ON urp.privilege_menu_id = upm.privilege_menu_id
            JOIN epayment.dbo.user_role ur
                 ON ur.role_id = urp.role_id
            GROUP BY ur.role_id, up.privilege_id
        ) AS grouped
        """, nativeQuery = true)
    Page<UserPrivilegeMenuViewProjection> getPaged(Pageable pageable);

    @Query(value = """
        SELECT ur.role_id AS roleId,
               ur.role_name AS roleName,
               up.privilege_id AS privilegeId,
               up.privilege_name AS privilegeName,
               upm.privilege_menu_id AS menuId,
               upm.privilege_menu_name AS menuName
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        JOIN user_profile u
             ON u.role_id = ur.role_id
        WHERE u.user_id = :userId
        """, countQuery = """
            SELECT COUNT(*)
            FROM (
        SELECT ur.role_id AS roleId,
               ur.role_name AS roleName,
               up.privilege_id AS privilegeId,
               up.privilege_name AS privilegeName,
               upm.privilege_menu_id AS menuId,
               upm.privilege_menu_name AS menuName
        FROM user_privilege_menu upm
        JOIN user_privilege up
             ON upm.privilege_id = up.privilege_id
        JOIN user_role_privilege urp
             ON urp.privilege_menu_id = upm.privilege_menu_id
        JOIN user_role ur
             ON ur.role_id = urp.role_id
        JOIN user_profile u
             ON u.role_id = ur.role_id
        WHERE u.user_id = :userId
            ) AS grouped
        """, nativeQuery = true)
    Page<UserPrivilegeMenuViewProjection> getAggregate(@Param("userId") String userId,
                                                       Pageable pageable);

    @Query(value = """
                SELECT ur.role_id,
                ur.privilege_id
        FROM user_role_privilege ur
        WHERE ur.role_id = :roleId
        """, nativeQuery = true)
    Optional<UserRolePrivilege> getByRoleId(@Param("roleId") Long roleId);

    @Query(value = """
        SELECT CASE WHEN COUNT(*) > 0 THEN CAST(1 AS BIT) ELSE CAST(0 AS BIT) END
        FROM user_role_privilege urp
        JOIN user_privilege_menu upm
          ON urp.privilege_menu_id = upm.privilege_menu_id
        WHERE urp.role_id = :roleId
          AND upm.privilege_menu_name = :menu
        """, nativeQuery = true)
    Boolean hasAccess(@Param("roleId") Long roleId, @Param("menu") String menu);

    @Modifying
    @Transactional
    @Query(value = """
            DELETE FROM user_role_privilege
            WHERE role_id = :roleId
              AND privilege_menu_id IN (:privilegeIds)
        """, nativeQuery = true)
    void deleteRolePrivilege(@Param("roleId") Long roleId,
                             @Param("privilegeIds") List<Long> privilegeIds);

    @Modifying
    @Transactional
    @Query(value = """
        DELETE FROM user_role_privilege
        WHERE role_id = :roleId
        """, nativeQuery = true)
    void deleteByRoleId(@Param("roleId") Long roleId);
}