package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfWpDatVw;

@Repository
public interface PsSfWpDatVwRepository extends BaseRepository<PsSfWpDatVw, String> {

    @Override
    @Query("SELECT p FROM PsSfWpDatVw p WHERE p.emplid = :emplid")
    List<PsSfWpDatVw> findByIdentity(@Param("emplid") String emplid);
}
