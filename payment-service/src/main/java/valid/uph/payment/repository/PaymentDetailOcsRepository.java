package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.model.PaymentDetailOcs;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentDetailOcsProjection;

import java.util.List;

@Repository
public interface PaymentDetailOcsRepository extends JpaRepository<PaymentDetailOcs, String> {

    @Query(value = """
        SELECT Trx_Seq_Number AS trxSeqNumber, KD_PIUT AS kdPiut
        FROM Payment_Detail_OCS 
        WHERE Trx_Seq_Number = :trxSeqNumber
    """, nativeQuery = true)
    List<PaymentDetailOcsProjection> findByTrxSeqNumber(@Param("trxSeqNumber") String trxSeqNumber);
}
