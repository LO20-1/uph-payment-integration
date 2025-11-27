package valid.uph.payment.repository;

import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.ReversalLogByUser;

@Repository
public interface ReversalLogByUserRepository extends BaseRepository<ReversalLogByUser, String> {
    
}
