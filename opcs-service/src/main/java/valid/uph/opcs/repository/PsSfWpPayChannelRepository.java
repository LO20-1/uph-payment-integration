package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfWpPayChannel;

@Repository
public interface PsSfWpPayChannelRepository extends BaseRepository<PsSfWpPayChannel, String> {

    @Override
    @Query("SELECT p FROM PsSfWpPayChannel p WHERE p.caId = :caId")
    List<PsSfWpPayChannel> findByIdentity(@Param("caId") String caId);

    @Query(value = """
        SELECT p.*
            FROM SYSADM.PS_U_SF_WP_PAYCHNL p
        WHERE p.CA_ID = :caId AND p.U_PAYMENT_CHANNEL = :payChannel
        AND p.ACTIVE_FLAG = :flag
        """, nativeQuery = true)
    List<PsSfWpPayChannel> findChannel(@Param("caId") String caId,
                                       @Param("payChannel") String payChannel,
                                       @Param("flag") String flag);
}
