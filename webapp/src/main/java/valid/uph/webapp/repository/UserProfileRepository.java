package valid.uph.webapp.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.model.dto.projection.UserProfileViewProjection;
import valid.uph.webapp.model.dto.projection.UserProfileViewSafeProjection;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, UUID> {

    @Query(value = """
        SELECT 
                    up.user_id AS userId,
                    up.user_name AS username,
                    up.lowered_user_name AS loweredUserName,
                    ur.role_name AS roles,
                    up.email,
                    up.password,
                    up.password_question AS passwordQuestion,
                    up.password_answer AS passwordAnswer,
                    up.joined_date AS joinedDate,
                    up.last_update AS lastUpdate
                FROM user_profile up
                JOIN user_role ur
                ON up.role_id = ur.role_id
                WHERE up.lowered_user_name = :loweredUserName""", nativeQuery = true)
    Optional<UserProfileViewProjection> findByLoweredUserNameCustom(String loweredUserName);

    Optional<UserProfile> findByLoweredUserName(String loweredUserName);

    Optional<UserProfile> findByLoweredEmail(String loweredEmail);

    boolean existsByLoweredUserName(String loweredUserName);

    boolean existsByLoweredEmail(String loweredEmail);

    @Query(value = """
        SELECT 
             up.user_id AS userId,
             up.user_name AS username,
             up.lowered_user_name AS loweredUserName,
             up.role_id AS roleId,
             ur.role_name AS roles,
             up.email,
             up.password_question AS passwordQuestion,
             up.joined_date AS joinedDate,
             up.last_update AS lastUpdate
         FROM user_profile up
         LEFT JOIN user_role ur
             ON up.role_id = ur.role_id
         WHERE up.user_id = :userId
        """, nativeQuery = true)
    Optional<UserProfileViewSafeProjection> findByUserId(@Param("userId") UUID userId);

    @Query(value = """
        SELECT 
            up.user_id AS userId,
            up.user_name AS username,
            up.lowered_user_name AS loweredUserName,
            up.role_id AS roleId,
            ur.role_name AS roles,
            up.email,
            up.joined_date AS joinedDate,
            up.last_update AS lastUpdate
        FROM user_profile up
        LEFT JOIN user_role ur
            ON up.role_id = ur.role_id
        """,
        countQuery = """
            SELECT COUNT(*)
            FROM user_profile up
            """,
        nativeQuery = true)
    Page<UserProfileViewSafeProjection> getPaged(Pageable pageable);

    boolean existsByUserNameOrEmail(String userName, String email);
}
