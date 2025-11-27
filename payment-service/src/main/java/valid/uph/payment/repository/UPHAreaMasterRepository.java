package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.UPHAreaMaster;

/**
 * Repository for UPFAreaMaster entity.
 */
@Repository
public interface UPHAreaMasterRepository extends BaseRepository<UPHAreaMaster, String> {

    @Query("""
        SELECT u FROM UPHAreaMaster u WHERE u.areaCode = :id
        """)
    List<UPHAreaMaster> findByIdentity(String id);

    @Query("SELECT u FROM UPHAreaMaster u " +
        "WHERE u.institution = :institution")
    List<UPHAreaMaster> findByInstitution(@Param("institution") String institution);
    
}
