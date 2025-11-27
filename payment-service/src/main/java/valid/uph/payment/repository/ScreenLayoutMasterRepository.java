package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.ScreenLayoutMaster;

/**
 * Repository for ScreenLayoutMaster entity.
 */
@Repository
public interface ScreenLayoutMasterRepository
    extends BaseRepository<ScreenLayoutMaster, Short> {

    @Query("""
        SELECT s FROM ScreenLayoutMaster s WHERE s.screenLayoutId = :id
        """)
    List<ScreenLayoutMaster> findByIdentity(Short id);
}
