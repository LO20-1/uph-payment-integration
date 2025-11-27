package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfWpReversal;

@Repository
public interface PsSfWpReversalRepository extends BaseRepository<PsSfWpReversal, String> {

    @Override
    @Query("SELECT p FROM PsSfWpReversal p WHERE p.logId = :logId")
    List<PsSfWpReversal> findByIdentity(@Param("logId") String logId);

}
