package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import valid.uph.payment.entity.PaymentLog;

public interface PaymentLogRepository extends BaseRepository<PaymentLog, Long> {

    @Query("""
        SELECT p FROM PaymentLog p WHERE p.paymentLogId = :id
        """)
    List<PaymentLog> findByIdentity(Long id);
}
