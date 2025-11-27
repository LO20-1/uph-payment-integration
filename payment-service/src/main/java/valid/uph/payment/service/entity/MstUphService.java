package valid.uph.payment.service.entity;


import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.MstUph;
import valid.uph.payment.repository.MstUphRepository;

@Service
@RequiredArgsConstructor
public class MstUphService {

    private static final Logger logger = LoggerFactory.getLogger(MstUphService.class);
    private final MstUphRepository mstUphRepository;

    public MstUph getActive(Boolean active) {
        MstUph mstUph = mstUphRepository.getActive(active);
        return mstUph;
    }
}
