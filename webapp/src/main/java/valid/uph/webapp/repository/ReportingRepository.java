package valid.uph.webapp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.UphAreaMaster;
import valid.uph.webapp.model.dto.projection.ElapsedTransactionProjection;
import valid.uph.webapp.model.dto.projection.EpaymentTransactionGlProjection;
import valid.uph.webapp.model.dto.projection.EpaymentTransactionProjection;
import valid.uph.webapp.model.dto.projection.InquiryTransactionProjection;
import valid.uph.webapp.model.dto.projection.PaymentDelayTransactionProjection;
import valid.uph.webapp.model.dto.projection.PaymentTransactionProjection;
import valid.uph.webapp.model.dto.projection.ReversalTransactionProjection;
import valid.uph.webapp.model.dto.projection.SearchByStudentProjection;
import valid.uph.webapp.model.dto.projection.StatusTransactionProjection;
import valid.uph.webapp.model.dto.projection.TransactionDelayProjection;
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsProjection;
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsSummaryProjection;
import valid.uph.webapp.model.request.ElapsedTransactionFilterRequest;
import valid.uph.webapp.model.request.EpaymentTransactionFilterRequest;
import valid.uph.webapp.model.request.InquiryFilterRequest;
import valid.uph.webapp.model.request.PaymentFilterRequest;
import valid.uph.webapp.model.request.SearchByStudentFilterRequest;
import valid.uph.webapp.model.request.StatusTransactionFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsSummaryFilterRequest;

@Repository
public interface ReportingRepository extends JpaRepository<UphAreaMaster, String>{
    
    // transaksi epayment
    @Query(value = """
        EXECUTE usp_View_Trx :#{#request.tglAwal}, :#{#request.tglAkhir}, :#{#request.caId}
    """, nativeQuery = true)
    List<EpaymentTransactionProjection> getEpaymentTransaction(
        @Param("request") EpaymentTransactionFilterRequest request);

    // transaksi epayment gl
    @Query(value = """
        EXECUTE usp_View_Trx_GL :#{#request.tglAwal}, :#{#request.tglAkhir}, :#{#request.caId}
    """, nativeQuery = true)
    List<EpaymentTransactionGlProjection> getEpaymentTransactionGl(
        @Param("request") EpaymentTransactionFilterRequest request);

    // data by status view status trx
    @Query(value = """
        EXECUTE usp_view_Trx_ePayment :#{#request.tglAwal}, :#{#request.tglAkhir}, :#{#request.jenisStatusTransaction}
    """, nativeQuery = true)
    List<StatusTransactionProjection> getStatusTransaction(
        @Param("request") StatusTransactionFilterRequest request);

    // search by student
    @Query(value = """
        EXECUTE usp_Search_Trx_ePayment :#{#request.studentId}
    """, nativeQuery = true)
    List<SearchByStudentProjection> getStudentTransaction(
        @Param("request") SearchByStudentFilterRequest request);

    // waktu,elapsed transaction
    @Query(value = """
        EXECUTE usp_view_Elapsed_Trx_ePayment :#{#request.tglAwal}, :#{#request.tglAkhir}
    """, nativeQuery = true)
    List<ElapsedTransactionProjection> getElapsedTransaction(
        @Param("request") ElapsedTransactionFilterRequest  request);

    // transaksi epayment delay
    @Query(value = """
        EXECUTE usp_View_Trx_Delay :#{#request.tglAwal}, :#{#request.tglAkhir}, :#{#request.caId}
    """, nativeQuery = true)
    List<TransactionDelayProjection> getEpaymentTransactionDelay(
        @Param("request") EpaymentTransactionFilterRequest request);

    // payment in opcs
    @Query(value = """
        EXECUTE usp_report_epayment_opcs :#{#request.tglAwal}, :#{#request.tglAkhir}
    """, nativeQuery = true)
    List<TransactionPaymentOpcsProjection> getTransactionPaymentOpcs(
        @Param("request") TransactionPaymentOpcsFilterRequest  request);

