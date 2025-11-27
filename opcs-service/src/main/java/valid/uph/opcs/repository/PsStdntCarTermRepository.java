package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsStdntCarTerm;

/**
 * Repository for PsStdntCarTerm entity.
 */
@Repository
public interface PsStdntCarTermRepository extends BaseRepository<PsStdntCarTerm, String> {

    @Override
    @Query("SELECT p FROM PsStdntCarTerm p WHERE p.emplid = :emplid")
    List<PsStdntCarTerm> findByIdentity(@Param("emplid") String emplid);
}
