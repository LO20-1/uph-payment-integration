package valid.uph.webapp.repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.UserPrivilege;

@Repository
public interface UserPrivilegeRepository extends JpaRepository<UserPrivilege, Long> {

    @Query(value = """
        SELECT ur.privilege_id,
                ur.privilege_name
        FROM user_privilege ur
        """, nativeQuery = true)
    Page<UserPrivilege> getPaged(Pageable pageable);

    @Query(value = """
                SELECT ur.privilege_id,
                ur.privilege_name
        FROM user_privilege ur
        WHERE ur.privilege_id = :privilegeId
        """, nativeQuery = true)
    Optional<UserPrivilege> getByPrivilegeId(@Param("privilegeId") Long privilegeId);
}
