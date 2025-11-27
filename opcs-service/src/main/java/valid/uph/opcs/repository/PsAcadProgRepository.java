package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.PsAcadProg;

/**
 * Repository for PsStdntCarTerm entity.
 */
@Repository
public interface PsAcadProgRepository extends BaseRepository<PsAcadProg, String> {

    @Override
    @Query("SELECT p FROM PsAcadProg p WHERE p.emplid = :emplid")
    List<PsAcadProg> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT DISTINCT p.emplid AS emplid,
                        pd.campus_id AS campusId,
                        p.acad_career AS acadCareer,
                        p.acad_prog AS acadProg,
                        p.institution AS institution,
                        p.admit_term AS admitTerm,
                        s.strm AS strm
        FROM sysadm.PS_ACAD_PROG p
        INNER JOIN sysadm.PS_PERSONAL_DATA pd ON pd.emplid = p.emplid
        LEFT JOIN (SELECT EMPLID, MAX(STRM) AS STRM FROM sysadm.PS_STDNT_CAR_TERM GROUP BY EMPLID) s 
               ON s.emplid = p.emplid
        WHERE p.effdt = (SELECT MAX(a1.effdt) 
                         FROM sysadm.PS_ACAD_PROG a1 
                         WHERE a1.emplid = p.emplid) 
          AND p.effseq = (SELECT MAX(a2.effseq) 
                          FROM sysadm.PS_ACAD_PROG a2 
                          WHERE a2.emplid = p.emplid 
                            AND a2.acad_career = p.acad_career 
                            AND a2.stdnt_car_nbr = p.stdnt_car_nbr 
                            AND a2.effdt = p.effdt)
          AND (p.prog_status = 'AC' OR p.prog_status = 'COMP') 
          AND pd.emplid = :currentEmplid
          AND (p.emplid = :currentEmplid OR pd.campus_id = :campusId)
        """, nativeQuery = true)
    List<InquiryAcadProjection> findAcadProgByCurrentEmplid(
        @Param("currentEmplid") String currentEmplid,
        @Param("campusId") String campusId);

    @Query(value = """
            SELECT DISTINCT p.*
            FROM SYSADM.PS_ACAD_PROG p
            WHERE p.effdt = (
                SELECT MAX(sub.effdt)
                FROM SYSADM.PS_ACAD_PROG sub
                WHERE sub.emplid = p.emplid
                AND sub.acad_career = p.acad_career
                AND sub.stdnt_car_nbr = p.stdnt_car_nbr
            )
            AND p.effseq = (
                SELECT MAX(sub.effseq)
                FROM SYSADM.PS_ACAD_PROG sub
                WHERE sub.emplid = p.emplid
                AND sub.acad_career = p.acad_career
                AND sub.stdnt_car_nbr = p.stdnt_car_nbr
                AND sub.effdt = p.effdt
            )
            AND p.prog_status = 'AC'
            AND p.emplid = :emplid
            ORDER BY p.action_dt DESC
            FETCH FIRST 1 ROWS ONLY
        """, nativeQuery = true)
    List<PsAcadProg> findDataForHeaderOcs2(@Param("emplid") String emplid);
}
