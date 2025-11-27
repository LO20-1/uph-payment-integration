package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.opcs.entity.PsWmFormSequenceFailed;

/**
 * Repository for PsWmFormSequenceFailed entity.
 */
@Repository
public interface PsWmFormSequenceFailedRepository
    extends BaseRepository<PsWmFormSequenceFailed, Long> {

    @Modifying
    @Transactional
    @Query(value = """
        BEGIN
            SAVEPOINT before_delete;

            DELETE FROM PsWmFormSequenceFailed p
            WHERE p.id = :formUnusedId
            AND p.lastVal = :formUnused;

            COMMIT;

        EXCEPTION
            WHEN OTHERS THEN
                ROLLBACK TO before_delete;
                RAISE;
        END;
        """, nativeQuery = true)
    void deleteUnusedForm(@Param("formUnusedId") Long formUnusedId,
                          @Param("formUnused") Long formUnused);

    @Override
    @Query("""
        SELECT p FROM PsWmFormSequenceFailed p WHERE p.id = :id
        """)
    List<PsWmFormSequenceFailed> findByIdentity(@Param("id") Long id);
}
