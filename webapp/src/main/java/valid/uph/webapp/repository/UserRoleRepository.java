package valid.uph.webapp.repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.webapp.model.UserRole;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    @Query(value = """
        SELECT ur.role_id,
                ur.role_name
        FROM user_role ur
        """, nativeQuery = true)
    Page<UserRole> getPaged(Pageable pageable);

    @Query(value = """
                SELECT ur.role_id,
                ur.role_name
        FROM user_role ur
        WHERE ur.role_id = :roleId
        """, nativeQuery = true)
    Optional<UserRole> getByRoleId(@Param("roleId") Long roleId);

    @Query(value = """
        SELECT CASE WHEN COUNT(*) = 0
            THEN CAST(1 AS BIT)
            ELSE CAST(0 AS BIT)
        END
        FROM user_profile up
        WHERE up.role_id = :roleId
        """, nativeQuery = true)
    Boolean isSafeToDelete(@Param("roleId") Long roleId);

    @Modifying
    @Transactional
    @Query(value = """
        UPDATE user_profile up
            SET up.role_id = NULL
        WHERE up.role_id = :roleId
        """, nativeQuery = true)
    void setUserRoleNull(@Param("roleId") Long roleId);
}