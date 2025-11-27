package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.opcs.entity.PsSfEpayDet;

public interface PsSfEpayDetRepository extends BaseRepository<PsSfEpayDet, String> {

    @Override
    @Query("SELECT p FROM PsSfEpayDet p WHERE p.emplid = :emplid")
    List<PsSfEpayDet> findByIdentity(@Param("emplid") String emplid);
}
