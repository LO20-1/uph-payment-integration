package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsItemTypeTbl;

/**
 * Repository for PsStdntCarTerm entity.
 */
@Repository
public interface PsItemTypeTblRepository extends BaseRepository<PsItemTypeTbl, String> {

    @Override
    @Query("SELECT p FROM PsItemTypeTbl p WHERE p.setId = :setId")
    List<PsItemTypeTbl> findByIdentity(@Param("setId") String setId);
}
