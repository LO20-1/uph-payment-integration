package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.AdmissionProjection;
import valid.uph.opcs.entity.PsWmAdmissions;
import valid.uph.opcs.mapper.PsWmAdmissionsMapper;
import valid.uph.opcs.model.dto.AdmissionFormDto;
import valid.uph.opcs.model.dto.PsWmAdmissionsDto;
import valid.uph.opcs.model.request.AdmissionPaymentRequest;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WmAdmissionNoRegRequest;
import valid.uph.opcs.model.request.WmAdmissionRequest;
import valid.uph.opcs.repository.PsWmAdmissionsRepository;

/**
 * Service implementation for PsWmAdmissions.
 */
@Slf4j
@Service
public class PsWmAdmissionsService extends
    BaseService<PsWmAdmissions, PsWmAdmissionsDto, BaseRequest, PsWmAdmissionsMapper, Long> {

    private final PsWmAdmissionsRepository psWmAdmissionsrepository;

    public PsWmAdmissionsService(PsWmAdmissionsRepository repository, PsWmAdmissionsMapper mapper) {
        super(repository, mapper, PsWmAdmissions.class);
        this.psWmAdmissionsrepository = repository;
    }

    @Override
    protected PsWmAdmissions mapToEntity(BaseRequest request) {
        if (request instanceof WmAdmissionRequest wmAdmissionRequest) {
            log.info("Mapping WmAdmissionRequest to entity: {}", wmAdmissionRequest);
            return mapper.toEntity(wmAdmissionRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsWmAdmissions entity, BaseRequest request) {
        if (request instanceof WmAdmissionRequest wmAdmissionRequest) {
            log.info("Updating PsWmAdmissions entity [{}] with request: {}", entity.getId(), wmAdmissionRequest);
            mapper.toUpdate(entity, wmAdmissionRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsWmAdmissionsDto mapEntityToDto(PsWmAdmissions entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected Long getEntityId(BaseRequest request) {
        if (request instanceof WmAdmissionRequest wmAdmissionRequest) {
            log.info("Extracting entity ID from WmAdmissionRequest: {}", wmAdmissionRequest.getId());
            return wmAdmissionRequest.getId();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<AdmissionFormDto> getAdmissionByNoreg(WmAdmissionNoRegRequest request) {
        log.info("Fetching admission by noReg: {}, studentId: {}", request.getNoReg(), request.getStudentId());
        List<AdmissionProjection> projections =
            psWmAdmissionsrepository.findAdmissionsByNoReg(request.getNoReg(), request.getStudentId());
        return projections.stream().map(AdmissionFormDto::new).toList();
    }

    public List<PsWmAdmissionsDto> getByNoreg(String noreg) {
        log.info("Fetching PsWmAdmissions by noReg: {}", noreg);
        List<PsWmAdmissions> psWmAdmissions = psWmAdmissionsrepository.findByNoReg(noreg);
        List<PsWmAdmissionsDto> psWmAdmissionsDtoList = new ArrayList<>();

        for (PsWmAdmissions entity : psWmAdmissions) {
            psWmAdmissionsDtoList.add(mapper.toDto(entity));
        }

        return psWmAdmissionsDtoList;
    }

    public void updateByNoreg(String noreg, AdmissionPaymentRequest request) {
        log.info("Updating admission by noReg: {}, with request: {}", noreg, request);
        psWmAdmissionsrepository.updateByNoReg(request.getNoForm(), request.getAmount(), request.getBlock(),
            request.getPayment(), request.getPaymentDate(), request.getTransactionNo(), noreg);
    }

    public void updateReversalByNoreg(String noreg, LocalDate date) {
        log.info("Updating reversal by noReg: {}, reversalDate: {}", noreg, date);
        psWmAdmissionsrepository.updateReversalByNoReg(noreg, date);
    }
}
