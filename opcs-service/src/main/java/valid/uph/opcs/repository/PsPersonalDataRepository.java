package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsPersonalData;

/**
 * Repository for PsPersonalData entity.
 */
@Repository
public interface PsPersonalDataRepository extends BaseRepository<PsPersonalData, String> {

    @Override
    @Query("SELECT p FROM PsPersonalData p WHERE p.emplid = :emplid")
    List<PsPersonalData> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT *
        FROM SYSADM.PS_PERSONAL_DATA
        WHERE 
            emplid = :emplid
            OR campus_id = :campusId
        FETCH FIRST 1 ROW ONLY
        """, nativeQuery = true)
    PsPersonalData findByIdentityOrCampus(
        @Param("emplid") String emplid,
        @Param("campusId") String campusId
    );
}
