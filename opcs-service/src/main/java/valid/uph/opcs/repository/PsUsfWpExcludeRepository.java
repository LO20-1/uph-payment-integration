package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsUSfWpExclude;

/**
 * Repository for PsUSfWpExclude entity.
 */
@Repository
public interface PsUsfWpExcludeRepository extends BaseRepository<PsUSfWpExclude, String> {

    @Override
    @Query("SELECT p FROM PsUSfWpExclude p WHERE p.emplid = :emplid")
    List<PsUSfWpExclude> findByIdentity(@Param("emplid") String emplid);

    @Query(
        "SELECT p FROM PsUSfWpExclude p " +
            "WHERE p.emplid = :studentId " +
            "OR p.emplid = :emplid " +
            "OR p.emplid = :currentEmplid")
    List<PsUSfWpExclude> getExcludeEmplid(String studentId, String emplid, String currentEmplid);
}
