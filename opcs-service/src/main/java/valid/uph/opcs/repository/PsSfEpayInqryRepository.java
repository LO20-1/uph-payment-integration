package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.InquiryItemProjection;
import valid.uph.opcs.entity.PsSfEpayInqry;

/**
 * Repository for PsSfEpayInqry entity.
 */
@Repository
public interface PsSfEpayInqryRepository extends BaseRepository<PsSfEpayInqry, String> {

    @Override
    @Query(value = """
        SELECT DISTINCT *
            FROM sysadm.PS_U_SF_EPAYINQRY
        WHERE EMPLID = :emplid""", nativeQuery = true)
    List<PsSfEpayInqry> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT DISTINCT 
            x.emplid AS emplid, 
            x.campus_id AS campusId, 
            x.acad_career AS acadCareer, 
            x.acad_prog AS acadProg, 
            pd.institution AS institution, 
            pd.admit_term AS admitTerm, 
            x.strm AS strm
        FROM sysadm.PS_U_SF_EPAYINQRY x
        LEFT JOIN (
            SELECT DISTINCT 
                y.emplid, 
                y.admit_term, 
                y.institution 
            FROM sysadm.PS_ADM_APPL_PROG y
            WHERE y.effdt = (
                SELECT MAX(mx.effdt) 
                FROM sysadm.PS_ADM_APPL_PROG mx 
                WHERE mx.emplid = y.emplid
            )
        ) pd ON pd.emplid = x.emplid
        WHERE (x.emplid = :studentId OR x.campus_id = :studentId)
        """, nativeQuery = true)
    List<InquiryAcadProjection> findInquiryByAcadProg(@Param("studentId") String studentId);

    @Query(nativeQuery = true, value = """
            SELECT DISTINCT A.EMPLID, A.CAMPUS_ID, A.NAME, A.ACAD_CAREER, A.ACAD_YEAR, A.ACAD_YEAR_CL,
                   A.ITEM_TYPE, A.ITEM_NBR, A.DESCR, B.KEYWORD2, B.KEYWORD1, B.KEYWORD3, 
                   A.U_SF_FA_AMT AS usfFaAmt, A.DUE_DT, A.scc_row_add_dttm
            FROM sysadm.PS_U_SF_EPAYINQRY A
            LEFT JOIN (
                SELECT X.SETID, X.ITEM_TYPE, X.KEYWORD2, X.KEYWORD1, X.KEYWORD3
                FROM sysadm.PS_ITEM_TYPE_TBL X
                WHERE X.ITEM_TYPE_CD = 'C' 
                  AND X.EFF_STATUS = 'A'
                  AND X.EFFDT = (
                      SELECT MAX(EFFDT)
                      FROM sysadm.PS_ITEM_TYPE_TBL xm
                      WHERE xm.ITEM_TYPE = X.ITEM_TYPE
                        AND xm.ITEM_TYPE_CD = 'C'
                        AND xm.EFF_STATUS = 'A'
                  )
            ) B ON A.ITEM_TYPE = B.ITEM_TYPE AND B.SETID = :institution
            WHERE A.EMPLID = :emplidParse
            ORDER BY A.DUE_DT, A.ITEM_TYPE
        """)
    List<InquiryItemProjection> findByInstitutionAndEmplidParse(
        @Param("institution") String institution, @Param("emplidParse") String emplidParse);

    @Query("""
        SELECT p FROM PsSfEpayInqry p
        WHERE p.emplid = :studentId OR p.campusId = :studentId
        """)
    List<PsSfEpayInqry> findByStudentId(@Param("studentId") String studentId);

    @Query(value = """
        SELECT business_unit 
        FROM PS_U_SF_EPAYINQRY 
        WHERE 
            emplid = :studentId 
            OR campus_id = :studentId
            OR emplid = :emplid 
            OR campus_id = :emplid
        FETCH FIRST 1 ROWS ONLY
        """, nativeQuery = true)
    String findBusinessUnitByStudentOrEmplid(@Param("studentId") String studentId,
                                             @Param("emplid") String emplid);
}
