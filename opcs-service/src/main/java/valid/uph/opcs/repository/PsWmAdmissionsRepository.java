package valid.uph.opcs.repository;

import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.AdmissionProjection;
import valid.uph.opcs.entity.PsWmAdmissions;

/**
 * Repository for PsWmAdmissions entity.
 */
@Repository
public interface PsWmAdmissionsRepository extends BaseRepository<PsWmAdmissions, Long> {

    @Override
    @Query("SELECT p FROM PsWmAdmissions p WHERE p.id = :id")
    List<PsWmAdmissions> findByIdentity(@Param("id") Long id);

    @Query("SELECT p FROM PsWmAdmissions p WHERE p.noReg = :noReg")
    List<PsWmAdmissions> findByNoReg(@Param("noReg") String noReg);

    @Query(value = """
            SELECT 
                '900' || A.NO_REG AS studentId, 
                A.NO_REG AS noReg, 
                A.FIRST_NAME AS firstName, 
                A.MIDDLE_NAME AS middleName, 
                A.LAST_NAME AS lastName, 
                A.NO_FORM AS noForm, 
                A.INSTITUTION AS institution, 
                A.ACAD_CAREER AS acadCareer, 
                A.PAYMENT AS payment, 
                A.PAYMENT_BY AS paymentBy, 
                A.PAYMENT_DATE AS paymentDate, 
                A.AMOUNT AS amount, 
                A.BLOCK AS block, 
                A.REVERSAL_DATE AS reversalDate, 
                X.VALUE_1 AS hargaForm, 
                A.ADMIT_TERM AS admitTerm 
            FROM interface.PS_WMADMISSIONS A 
            LEFT JOIN (
                SELECT DISTINCT INSTITUTION, ACAD_CAREER, VALUE_1 
                FROM interface.PS_WMMASTERS 
                WHERE STATE = 1 
                  AND ALIAS = 'online-admission-price' 
                  AND PUBLISH_UP <= SYSDATE 
                  AND (PUBLISH_DOWN IS NULL OR PUBLISH_DOWN >= SYSDATE)
            ) X 
            ON A.INSTITUTION = X.INSTITUTION 
            AND A.ACAD_CAREER = X.ACAD_CAREER 
            WHERE A.NO_REG = :noReg 
              AND ('900' || A.NO_REG) = :studentId
        """, nativeQuery = true)
    List<AdmissionProjection> findAdmissionsByNoReg(@Param("noReg") String noReg,
                                                    @Param("studentId") String studentId);

    @Modifying
    @Transactional
    @Query(value = """
        BEGIN
            SAVEPOINT before_update;

            UPDATE interface.PS_WMADMISSIONS
            SET no_form = :noForm,
                amount = :amount,
                block = :block,
                Payment = :payment,
                PAYMENTDATE = :paymentDate,
                TRANSACTION_NO = :transactionNo
            WHERE no_reg = :noreg;

            COMMIT;
        EXCEPTION
            WHEN OTHERS THEN
                ROLLBACK TO before_update;
                RAISE;
        END;
        """, nativeQuery = true)
    void updateByNoReg(@Param("noForm") String noForm,
                       @Param("amount") BigDecimal amount,
                       @Param("block") Long block,
                       @Param("payment") Long payment,
                       @Param("paymentDate") LocalDateTime paymentDate,
                       @Param("transactionNo") String transactionNo,
                       @Param("noreg") String noreg);
    
    @Transactional
    @Modifying
    @Query(value = """
        UPDATE PS_WM_ADMISSIONS 
        SET 
            no_form = '', 
            amount = 0, 
            block = 2, 
            payment = 0, 
            payment_date = NULL, 
            reversal_date = :reversalDate, 
            transaction_no = ''
        WHERE no_reg = :noReg
    """, nativeQuery = true)
    int updateReversalByNoReg(
        @Param("noReg") String noReg,
        @Param("reversalDate") LocalDate reversalDate
    );
}
