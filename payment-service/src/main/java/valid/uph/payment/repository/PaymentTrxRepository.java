package valid.uph.payment.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryTimeProjection;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentFormProjection;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentTrxReversalProjection;

/**
 * Repository for PaymentTrx entity.
 */
@Repository
public interface PaymentTrxRepository extends BaseRepository<PaymentTrx, String> {

    @Query(value = """
        SELECT * FROM Payment_Trx p
        WHERE trx_Seq_Number = :id
        """, nativeQuery = true)
    List<PaymentTrx> findByIdentity(String id);

    @Query(value = "SELECT pt " +
        "FROM PAYMENT_TRX pt " +
        "WHERE (pt.STUDENT_ID = :studentId OR pt.EMPLID = :studentId) " +
        "AND pt.RESPON_CODE = '00' " +
        "AND NOT EXISTS (SELECT 1 " +
        "                FROM REVERSAL_TRX rt " +
        "                WHERE rt.TRX_SEQ_NUMBER = pt.TRX_SEQ_NUMBER)",
        nativeQuery = true)
    List<PaymentTrx> findValidTransactions(@Param("studentId") String studentId);

    @Query(value = """
        SELECT TOP 1 pt.Inquiry_id AS inquiryId, ih.scc_row_add_dttm AS sccRowAddDttm
        FROM Payment_Trx pt
        LEFT JOIN Inquiry_Header_Ocs ih
            ON pt.Inquiry_id = ih.Inquiry_id
        WHERE pt.emplid = :emplidParse
        AND pt.Respon_Code = '00'
        AND NOT EXISTS (
            SELECT 1
            FROM Reversal_Trx rt
            WHERE rt.Trx_Seq_Number = pt.Trx_Seq_Number
            AND rt.Respon_Code = '00'
        )
        ORDER BY pt.Payment_Date DESC
        """, nativeQuery = true)
    InquiryTimeProjection findLatestValidTransaction(@Param("emplidParse") String emplidParse);

    @Query(value = """
            SELECT TOP 1 1 
            FROM PAYMENT_TRX WITH (NOLOCK) 
            WHERE PAYMENT_DATE = :datetime
        """, nativeQuery = true)
    Integer findConcurentDoublePayment(
        @Param("datetime") LocalDateTime datetime
    );

    @Query(value = """
            select a.Trx_Seq_Number, a.Trx_Amount
                , b.Recap_Log_ID, a.Student_Id
                , a.Student_Type_Id, a.NO_SLIP
                , a.Payment_Date, a.Area_Code
                , a.No_Peserta, a.ID_MST_PMB2
                , a.ID_MST_PMB2_Next, a.NewNIM
                , Student_Type_Name, a.Trx_Type_ID, a.emplid
            from Payment_Trx a
                left join Payment_Validated b on a.Trx_Seq_Number=b.Trx_Seq_Number
                left join Student_Type_Master c on a.Student_Type_Id=c.Student_Type_Id
            where a.Trx_Seq_Number = :seqNum
""", nativeQuery = true)
    PaymentTrxReversalProjection getPaymentTrxReversalBySeqnum(
        @Param("seqNum") String seqNum
    );

    @Query(value = """
            SELECT TOP 1 *
            FROM payment_trx 
            WHERE
                trx_seq_number = :seqNum
                AND trx_amount = :trxAmount
                AND ca_id = :caId
                AND RESPON_CODE = '00'
        """, nativeQuery = true)
    PaymentTrx geSuccesstPaymentTrx(
        @Param("seqNum") String seqNum,
        @Param("trxAmount") BigDecimal trxAmount,
        @Param("caId") String caId
    );

    
    @Query(value = """
        SELECT 
            A.NO_SLIP as noSlip, 
            A.No_Peserta as noPeserta, 
            1 as statusValid
        FROM 
            Payment_Trx A
            LEFT JOIN Payment_Detail_Trx B 
            ON A.Trx_Seq_Number = B.Trx_Seq_Number
        WHERE 
            A.Trx_Seq_Number = :trxSeqNumber 
            AND A.Student_Id = :studentId 
            AND A.RESPON_CODE = '00'
            AND NOT EXISTS (
                SELECT TOP 1 1 
                FROM Reversal_Trx C 
                WHERE C.Trx_Seq_Number = :trxSeqNumber 
                AND C.RESPON_CODE = '00'
          )
    """, nativeQuery = true)
    PaymentFormProjection findPaymentFormDetails(
            @Param("trxSeqNumber") String trxSeqNumber, 
            @Param("studentId") String studentId
    );
}
