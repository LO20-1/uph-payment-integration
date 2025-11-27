package valid.uph.payment.repository;

import org.springframework.stereotype.Repository;

import valid.uph.payment.entity.ReversalTrx;

@Repository
public interface ReversalTrxRepository extends BaseRepository<ReversalTrx, String> {
    
}
