package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsWmMasters;

/**
 * Repository for PsWmMasters entity.
 */
@Repository
public interface PsWmMastersRepository extends BaseRepository<PsWmMasters, Long> {

    @Override
    @Query("SELECT p FROM PsWmMasters p WHERE p.id = :id")
    List<PsWmMasters> findByIdentity(@Param("id") Long id);
}
