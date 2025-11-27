package valid.uph.payment.service.entity;


import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.TrxTypeMaster;
import valid.uph.payment.repository.TrxTypeMasterRepository;

@Service
@RequiredArgsConstructor
public class TrxTypeMasterService {

    private static final Logger logger = LoggerFactory.getLogger(TrxTypeMasterService.class);
    private final TrxTypeMasterRepository trxTypeMasterRepository;

    public TrxTypeMaster findTrxTypeId(String studentId) {
        TrxTypeMaster trxTypeMaster = trxTypeMasterRepository.getTrxTypeId(studentId);
        return trxTypeMaster;
    }
}
