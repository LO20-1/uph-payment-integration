package valid.uph.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import valid.uph.payment.entity.OPCSKuota;

/**
 * Repository for OpcsKuota entity.
 */
@Repository
public interface OpcsKuotaRepository extends BaseRepository<OPCSKuota, String> {

    @Query("""
        SELECT o FROM OPCSKuota o WHERE o.areaCode = :id
        """)
    List<OPCSKuota> findByIdentity(String id);

    @Query("SELECT o FROM OPCSKuota o " +
        "WHERE o.areaCode = :areaCode AND o.acadProg = :acadProg " +
        "AND o.strm = :strm")
    OPCSKuota findProgramStudyAndKuota(
        @Param("areaCode") String areaCode,
        @Param("acadProg") String acadProg,
        @Param("strm") String strm
    );

    @Query(value = """
        SELECT CASE 
            WHEN EXISTS (
                SELECT 1 FROM ePayment.dbo.OPCS_KUOTA 
                WHERE ACAD_PROG = :acadProg AND KUOTA_CUR > 0
            ) THEN CAST(1 AS BIT) 
            ELSE CAST(0 AS BIT) 
        END
        """, nativeQuery = true)
    boolean existsKuotaForAcadProg(@Param("acadProg") String acadProg);

    @Query(value = """
        UPDATE OPCS_KUOTA 
            SET KUOTA_CUR= CASE WHEN KUOTA_CUR>0 THEN KUOTA_CUR-1 ELSE 0 END
        WHERE ACAD_PROG = :acadProg
        """, nativeQuery = true)
    void updateKuotaByAcadProg(@Param("acadProg") String acadProg);

    @Query(value = """
        SELECT CASE WHEN EXISTS (
            SELECT 1 FROM OPCS_KUOTA 
            WHERE ACAD_PROG = :acadProg 
            AND STRM = :strm
        ) THEN CAST(1 AS BIT) ELSE CAST(0 AS BIT) END
        """, nativeQuery = true)
    boolean existsByAcadProgAndStrm(@Param("acadProg") String acadProg, @Param("strm") String strm);

    @Transactional
    @Modifying
    @Query(value = """
        UPDATE ePayment.dbo.OPCS_KUOTA 
        SET KUOTA_CUR = CASE 
            WHEN KUOTA_CUR >= 0 THEN KUOTA_CUR + 1 
            ELSE KUOTA_CUR 
        END
        WHERE ACAD_PROG = :acadProg 
        AND STRM = :strm
        """, nativeQuery = true)
    int incrementKuotaIfPositive(@Param("acadProg") String acadProg, @Param("strm") String strm);
}