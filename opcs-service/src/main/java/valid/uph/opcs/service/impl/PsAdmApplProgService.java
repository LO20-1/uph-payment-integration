package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.PsAdmApplProg;
import valid.uph.opcs.mapper.PsAdmApplProgMapper;
import valid.uph.opcs.model.dto.InquiryAcadDto;
import valid.uph.opcs.model.dto.PsAdmApplProgDto;
import valid.uph.opcs.model.request.AcadProgActionRequest;
import valid.uph.opcs.model.request.AcadProgPersonalDataRequest;
import valid.uph.opcs.model.request.AdmApplProgRequest;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.PsAdmApplProgRepository;

/**
 * Service implementation for PsAdmApplProg.
 */
@Slf4j
@Service
public class PsAdmApplProgService
    extends BaseService<PsAdmApplProg, PsAdmApplProgDto, BaseRequest, PsAdmApplProgMapper, String> {

    private final PsAdmApplProgRepository psAdmApplProgrepository;

    public PsAdmApplProgService(PsAdmApplProgRepository repository, PsAdmApplProgMapper mapper) {
        super(repository, mapper, PsAdmApplProg.class);
        this.psAdmApplProgrepository = repository;
    }

    @Override
    protected PsAdmApplProg mapToEntity(BaseRequest request) {
        if (request instanceof AdmApplProgRequest admApplProgRequest) {
            log.info("Mapping to entity from request: {}", admApplProgRequest);
            return mapper.toEntity(admApplProgRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsAdmApplProg entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof AdmApplProgRequest admApplProgRequest) {
            log.info("Data to be updated: {}", admApplProgRequest);
            mapper.toUpdate(entity, admApplProgRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsAdmApplProgDto mapEntityToDto(PsAdmApplProg entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof AdmApplProgRequest admApplProgRequest) {
            log.info("ID: {}", admApplProgRequest.getEmplid());
            return admApplProgRequest.getEmplid();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<InquiryAcadDto> getAdmApplByCurrentEmplid(AcadProgPersonalDataRequest request) {
        log.info("Retrieving admAppl by current emplid & campusId: {} - {}", request.getCurrentEmplid(), request.getCampusId());

        List<InquiryAcadProjection> projections = psAdmApplProgrepository.findAcadProgByCurrentEmplid(
            request.getCurrentEmplid(), request.getCampusId());

        List<InquiryAcadDto> result = projections.stream()
            .map(InquiryAcadDto::new).toList();

        log.info("Data retrieved: {}", result);
        return result;
    }

    public List<PsAdmApplProgDto> getAdmApplByEmplidAcadProg(AcadProgActionRequest request) {
        log.info("Retrieving admAppl by emplid: {} and acadProg: {}", request.getEmplid(), request.getAcadProg());

        List<PsAdmApplProg> psAdmApplProgList = psAdmApplProgrepository.findByEmplidAndAcadProg(
            request.getEmplid(), request.getAcadProg());

        List<PsAdmApplProgDto> psAdmApplProgDtoList = new ArrayList<>();
        for (PsAdmApplProg entity : psAdmApplProgList) {
            psAdmApplProgDtoList.add(mapper.toDto(entity));
        }

        log.info("Data retrieved: {}", psAdmApplProgDtoList);
        return psAdmApplProgDtoList;
    }
}
