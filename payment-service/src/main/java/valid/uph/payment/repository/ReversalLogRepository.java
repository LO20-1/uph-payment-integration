package valid.uph.payment.repository;

import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.ReversalLog;

@Repository
public interface ReversalLogRepository extends BaseRepository<ReversalLog, Long> {
}
