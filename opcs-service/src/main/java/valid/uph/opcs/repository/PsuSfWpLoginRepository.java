package valid.uph.opcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import valid.uph.opcs.entity.PsuSfWpLogin;

public interface PsuSfWpLoginRepository extends JpaRepository<PsuSfWpLogin, String> {
    @Modifying
    @Query(value = """
        UPDATE ps_u_sf_wp_login SET 
            LOGIPADDRESS = :ipaddress, 
            U_SESSION_ID = :sessionid, 
            U_LOGIN_STATUS = :loginstatus, 
            DATETIME_UPDATED = CURRENT_TIMESTAMP
        WHERE EMPLID = :emplid
    """, nativeQuery = true)
    int updateLoginInfo(
        @Param("ipaddress") String ipaddress,
        @Param("sessionid") String sessionid,
        @Param("loginstatus") String loginstatus,
        @Param("emplid") String emplid
    );
}