    // // payment in opcs sumarry
    @Query(value = """
        EXECUTE usp_report_payment_OPCS_Summary :#{#request.tglAwal}, :#{#request.tglAkhir}, :#{#request.bu}
    """, nativeQuery = true)
    List<TransactionPaymentOpcsSummaryProjection> getTransactionPaymentOpcsSumarry( //update projection
        @Param("request") TransactionPaymentOpcsSummaryFilterRequest request);

     @Query(
        value = """
            SELECT 
                a.Trx_Seq_Number as trxSeqNumber,
                b.student_id as studentId,
                b.Payment_date as paymentDate,
                b.Trx_amount as trxAmount,
                a.Original_Respon_Code as rcOriginal,
                a.Last_Action as lastAction,
                a.Last_Payment_Batch_Process_Log_Id as lastActionId,
                a.Last_Respon_Code as lastRc,
                a.Number_Retry_Posting as retryPosting
            FROM Payment_Batch_Trx a
            LEFT JOIN payment_trx b ON a.Trx_Seq_Number = b.Trx_Seq_Number
            ORDER BY b.Payment_date DESC
            """,
        countQuery = """
            SELECT COUNT(*) 
            FROM Payment_Batch_Trx a
            LEFT JOIN payment_trx b ON a.Trx_Seq_Number = b.Trx_Seq_Number
            """,
        nativeQuery = true
    )
    Page<PaymentDelayTransactionProjection> findPagedPaymentDelayTransactions(Pageable pageable);

    @Query(
        value = """
            SELECT 
                a.Trx_Seq_Number as trxSeqNumber,
                b.student_id as studentId,
                b.Payment_date as paymentDate,
                b.Trx_amount as trxAmount,
                a.Original_Respon_Code as rcOriginal,
                a.Last_Action as lastAction,
                a.Last_Payment_Batch_Process_Log_Id as lastActionId,
                a.Last_Respon_Code as lastRc,
                a.Number_Retry_Posting as retryPosting
            FROM Payment_Batch_Trx a
            LEFT JOIN payment_trx b ON a.Trx_Seq_Number = b.Trx_Seq_Number
            WHERE 
                (:#{#request.studentId} IS NULL OR b.student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.trxSeqNumber} IS NULL OR a.Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR b.Payment_date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR b.Payment_date <= :#{#request.paymentDateTo})
            ORDER BY b.Payment_date DESC
            """,
        countQuery = """
            SELECT COUNT(*) 
            FROM Payment_Batch_Trx a
            LEFT JOIN payment_trx b ON a.Trx_Seq_Number = b.Trx_Seq_Number
            WHERE 
                (:#{#request.studentId} IS NULL OR b.student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.trxSeqNumber} IS NULL OR a.Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR b.Payment_date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR b.Payment_date <= :#{#request.paymentDateTo})
            """,
        nativeQuery = true
    )
    Page<PaymentDelayTransactionProjection> findPagedPaymentDelayTransactions(@Param("request") PaymentFilterRequest request, Pageable pageable);

    @Query(
        value = """
            SELECT 
                Respon_Code as responCode,
                CA_ID as caId,
                Channel_Code as channelCode,
                Student_Id as studentId,
                CAST(Trx_Amount AS NUMERIC(15, 2)) as trxAmount,
                Inquiry_Date as inquiryDate
            FROM Inquiry_Trx
            WHERE Student_Id NOT IN ('1305004141', '900201508000020')
            ORDER BY Inquiry_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM Inquiry_Trx
            WHERE Student_Id NOT IN ('1305004141', '900201508000020')
            """,
        nativeQuery = true
    )
    Page<InquiryTransactionProjection> findPagedInquiryTransactions(Pageable pageable);

