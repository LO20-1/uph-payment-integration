package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import valid.uph.payment.entity.FormUnUsed;

public interface FormUnUsedRepository extends BaseRepository<FormUnUsed, Long> {

    @Query("""
        SELECT f FROM FormUnUsed f WHERE f.noformUnused = :id
        """)
    List<FormUnUsed> findByIdentity(Long id);
}
