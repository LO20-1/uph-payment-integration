package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.UPHAreaMaster;
import valid.uph.payment.repository.UPHAreaMasterRepository;

@Service
@RequiredArgsConstructor
public class UphAreaMasterService {

    private static final Logger logger = LoggerFactory.getLogger(UphAreaMasterService.class);
    private final UPHAreaMasterRepository uphAreaMasterRepository;

    public List<UPHAreaMaster> findByInstitution(String institutionInq) {
        List<UPHAreaMaster> uphAreaMasterList =
            uphAreaMasterRepository.findByInstitution(institutionInq);
        return uphAreaMasterList;
    }
}
