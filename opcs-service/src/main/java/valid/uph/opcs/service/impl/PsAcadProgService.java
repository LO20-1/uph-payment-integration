package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.PsAcadProg;
import valid.uph.opcs.mapper.PsAcadProgMapper;
import valid.uph.opcs.model.dto.InquiryAcadDto;
import valid.uph.opcs.model.dto.PsAcadProgDto;
import valid.uph.opcs.model.request.AcadProgPersonalDataRequest;
import valid.uph.opcs.model.request.AcadProgRequest;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.PsAcadProgRepository;

/**
 * Service implementation for PsAcadProg.
 */
@Slf4j
@Service
public class PsAcadProgService
    extends BaseService<PsAcadProg, PsAcadProgDto, BaseRequest, PsAcadProgMapper, String> {

    private final PsAcadProgRepository psAcadProgRrepository;

    public PsAcadProgService(PsAcadProgRepository repository, PsAcadProgMapper mapper) {
        super(repository, mapper, PsAcadProg.class);
        this.psAcadProgRrepository = repository;
    }

    @Override
    protected PsAcadProg mapToEntity(BaseRequest request) {
        if (request instanceof AcadProgRequest acadProgRequest) {
            return mapper.toEntity(acadProgRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsAcadProg entity, BaseRequest request) {
        log.info("Updateting entity from table {}", entityClass.getSimpleName());
        if (request instanceof AcadProgRequest acadProgRequest) {
            log.info("data to be updated: {}", acadProgRequest);
            mapper.toUpdate(entity, acadProgRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsAcadProgDto mapEntityToDto(PsAcadProg entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retriving Id from: {}", request);
        if (request instanceof AcadProgRequest acadProgRequest) {
            log.info("Id: {}", acadProgRequest.getEmplid());
            return acadProgRequest.getEmplid();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<InquiryAcadDto> getAcadProgByCurrentEmplid(AcadProgPersonalDataRequest request) {
        log.info("Retriving acadProg by current emplid & campusId: {} - {}", request.getCurrentEmplid(), request.getCampusId());
        List<InquiryAcadProjection> projections =
            psAcadProgRrepository.findAcadProgByCurrentEmplid(request.getCurrentEmplid(),
                request.getCampusId());

        log.info("data retrived: {}", projections.stream().map(InquiryAcadDto::new).toList());
        return projections.stream().map(InquiryAcadDto::new).toList();
    }

    public List<PsAcadProgDto> getDataForHeaderOcs2(String emplid) {
        log.info("Retriving data from header ocs2 with emplid: {}", emplid);
        List<PsAcadProg> psAcadProgList =
            psAcadProgRrepository.findDataForHeaderOcs2(emplid);
        List<PsAcadProgDto> psAcadProgDtoList = new ArrayList<>();

        for (PsAcadProg entity : psAcadProgList) {
            psAcadProgDtoList.add(mapper.toDto(entity));
        }

        log.info("data retrived: {}", psAcadProgDtoList);
        return psAcadProgDtoList;
    }
}
