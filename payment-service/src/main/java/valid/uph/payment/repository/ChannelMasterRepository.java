package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.ChannelMaster;
import valid.uph.payment.entity.ChannelMasterId;

/**
 * Repository for ChannelMaster entity.
 */
@Repository
public interface ChannelMasterRepository extends BaseRepository<ChannelMaster, ChannelMasterId> {

    // @Override
    @Query("SELECT cm FROM ChannelMaster cm WHERE cm.channelCode = :channelCode")
    List<ChannelMaster> findByIdentity(@Param("channelCode") String channelCode);
}
