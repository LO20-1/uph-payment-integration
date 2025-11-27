package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.payment.entity.PaymentFailTrx;

public interface PaymentFailTrxRepository extends BaseRepository<PaymentFailTrx, String> {

    @Query("""
        SELECT p FROM PaymentFailTrx p WHERE p.trxSeqNumber = :id
        """)
    List<PaymentFailTrx> findByIdentity(String id);

    @Query(value = """
        SELECT TOP 1 * FROM Payment_Fail_Trx p WITH(NOLOCK)
        WHERE p.Trx_Seq_Number = :trxSeqNumber
        """, nativeQuery = true)
    PaymentFailTrx checkFailedPayment(@Param("trxSeqNumber") String trxSeqNumber);
}
