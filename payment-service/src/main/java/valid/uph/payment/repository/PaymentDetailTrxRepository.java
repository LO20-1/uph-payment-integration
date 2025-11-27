package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import valid.uph.payment.entity.PaymentDetailTrx;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentDetailOcsProjection;

public interface PaymentDetailTrxRepository extends BaseRepository<PaymentDetailTrx, String> {

    @Query("""
        SELECT p FROM PaymentDetailTrx p WHERE p.trxSeqNumber = :id
        """)
    List<PaymentDetailTrx> findByIdentity(String id);

    @Query(value = """
        SELECT Trx_Seq_Number AS trxSeqNumber, KD_PIUT AS kdPiut
        FROM Payment_Detail_Trx
        WHERE Trx_Seq_Number = :trxSeqNumber
    """, nativeQuery = true)
    List<PaymentDetailOcsProjection> findByTrxSeqNumber(@Param("trxSeqNumber") String trxSeqNumber);
}
