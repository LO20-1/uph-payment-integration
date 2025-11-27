package valid.uph.payment.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import valid.uph.payment.entity.PaymentBatchTrx;

/**
 * Repository for PaymentBatch entity.
 */
@Repository
public interface PaymentBatchRepository extends BaseRepository<PaymentBatchTrx, String> {

    @Query("""
        SELECT p FROM PaymentBatchTrx p WHERE p.trxSeqNumber = :id
        """)
    List<PaymentBatchTrx> findByIdentity(String id);

    @Query("""
            SELECT pb 
            FROM PaymentBatchTrx pb
            JOIN PaymentTrx pt 
            ON pb.trxSeqNumber = pt.trxSeqNumber
            WHERE pt.studentId = :studentId 
            AND pb.lastResponCode NOT IN ('00', 'CAN')
        """)
    List<PaymentBatchTrx> getUnpostedPaymentBatch(@Param("studentId") String studentId);

    @Query(value = """
        SELECT ISNULL(max(EVENT_TIME),DATEADD(HOUR, -1, GETDATE())) 
        FROM Payment_Batch_Process_Log WITH (NOLOCK)
        """, nativeQuery = true)
    LocalDateTime getMaxEventTime();

    @Query(value = """
            SELECT top 1 Last_Respon_Code 
            FROM Payment_Batch_Trx WITH (NOLOCK) 
            WHERE Trx_Seq_Number = :seqNum  
        """, nativeQuery = true)
    String getLastRespondCodeBySeqnum(@Param("seqNum") String seqNum);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Payment_Batch_Trx 
            SET
                last_action = :action,
                last_payment_batch_process_log_id = 
                    (SELECT COALESCE(MAX(last_payment_batch_process_log_id), 0) + 1 FROM Payment_Batch_Trx),
                last_respon_code = :rc,
                number_retry_posting = :retry 
            WHERE 
                Trx_Seq_Number = :seqNum 
        """, nativeQuery = true)
    void updateLogBySeqnum(
        @Param("seqNum") String seqNum,
        @Param("action") String action,
        @Param("rc") String rc,
        @Param("retry") int retry 
    );
}
