package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;

@Service
@RequiredArgsConstructor
public class MatrixCaAreaProgService {

    private static final Logger logger = LoggerFactory.getLogger(MatrixCaAreaProgService.class);
    private final MatrixCaAreaProgRepository matrixCaAreaProgRepository;

    public List<AreaProjection> findAreaDetails(String caId, String acadProg, String institution) {
        List<AreaProjection> matrixCAAreaProgList =
            matrixCaAreaProgRepository.findAreaDetails(caId, acadProg, institution);

        return matrixCAAreaProgList;
    }
}
