package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.opcs.entity.PsSfWebPayLog;

/**
 * Repository for PsWebPayLog entity.
 */
@Repository
public interface PsWebPayLogRepository extends BaseRepository<PsSfWebPayLog, String> {

    @Override
    @Query("SELECT distinct p FROM PsSfWebPayLog p WHERE p.logId = :logId")
    List<PsSfWebPayLog> findByIdentity(@Param("logId") String logId);

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO SYSADM.PS_U_SF_WEBPAY_LOG (
            LOG_ID, CA_ID, EMPLID, TRANSACTION_ID, MSG_EVENT_DATA, RESPONSE_CODE, URL, DATETIME_CREATED
        ) VALUES (
            SYSADM.LOG_SEQ.NEXTVAL, :caid, :studentid, :transidmerchant, :eventname, :responsecode, :url, CURRENT_TIMESTAMP
        )
        """, nativeQuery = true)
    void insert(
        @Param("caid") String caid,
        @Param("studentid") String studentid,
        @Param("transidmerchant") String transidmerchant,
        @Param("eventname") String eventname,
        @Param("responsecode") String responsecode,
        @Param("url") String url
    );

    @Modifying
    @Transactional
    @Query(value = """
        UPDATE SYSADM.PS_U_SF_WEBPAY_LOG
            SET MSG_EVENT_DATA = 'Stored Procedure Payment - OPCS - M',
            RESPONSE_CODE = '00',
            DATETIME_CREATED = CURRENT_TIMESTAMP
        WHERE TRANSACTION_ID = :trxId
        """, nativeQuery = true)
    void updateStatus(@Param("trxId") String trxId);

    @Query(value = """
        SELECT *
            FROM SYSADM.PS_U_SF_WEBPAY_LOG
           WHERE CA_ID = :caid
             AND EMPLID = :stdntid
             AND TRANSACTION_ID = :trxid
             AND MSG_EVENT_DATA = :eventmsg
             """, nativeQuery = true)
    List<PsSfWebPayLog> findRedirectLog(@Param("caid") String caId,
                                        @Param("stdntid") String studentId,
                                        @Param("trxid") String trxId,
                                        @Param("eventmsg") String eventMsg);
}
