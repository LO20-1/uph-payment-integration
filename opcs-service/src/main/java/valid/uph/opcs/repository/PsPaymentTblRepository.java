package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsPaymentTbl;
import valid.uph.opcs.model.dto.PsPaymentTblPaymentDto;

/**
 * Repository for PsSfEpayInqry entity.
 */
@Repository
public interface PsPaymentTblRepository extends BaseRepository<PsPaymentTbl, Long> {

    @Override
    @Query("SELECT p FROM PsPaymentTbl p WHERE p.paymentIdNbr = :paymentIdNbr")
    List<PsPaymentTbl> findByIdentity(@Param("paymentIdNbr") Long paymentIdNbr);

    @Query(value = """
        select 
            emplid,
            ref1_descr,
            payment_amt
        from sysadm.PS_payment_tbl 
        where 
            ref1_descr = :trxSeqNum 
            AND payment_amt > 0
        """, nativeQuery = true)
    List<PsPaymentTblPaymentDto> findByRef1andPaymentAmount(
        @Param("trxSeqNum") String trxSeqNum
    );

    @Query(value = """
        SELECT p.*
            FROM SYSADM.PS_PAYMENT_TBL p
        WHERE p.REF1_DESCR = :trxId
        """, nativeQuery = true)
    List<PsPaymentTbl> findByRef1(@Param("trxId") String trxId);
}
