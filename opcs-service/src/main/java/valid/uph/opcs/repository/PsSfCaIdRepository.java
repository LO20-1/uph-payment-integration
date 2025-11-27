package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.DokuChannelProjection;
import valid.uph.opcs.entity.PsSfCaId;

/**
 * Repository for PsSfCaId entity.
 */
@Repository
public interface PsSfCaIdRepository extends BaseRepository<PsSfCaId, String> {

    @Override
    @Query("SELECT distinct p FROM PsSfCaId p WHERE p.caId = :caId")
    List<PsSfCaId> findByIdentity(@Param("caId") String caId);

    @Query(value = """
        SELECT A.CHANNEL_ID AS channelId,
               B.U_SHARED_KEY AS sharedKey
        FROM SYSADM.PS_U_SF_CA_ID A
        JOIN SYSADM.PS_U_SF_VENDOR_MST B
            ON A.INSTITUTION = B.INSTITUTION
            AND A.CA_ID = B.CA_ID
        WHERE A.INSTITUTION = :institution AND A.CA_ID = :caId AND B.ACTIVE_FLAG = :flag
        """, nativeQuery = true)
    List<DokuChannelProjection> findChannelId(@Param("institution") String institution,
                                              @Param("caId") String caId,
                                              @Param("flag") String flag);
}
