package valid.uph.webapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import valid.uph.webapp.model.ChannelMaster;
import java.util.List;

public interface ChannelMasterRepository extends JpaRepository<ChannelMaster, String> {

    @Query("SELECT c.channelCode FROM ChannelMaster c")
    List<String> findAllChannelCodes();
}
