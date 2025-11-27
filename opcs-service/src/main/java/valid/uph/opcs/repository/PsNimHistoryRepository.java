package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsNimHistory;

/**
 * Repository for PsStdntCarTerm entity.
 */
@Repository
public interface PsNimHistoryRepository extends BaseRepository<PsNimHistory, String> {

    @Override
    @Query("SELECT p FROM PsNimHistory p WHERE p.businessUnit = :businessUnit")
    List<PsNimHistory> findByIdentity(@Param("businessUnit") String businessUnit);

    @Query("SELECT p FROM PsNimHistory p " +
        "WHERE p.nbrid = :studentId " +
        "AND p.firstEmplid = p.currentEmplid " +
        "AND (SELECT COUNT(p2.currentEmplid) FROM PsNimHistory p2 " +
        "WHERE p2.campusId = (SELECT DISTINCT p3.campusId " +
        "FROM PsNimHistory p3 " +
        "WHERE p3.nbrid = :studentId " +
        "AND p3.campusId <> '') ) = 1")
    List<PsNimHistory> getByNbrId(@Param("studentId") String studentId);

    @Query("SELECT p FROM PsNimHistory p " +
        "WHERE p.campusId = :campusId " +
        "AND p.lastUpdDttm = (SELECT MAX(p2.lastUpdDttm) " +
        "FROM PsNimHistory p2 " +
        "WHERE p2.businessUnit = p.businessUnit " +
        "AND p2.campusId = :campusId)")
    List<PsNimHistory> getLatest(@Param("campusId") String campusId);

    @Query("""
                SELECT hn FROM PsNimHistory hn
                WHERE (hn.campusId = :campusId OR hn.campusId = :studentId)
                AND hn.lastUpdDttm = (
                    SELECT MAX(mhn.lastUpdDttm)
                    FROM PsNimHistory mhn
                    WHERE mhn.businessUnit = hn.businessUnit
                    AND (mhn.campusId = :campusId OR mhn.campusId = :studentId)
                )
        """)
    List<PsNimHistory> getLatestForInquiry(@Param("campusId") String campusId,
                                           @Param("studentId") String studentId);
}
