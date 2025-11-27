package valid.uph.payment.service.entity;


import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.repository.StudentTypeMasterRepository;

@Service
@RequiredArgsConstructor
public class StudentTypeMasterService {

    private static final Logger logger = LoggerFactory.getLogger(StudentTypeMasterService.class);
    private final StudentTypeMasterRepository studentTypeMasterRepository;

    public StudentTypeMaster findStudentTypeMasterForMahasiswa(String thnAkd, String thnMasuk) {
        StudentTypeMaster studentTypeMaster =
            studentTypeMasterRepository.findStudentTypeMasterForMahasiswa(
                String.valueOf(thnAkd), String.valueOf(thnMasuk));
        return studentTypeMaster;
    }

    public StudentTypeMaster findStudentTypeMasterForCama() {
        StudentTypeMaster studentTypeMaster =
            studentTypeMasterRepository.findStudentTypeMasterForCama();
        return studentTypeMaster;
    }
}
