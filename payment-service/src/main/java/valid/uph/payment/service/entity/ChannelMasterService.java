package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.ChannelMaster;
import valid.uph.payment.repository.ChannelMasterRepository;

@Service
@RequiredArgsConstructor
public class ChannelMasterService {

    private final ChannelMasterRepository channelMasterRepository;

    public List<ChannelMaster> findByIdentity(String channelCode) {
        return channelMasterRepository.findByIdentity(channelCode);
    }
}
