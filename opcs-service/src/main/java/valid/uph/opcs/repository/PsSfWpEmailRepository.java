package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfWpEmail;

@Repository
public interface PsSfWpEmailRepository extends BaseRepository<PsSfWpEmail, String> {

    @Override
    @Query("SELECT p FROM PsSfWpEmail p WHERE p.institution = :institution")
    List<PsSfWpEmail> findByIdentity(@Param("institution") String institution);

    @Query(value = """
        SELECT p.*
            FROM SYSADM.PS_U_SF_WP_EMAIL p
        WHERE p.INSTITUTION = :institution
        AND p.ACAD_CAREER = :acadCareer
        AND p.U_EMAIL_TYPE = :type
        """, nativeQuery = true)
    List<PsSfWpEmail> findByInst(@Param("institution") String institution,
                                 @Param("acadCareer") String acadCareer,
                                 @Param("type") String type);
}