    @Query(
        value = """
            SELECT 
                Respon_Code as responCode,
                CA_ID as caId,
                Channel_Code as channelCode,
                Student_Id as studentId,
                CAST(Trx_Amount AS NUMERIC(15, 2)) as trxAmount,
                Inquiry_Date as inquiryDate
            FROM Inquiry_Trx
            WHERE Student_Id NOT IN ('1305004141', '900201508000020')
                AND (:#{#request.studentId} IS NULL OR student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Inquiry_Date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Inquiry_Date <= :#{#request.paymentDateTo})
            ORDER BY Inquiry_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM Inquiry_Trx
            WHERE Student_Id NOT IN ('1305004141', '900201508000020')
                AND (:#{#request.studentId} IS NULL OR student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Inquiry_Date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Inquiry_Date <= :#{#request.paymentDateTo})
            """,
        nativeQuery = true
    )
    Page<InquiryTransactionProjection> findPagedInquiryTransactions(InquiryFilterRequest request, Pageable pageable);

    @Query(
        value = """
            SELECT Respon_Code as responCode,
                   Trx_Seq_Number as trxSeqNumber,
                   Reversal_Date as reversalDate
            FROM (
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_fail_Trx
            ) x
            ORDER BY Reversal_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*) FROM (
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_fail_Trx
            ) x
            """,
        nativeQuery = true
    )
    Page<ReversalTransactionProjection> findPagedReversals(Pageable pageable);

    @Query(
        value = """
            SELECT Respon_Code as responCode,
                   Trx_Seq_Number as trxSeqNumber,
                   Reversal_Date as reversalDate
            FROM (
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_fail_Trx
            ) x
            WHERE 
                (:#{#request.trxSeqNumber} IS NULL OR Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Reversal_Date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Reversal_Date <= :#{#request.paymentDateTo})
            ORDER BY Reversal_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*) FROM (
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, Reversal_Date FROM Reversal_fail_Trx
            ) x
            WHERE
                (:#{#request.trxSeqNumber} IS NULL OR Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Reversal_Date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Reversal_Date <= :#{#request.paymentDateTo})
            """,
        nativeQuery = true
    )
    Page<ReversalTransactionProjection> findPagedReversals(@Param("request") PaymentFilterRequest request, Pageable pageable);
    
    @Query(
        value = """
            SELECT Respon_Code as responCode,
                   Trx_Seq_Number as trxSeqNumber,
                   CA_ID as caId,
                   Channel_Code as channelCode,
                   Student_Id as studentId,
                   CAST(Trx_Amount AS numeric(15,2)) as trxAmount,
                   Payment_Date as paymentDate
            FROM (
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_fail_Trx
            ) x
            ORDER BY Payment_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*) FROM (
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_fail_Trx
            ) x
            """,
        nativeQuery = true
    )
    Page<PaymentTransactionProjection> findPagedPayments(Pageable pageable);

    @Query(
        value = """
            SELECT Respon_Code as responCode,
                   Trx_Seq_Number as trxSeqNumber,
                   CA_ID as caId,
                   Channel_Code as channelCode,
                   Student_Id as studentId,
                   CAST(Trx_Amount AS numeric(15,2)) as trxAmount,
                   Payment_Date as paymentDate
            FROM (
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_fail_Trx
            ) x
            WHERE
                (:#{#request.studentId} IS NULL OR student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.trxSeqNumber} IS NULL OR Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Payment_date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Payment_date <= :#{#request.paymentDateTo})
            ORDER BY Payment_Date DESC
            """,
        countQuery = """
            SELECT COUNT(*) FROM (
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_Trx
                UNION
                SELECT Respon_Code, Trx_Seq_Number, CA_ID, Channel_Code, Student_Id, Trx_Amount, Payment_Date
                FROM Payment_fail_Trx
            ) x
            WHERE
                (:#{#request.studentId} IS NULL OR student_id LIKE CONCAT('%',:#{#request.studentId},'%'))
                AND (:#{#request.trxSeqNumber} IS NULL OR Trx_Seq_Number LIKE CONCAT('%',:#{#request.trxSeqNumber},'%'))
                AND (:#{#request.paymentDateFrom} IS NULL OR Payment_date >= :#{#request.paymentDateFrom})
                AND (:#{#request.paymentDateTo} IS NULL OR Payment_date <= :#{#request.paymentDateTo})
            """,
        nativeQuery = true
    )
    Page<PaymentTransactionProjection> findPagedPayments(@Param("request") PaymentFilterRequest request, Pageable pageable);
}
