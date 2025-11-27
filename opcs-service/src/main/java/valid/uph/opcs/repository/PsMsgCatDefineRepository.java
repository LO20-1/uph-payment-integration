package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsMsgCatDefine;

@Repository
public interface PsMsgCatDefineRepository extends BaseRepository<PsMsgCatDefine, String> {

    @Override
    @Query("SELECT p FROM PsMsgCatDefine p WHERE p.messageSetNbr = :messageSetNbr")
    List<PsMsgCatDefine> findByIdentity(@Param("messageSetNbr") String messageSetNbr);

    @Query(value = """
        SELECT p.*
            FROM SYSADM.PSMSGCATDEFN p
        WHERE p.message_set_nbr = :setNbr
        AND p.message_nbr = :msgNbr
        """, nativeQuery = true)
    List<PsMsgCatDefine> findByNbr(@Param("setNbr") Long setNbr, @Param("msgNbr") String msgNbr);
}
