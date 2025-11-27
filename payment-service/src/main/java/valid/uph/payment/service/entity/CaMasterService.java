package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.CaMaster;
import valid.uph.payment.repository.CaMasterRepository;

@Service
@RequiredArgsConstructor
public class CaMasterService {

    private static final Logger logger = LoggerFactory.getLogger(CaMasterService.class);
    private final CaMasterRepository caMasterRepository;

    public List<CaMaster> findByIdentity(String caId) {
        List<CaMaster> caMasterList = caMasterRepository.findByIdentity(caId);

        return caMasterList;
    }
}
