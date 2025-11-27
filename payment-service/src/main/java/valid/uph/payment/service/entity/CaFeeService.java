package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.CAFee;
import valid.uph.payment.repository.CaFeeRepository;

@Service
@RequiredArgsConstructor
public class CaFeeService {

    private static final Logger logger = LoggerFactory.getLogger(CaFeeService.class);
    private final CaFeeRepository caFeeRepository;

    public List<CAFee> findByCaId(String caId) {
        List<CAFee> caFeeList = caFeeRepository.findByCaId(caId);
        return caFeeList;
    }
}
