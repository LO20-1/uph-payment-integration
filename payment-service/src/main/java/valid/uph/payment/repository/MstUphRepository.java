package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.MstUph;

/**
 * Repository for MstUph entity.
 */
@Repository
public interface MstUphRepository extends BaseRepository<MstUph, Integer> {

    @Query("""
        SELECT m FROM MstUph m WHERE m.idMstUph = :id
        """)
    List<MstUph> findByIdentity(Integer id);

    @Query("SELECT m FROM MstUph m WHERE m.aktif = :aktif")
    MstUph getActive(@Param("aktif") Boolean aktif);
}
