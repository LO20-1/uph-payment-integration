package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.PsAdmApplProg;

/**
 * Repository for PsStdntCarTerm entity.
 */
@Repository
public interface PsAdmApplProgRepository extends BaseRepository<PsAdmApplProg, String> {

    @Override
    @Query("SELECT p FROM PsAdmApplProg p WHERE p.emplid = :emplid")
    List<PsAdmApplProg> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT DISTINCT a.emplid AS emplid,
                        b.campus_id AS campusId,
                        a.acad_career AS acadCareer,
                        a.acad_prog AS acadProg,
                        a.institution AS institution,
                        a.admit_term AS admitTerm,
               CASE 
                   WHEN s.strm IS NOT NULL AND s.strm <> '' THEN s.strm 
                   WHEN a.admit_term IS NOT NULL AND a.admit_term <> '' THEN a.admit_term 
                   ELSE NULL 
               END AS strm
        FROM sysadm.PS_ADM_APPL_PROG a
        INNER JOIN sysadm.PS_PERSONAL_DATA b ON a.emplid = b.emplid
        LEFT JOIN (SELECT EMPLID, MAX(STRM) AS STRM FROM sysadm.PS_STDNT_CAR_TERM GROUP BY EMPLID) s 
               ON s.emplid = a.emplid
        WHERE (a.prog_status = 'AD' OR a.prog_status = 'AC') 
          AND a.effdt = (SELECT MAX(a1.effdt) FROM sysadm.PS_ADM_APPL_PROG a1 WHERE a1.emplid = a.emplid) 
          AND a.effseq = (SELECT MAX(a2.effseq) FROM sysadm.PS_ADM_APPL_PROG a2 
                          WHERE a2.emplid = a.emplid 
                            AND a2.effdt = a.effdt)
          AND a.emplid = :currentEmplid
          AND (b.emplid = :currentEmplid OR b.campus_id = :campusId)
        """, nativeQuery = true)
    List<InquiryAcadProjection> findAcadProgByCurrentEmplid(
        @Param("currentEmplid") String currentEmplid,
        @Param("campusId") String campusId);

    @Query("SELECT DISTINCT p.progAction " +
        "FROM PsAdmApplProg p " +
        "WHERE p.effdt = (SELECT MAX(a.effdt) " +
        "                 FROM PsAdmApplProg a " +
        "                 WHERE a.emplid = p.emplid " +
        "                 GROUP BY a.emplid) " +
        "  AND p.effseq = (SELECT MAX(a.effseq) " +
        "                  FROM PsAdmApplProg a " +
        "                  WHERE a.emplid = p.emplid " +
        "                   AND a.acadCareer = p.acadCareer " +
        "                   AND a.stdntCarNbr = p.stdntCarNbr " +
        "                   AND a.effdt = p.effdt) " +
        "  AND p.emplid = :emplid " +
        "  AND p.acadProg = :acadProg"
    )
    List<PsAdmApplProg> findByEmplidAndAcadProg(@Param("emplid") String emplid,
                                                @Param("acadProg") String acadProg);
}
