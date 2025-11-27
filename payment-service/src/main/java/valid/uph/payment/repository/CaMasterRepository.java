package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.CaMaster;
import valid.uph.payment.entity.CaMasterId;

/**
 * Repository for CaMaster entity.
 */
@Repository
public interface CaMasterRepository extends BaseRepository<CaMaster, CaMasterId> {

    @Query("SELECT c FROM CaMaster c WHERE c.caId = :caId")
    List<CaMaster> findByIdentity(@Param("caId") String caId);
}
