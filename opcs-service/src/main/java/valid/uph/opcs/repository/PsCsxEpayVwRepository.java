package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.opcs.entity.PsCsxEpayVw;

public interface PsCsxEpayVwRepository extends BaseRepository<PsCsxEpayVw, String> {

    @Override
    @Query("SELECT p FROM PsCsxEpayVw p WHERE p.emplid = :emplid")
    List<PsCsxEpayVw> findByIdentity(@Param("emplid") String emplid);
}
