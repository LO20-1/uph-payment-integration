package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.ScreenLayoutMaster;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.repository.ScreenLayoutMasterRepository;
import valid.uph.payment.repository.ScreenLayoutMasterSummaryRepository;

@Service
@RequiredArgsConstructor
public class ScreentLayoutMasterService {

    private static final Logger logger = LoggerFactory.getLogger(ScreentLayoutMasterService.class);
    private final ScreenLayoutMasterSummaryRepository screenLayoutMasterSummaryRepository;
    private final ScreenLayoutMasterRepository screenLayoutMasterRepository;

    public List<ScreenLayoutMasterSummary> findInquiryFinalResult2(Short screenLayoutId,
                                                                   String inquiryId) {
        List<ScreenLayoutMasterSummary> resultSummary =
            screenLayoutMasterSummaryRepository.findInquiryFinalResult2(screenLayoutId, inquiryId);

        return resultSummary;
    }

    public List<ScreenLayoutMaster> findLayoutMasterInquiry(Short screenLayoutId) {
        List<ScreenLayoutMaster> screenLayoutMasterList =
            screenLayoutMasterRepository.findByIdentity(screenLayoutId);

        return screenLayoutMasterList;
    }
}
