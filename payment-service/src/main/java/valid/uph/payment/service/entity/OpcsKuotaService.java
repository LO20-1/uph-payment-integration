package valid.uph.payment.service.entity;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.OPCSKuota;
import valid.uph.payment.repository.OpcsKuotaRepository;

@Service
@RequiredArgsConstructor
public class OpcsKuotaService {

    private static final Logger logger = LoggerFactory.getLogger(OpcsKuotaService.class);
    private final OpcsKuotaRepository opcsKuotaRepository;

    public OPCSKuota findProgramStudyAndKuota(String areaCode, String areaName, String strm) {
        OPCSKuota opcsKuota =
            opcsKuotaRepository.findProgramStudyAndKuota(areaCode, areaName, strm);
        return opcsKuota;
    }
}
