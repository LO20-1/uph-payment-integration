package valid.uph.opcs.repository;

import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsWmFormSequence;

/**
 * Repository for PsWmFormSequence entity.
 */
@Repository
public interface PsWmFormSequenceRepository extends BaseRepository<PsWmFormSequence, Long> {

    @Override
    @Query("SELECT p FROM PsWmFormSequence p WHERE p.id = :id")
    List<PsWmFormSequence> findByIdentity(@Param("id") Long id);

    @Modifying
    @Transactional
    @Query(value = """
        BEGIN
            SAVEPOINT before_update;

            UPDATE interface.PS_WMFORMSEQUENCE
            SET LAST_CTR_NUMBER = CASE WHEN :lastCtrNumber IS NOT NULL THEN :lastCtrNumber ELSE LAST_CTR_NUMBER END,
                LAST_CTR_RST_DT = CASE WHEN :lastCtrRstDt IS NOT NULL THEN :lastCtrRstDt ELSE LAST_CTR_RST_DT END
            WHERE id = :id;

            COMMIT;
        EXCEPTION
            WHEN OTHERS THEN
                ROLLBACK TO before_update;
                RAISE;
        END;
        """, nativeQuery = true)
    void updateFormPayment(@Param("id") Long id,
                           @Param("lastCtrNumber") Long lastCtrNumber,
                           @Param("lastCtrRstDt") LocalDateTime lastCtrRstDt);
}
