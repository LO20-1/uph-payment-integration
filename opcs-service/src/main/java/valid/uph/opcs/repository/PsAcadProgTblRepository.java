package valid.uph.opcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import valid.uph.opcs.entity.PsAcadProgTbl;

public interface PsAcadProgTblRepository extends JpaRepository<PsAcadProgTbl, String> {

    @Query(value = """
        SELECT DISTINCT DESCR
        FROM PS_ACAD_PROG_TBL A
        WHERE A.EFFDT = (
            SELECT MAX(A1.EFFDT)
            FROM PS_ACAD_PROG_TBL A1
            WHERE A1.INSTITUTION = A.INSTITUTION
              AND A1.ACAD_PROG = A.ACAD_PROG
        )
        AND A.ACAD_PROG = :acadProg
        AND A.INSTITUTION = :institution
        """, nativeQuery = true)
    String findLatestDescrByAcadProg(
        @Param("acadProg") String acadProg,
        @Param("institution") String institution
    );
}
