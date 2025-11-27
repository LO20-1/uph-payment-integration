package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import valid.uph.payment.entity.LastPayment;

/**
 * Repository for LastPayment entity.
 */
@Repository
public interface LastPaymentRepository extends JpaRepository<LastPayment, String> {

    @Query(value = """
        SELECT TOP 1 * 
        FROM Last_Payment WITH (NOLOCK)
        """, nativeQuery = true)
    LastPayment getLatestPayment();

    @Transactional
    @Modifying
    @Query(value = """
        update Last_Payment 
        set LAST_PAYMENT_DATE=GETDATE()
        WHERE Last_Trx_Seq_Number= :#{#lastPayment.lastTrxSeqNumber}
        """, nativeQuery = true)
    void updateDateBySeqNum(LastPayment lastPayment);
}

