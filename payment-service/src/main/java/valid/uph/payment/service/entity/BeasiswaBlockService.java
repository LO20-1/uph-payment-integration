package valid.uph.payment.service.entity;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.BeasiswaBlock;
import valid.uph.payment.repository.BeasiswaBlockRepository;

@Service
@RequiredArgsConstructor
public class BeasiswaBlockService {

    private static final Logger logger = LoggerFactory.getLogger(BeasiswaBlockService.class);
    private final BeasiswaBlockRepository beasiswaBlockRepository;

    public Integer findBlockForStudent(String studentId) {
        Integer beasiswaBlockCount = beasiswaBlockRepository.findBlockForStudent(studentId);
        return beasiswaBlockCount;
    }

    public BeasiswaBlock getBeasiswaExist(String emplidParse, String campusId, String emplid) {
        BeasiswaBlock beasiswaExist =
            beasiswaBlockRepository.beasiswaExist(emplidParse, campusId, emplid);
        return beasiswaExist;
    }
}
