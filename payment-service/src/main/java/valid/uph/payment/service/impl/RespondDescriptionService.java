package valid.uph.payment.service.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.ResponMaster;
import valid.uph.payment.repository.ResponMasterRepository;

/**
 * Service implementation for respond description.
 */
@Service
@RequiredArgsConstructor
public class RespondDescriptionService {

    private final ResponMasterRepository responMasterRepository;

    public String process(String rc) {
        List<ResponMaster> responMasterList = responMasterRepository.findByIdentity(rc);

        String result = responMasterList.isEmpty() ? "Undefined" :
            responMasterList.get(0).getResponDescription();

        return result;
    }
}
