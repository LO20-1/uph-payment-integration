package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.CAFee;

/**
 * Repository for CaFee entity.
 */
@Repository
public interface CaFeeRepository extends BaseRepository<CAFee, String> {

    @Query("""
        SELECT c FROM CAFee c WHERE c.caId = :id
        """)
    List<CAFee> findByIdentity(String id);

    @Query("""
        SELECT cf FROM CAFee cf
        WHERE cf.caId = :caId
        AND CURRENT_DATE BETWEEN cf.beginEffectiveDate AND cf.endEffectiveDate
        """)
    List<CAFee> findByCaId(@Param("caId") String caId);
}
