package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsInstVw;

@Repository
public interface PsInstVwRepository extends BaseRepository<PsInstVw, String> {

    @Override
    @Query("SELECT p FROM PsInstVw p WHERE p.institution = :inst")
    List<PsInstVw> findByIdentity(@Param("inst") String inst);

    @Query("SELECT p FROM PsInstVw p WHERE p.institution = :inst")
    PsInstVw findDescrFormal(@Param("inst") String inst);
}
