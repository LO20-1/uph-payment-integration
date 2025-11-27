package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;

@Service
@RequiredArgsConstructor
public class StudentCaScreenStrukLayoutService {

    private static final Logger logger =
        LoggerFactory.getLogger(StudentCaScreenStrukLayoutService.class);
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;

    public List<StudentCAScreenStrukLayout> findByTypeAndCaId(String studenTypeId, String caId,
                                                              String areaCode) {
        List<StudentCAScreenStrukLayout> strukLayout =
            strukLayoutRepository.findByTypeAndCaId(studenTypeId, caId, areaCode);

        return strukLayout;
    }
}
