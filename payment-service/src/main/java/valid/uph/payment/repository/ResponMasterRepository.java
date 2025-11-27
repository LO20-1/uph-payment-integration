package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import valid.uph.payment.entity.ResponMaster;

public interface ResponMasterRepository extends BaseRepository<ResponMaster, String> {

    @Query("""
        SELECT r FROM ResponMaster r
        WHERE r.responCode = :id
        """)
    List<ResponMaster> findByIdentity(String id);
}
