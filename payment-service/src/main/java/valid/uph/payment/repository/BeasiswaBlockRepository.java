package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.BeasiswaBlock;

/**
 * Repository for BeasiswaBlock entity.
 */
@Repository
public interface BeasiswaBlockRepository extends BaseRepository<BeasiswaBlock, String> {

    @Query("""
        SELECT b FROM BeasiswaBlock b WHERE b.studentId = :id
        """)
    List<BeasiswaBlock> findByIdentity(String id);

    @Query(value = "SELECT COUNT(*) FROM Beasiswa_Block bb " +
        "WHERE bb.Student_id = :studentId " +
        "AND GETDATE() BETWEEN bb.Block_Start_Date AND bb.Block_End_Date", nativeQuery = true)
    int findBlockForStudent(@Param("studentId") String studentId);

    @Query("SELECT bb FROM BeasiswaBlock bb " +
        "WHERE (bb.studentId = :emplidParse " +
        "OR bb.studentId = :campusId " +
        "OR bb.studentId = :emplid) " +
        "AND CURRENT_DATE BETWEEN bb.blockStartDate AND bb.blockEndDate")
    BeasiswaBlock beasiswaExist(@Param("emplidParse") String emplidParse,
                          @Param("emplid") String emplid,
                          @Param("campusId") String campusId);
}
