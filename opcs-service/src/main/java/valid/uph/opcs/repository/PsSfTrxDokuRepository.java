package valid.uph.opcs.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfTrxDoku;

/**
 * Repository for PsSfTrxDoku entity.
 */
@Repository
public interface PsSfTrxDokuRepository extends BaseRepository<PsSfTrxDoku, String> {

    @Override
    @Query("SELECT distinct p FROM PsSfTrxDoku p WHERE p.transactionId = :transactionId")
    List<PsSfTrxDoku> findByIdentity(@Param("transactionId") String transactionId);

    @Query(value = """
        SELECT p.*
        FROM SYSADM.PS_U_SF_TRX_DOKU p
        WHERE transaction_id = :trxId
            AND u_session_id = :sessionId
            AND amount = :amount
            AND effseq = :effSeq
        """, nativeQuery = true)
    List<PsSfTrxDoku> findCurrentTransaction(@Param("trxId") String trxId,
                                             @Param("sessionId") String sessionId,
                                             @Param("amount") BigDecimal amount,
                                             @Param("effSeq") Long effSeq);

    @Query(value = """
        SELECT A.*
        FROM SYSADM.PS_U_SF_TRX_DOKU A
        WHERE A.TRANSACTION_ID = :trxId
        AND A.EFFDT = (
            SELECT MAX(B.EFFDT)
            FROM SYSADM.PS_U_SF_TRX_DOKU B
            WHERE B.TRANSACTION_ID = A.TRANSACTION_ID
                AND B.EFFDT <= SYSDATE
        )
        AND A.EFFSEQ = (
            SELECT MAX(C.EFFSEQ)
            FROM SYSADM.PS_U_SF_TRX_DOKU C
            WHERE C.TRANSACTION_ID = A.TRANSACTION_ID
                AND C.EFFDT = A.EFFDT
        )
        """, nativeQuery = true)
    List<PsSfTrxDoku> findCurrentMaxTransaction(@Param("trxId") String trxId);

    @Query(value = """
        SELECT A.*
            FROM SYSADM.PS_U_SF_TRX_DOKU A
        WHERE A.TRANSACTION_ID = :trxId
        AND A.effseq = :effseq
        """, nativeQuery = true)
    List<PsSfTrxDoku> findExtraAdmin(String trxId, Long effseq);

    @Query(value = """
        UPDATE SYSADM.PS_U_SF_TRX_DOKU
          SET EFFSEQ = EFFSEQ + 1,
          STATUS_LABEL = 'P',
          RESPONSE_CODE = '0000',
          RESULTMSG = 'SUCCESS',
          SCORE_1 = -1,
          VERIFY_STATUS = 'NA',
          APPROVAL_CODE = :approvalCode,
          PAYMENT_CODE = :paymentCode,
          BANK_NM = :bankNm,
          PAYMENT_DATETIME = TO_DATE('".date('Y-m-d H:i:s',strtotime(:paymentDateTime))."' , 'YYYY-MM-DD HH24:MI:SS')
        WHERE TRANSACTION_ID = :transactionId
        """, nativeQuery = true)
    void updateStatus(@Param("approvalCode") String approvalCode,
                      @Param("paymentCode") String paymentCode, @Param("bankNm") String bankNm,
                      @Param("paymentDateTime") String paymentDateTime,
                      @Param("transactionId") String transactionId);
}
