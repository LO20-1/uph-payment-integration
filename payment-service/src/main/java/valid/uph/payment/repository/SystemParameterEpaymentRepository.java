package valid.uph.payment.repository;

import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.payment.entity.SystemParameterEPayment;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifRequest;

public interface SystemParameterEpaymentRepository 
    extends BaseRepository<SystemParameterEPayment, String> {

    @Query("""
        SELECT s FROM SystemParameterEPayment s
        WHERE s.parameterName = :id
        """)
    List<SystemParameterEPayment> findByIdentity(String id);
    
    @Query(value = """
        SELECT CAST([Parameter_Value] AS INT) 
        FROM [System_Parameter_ePayment] 
        WHERE Parameter_Name = 'AUTO_POSTING_RETRY'
        """, nativeQuery = true)
    int getBatasRetry();

    @Query(value = """
        SELECT CAST([Parameter_Value] AS BIGINT) 
        FROM [System_Parameter_ePayment] 
        WHERE Parameter_Name = 'PAYMENT_DELAY'
        """, nativeQuery = true)
    long getPaymentDelay();

    @Query(value = """
        SELECT CAST([Parameter_Value] AS BIGINT) 
        FROM [System_Parameter_ePayment] 
        WHERE Parameter_Name = 'CHECK_HIT_STATUS_DELAY'
        """, nativeQuery = true)
    long getCheckHitStatusDelay();

    @Query(value = """
        SELECT CAST([Parameter_Value] AS BIGINT) 
        FROM [System_Parameter_ePayment] 
        WHERE Parameter_Name = 'BATAS_TIME_OUT_SYB'
        """, nativeQuery = true)
    Long getBatasTimeoutSyb();
    

    @Query(value = """
        SELECT TOP 1 time_event 
        FROM payment_log 
        WHERE 
            trx_seq_number = :#{#request.trxSeqNumber} 
            AND event_name = 'PAYMENT_INCOMING'
        """, nativeQuery = true)
    LocalDateTime getIncoingPaymentDate(
        UspPaymentEpaymentOcsModifRequest request
    );

    @Query(value ="""
        select dbo.UDF_ePayment_Payment(
            :emplidParse,
            :trxAmount,
            :sofiCode,
            :trxSeqNumber,
            :trxParseDate)
        """, nativeQuery = true)
    String executeUdfEpaymentPayment(
        @Param("emplidParse") String emplidParse,
        @Param("trxAmount") BigDecimal trxamount,
        @Param("sofiCode") String sofiCode,
        @Param("trxSeqNumber") String trxSeqNumber,
        @Param("trxParseDate") String trxParseDate
    );
    
    @Query(value = """
        SELECT Parameter_Value AS runningNumberForm 
        FROM System_Parameter_ePayment 
        WHERE Parameter_Name = 'RUNNING_NUMBER_FORM'
    """, nativeQuery = true)
    String findRunningNumberForm();

    @Transactional
    @Modifying
    @Query(value = """
        UPDATE System_Parameter_ePayment s 
        SET s.parameterValue = s.parameterValue - 1
        WHERE s.parameterName = 'RUNNING_NUMBER_FORM'
    """, nativeQuery = true)
    int decrementRunningNumber();

    @Query(value = """
        SELECT CAST([Parameter_Value] AS BIGINT) 
        FROM [System_Parameter_ePayment] 
        WHERE Parameter_Name = 'CHECK_HIT_STATUS_DELAY'
        """, nativeQuery = true)
    long getHitCheckStatusDelay();
}