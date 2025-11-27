package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PaymentFormData;

@Repository
public interface PaymentFormDataRepository extends BaseRepository<PaymentFormData, String> {

    @Query(value = """
            SELECT '900' || A.NO_REG AS STUDENT_ID, A.NO_REG, A.FIRST_NAME, A.MIDDLE_NAME, A.LAST_NAME, A.NO_FORM, A.INSTITUTION, A.ACAD_CAREER, A.PAYMENT,
                   A.PAYMENT_BY, A.PAYMENTDATE, A.AMOUNT, A.BLOCK, A.REVERSALDATE, X.VALUE_1, Y.PREFIX_FORM, Y.RESET_CTR_FLAG,
                   Y.LAST_CTR_NUMBER, Y.LAST_CTR_RST_DT, Y.BEGIN_EFF_DT, Y.END_EFF_DT, FU.FORM_UNUSED, FU.FORM_UNUSED_ID,
                   Y.ID, A.ADMIT_TERM, A.THN_AKADEMIK
            FROM interface.PS_WMADMISSIONS A
            LEFT JOIN (
                SELECT DISTINCT INSTITUTION, ACAD_CAREER, VALUE_1
                FROM interface.PS_WMMASTERS
                WHERE STATE=1 AND ALIAS='online-admission-price' AND PUBLISH_UP <= SYSDATE
                  AND (PUBLISH_DOWN IS NULL OR PUBLISH_DOWN >= SYSDATE)
            ) X ON A.INSTITUTION=X.INSTITUTION AND A.ACAD_CAREER=X.ACAD_CAREER
            LEFT JOIN (
                SELECT DISTINCT INSTITUTION, ACAD_CAREER, PREFIX_FORM, RESET_CTR_FLAG, LAST_CTR_NUMBER, LAST_CTR_RST_DT, 
                       BEGIN_EFF_DT, END_EFF_DT, ID
                FROM interface.PS_WMFORMSEQUENCE
                WHERE MEDIA_TYPE=2 AND TRUNC(SYSDATE) BETWEEN BEGIN_EFF_DT AND END_EFF_DT
                  AND THN_AKADEMIK=(SELECT CASE WHEN WH.THN_AKADEMIK IS NULL OR WH.THN_AKADEMIK=''
                                                 THEN CONCAT('20', SUBSTR(WH.ADMIT_TERM, 2, 2))
                                                 ELSE WH.THN_AKADEMIK END AS THN_AKADEMIK
                                     FROM interface.PS_WMADMISSIONS WH
                                     WHERE WH.NO_REG = :noReg)
            ) Y ON A.INSTITUTION=Y.INSTITUTION AND A.ACAD_CAREER=Y.ACAD_CAREER
            LEFT JOIN (
                SELECT X.INSTITUTION, X.MEDIA_TYPE, X.ACAD_CAREER, FA.last_val AS FORM_UNUSED, FA.id AS FORM_UNUSED_ID
                FROM (
                    SELECT id, last_val, created, ROW_NUMBER() OVER (ORDER BY CREATED DESC) AS rownumber
                    FROM interface.PS_WMFORMSEQUENCE_FAILED
                ) FA
                LEFT JOIN interface.PS_WMFORMSEQUENCE X ON FA.ID=X.ID
                WHERE FA.rownumber=1 AND X.media_type=2
                  AND TRUNC(SYSDATE) BETWEEN BEGIN_EFF_DT AND END_EFF_DT
            ) FU ON A.INSTITUTION=FU.INSTITUTION AND A.ACAD_CAREER=FU.ACAD_CAREER
            WHERE A.NO_REG = :noReg
        """, nativeQuery = true)
    List<PaymentFormData> findPaymentFormDataByNoReg(@Param("noReg") String noReg);

    @Query(value = """
        SELECT '900' || A.NO_REG AS STUDENT_ID, A.NO_REG, A.FIRST_NAME, A.MIDDLE_NAME, A.LAST_NAME, A.NO_FORM, A.INSTITUTION, A.ACAD_CAREER,
               A.PAYMENT, A.PAYMENT_BY, A.PAYMENTDATE, A.AMOUNT, A.BLOCK, A.REVERSALDATE, X.VALUE_1
        FROM interface.PS_WMADMISSIONS A
        LEFT JOIN (
            SELECT DISTINCT INSTITUTION, ACAD_CAREER, VALUE_1
            FROM interface.PS_WMMASTERS
            WHERE STATE=1 AND ALIAS='online-admission-price'
              AND PUBLISH_UP <= SYSDATE AND (PUBLISH_DOWN IS NULL OR PUBLISH_DOWN >= SYSDATE)
        ) X ON A.INSTITUTION=X.INSTITUTION AND A.ACAD_CAREER=X.ACAD_CAREER
        WHERE A.NO_REG = :noReg
        """, nativeQuery = true)
    List<PaymentFormData> findBasicPaymentFormDataByNoReg(@Param("noReg") String noReg);

    @Override
    List<PaymentFormData> findByIdentity(@Param("noReg") String noReg);
}
