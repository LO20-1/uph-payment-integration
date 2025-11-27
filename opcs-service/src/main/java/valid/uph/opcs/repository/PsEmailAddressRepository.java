package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsEmailAddresses;

@Repository
public interface PsEmailAddressRepository extends BaseRepository<PsEmailAddresses, String> {

    @Override
    @Query("SELECT p FROM PsEmailAddresses p WHERE p.emplid = :emplid")
    List<PsEmailAddresses> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT p.*
            FROM ps_email_addresses p 
        WHERE p.emplid = :emplid
        AND p.pref_email_flag = :flag
        """, nativeQuery = true)
    List<PsEmailAddresses> findByIdAndFlag(@Param("emplid") String emplid,
                                           @Param("flag") String flag);
}
