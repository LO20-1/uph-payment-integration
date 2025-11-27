package valid.uph.opcs.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.entity.CsxInquiryProjection;
import valid.uph.opcs.entity.PsCsxEpayInqry;
import valid.uph.opcs.mapper.PsCsxEpayInqryMapper;
import valid.uph.opcs.model.dto.CsxInquiryDto;
import valid.uph.opcs.model.dto.PsCsxEpayInqryDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.CsxEpayInqryRequest;
import valid.uph.opcs.repository.PsCsxEpayInqryRepository;

/**
 * Service implementation for PsCsxEpayInqry.
 */
@Slf4j
@Service
public class PsCsxEpayInqryService
    extends BaseService<PsCsxEpayInqry, PsCsxEpayInqryDto, BaseRequest, PsCsxEpayInqryMapper, String> {

    private final PsCsxEpayInqryRepository psCsxEpayInqryrepository;

    public PsCsxEpayInqryService(PsCsxEpayInqryRepository repository, PsCsxEpayInqryMapper mapper) {
        super(repository, mapper, PsCsxEpayInqry.class);
        this.psCsxEpayInqryrepository = repository;
    }

    @Override
    protected PsCsxEpayInqry mapToEntity(BaseRequest request) {
        if (request instanceof CsxEpayInqryRequest csxEpayInqryRequest) {
            log.info("Mapping to entity from request: {}", csxEpayInqryRequest);
            return mapper.toEntity(csxEpayInqryRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsCsxEpayInqry entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof CsxEpayInqryRequest csxEpayInqryRequest) {
            log.info("Data to be updated: {}", csxEpayInqryRequest);
            mapper.toUpdate(entity, csxEpayInqryRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsCsxEpayInqryDto mapEntityToDto(PsCsxEpayInqry entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof CsxEpayInqryRequest csxEpayInqryRequest) {
            log.info("ID: {}", csxEpayInqryRequest.getEmplid());
            return csxEpayInqryRequest.getEmplid();
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<CsxInquiryDto> getCreditByEmplid(String emplid) {
        log.info("Retrieving credit by emplid: {}", emplid);
        List<CsxInquiryProjection> projections = psCsxEpayInqryrepository.findCreditByEmplid(emplid);

        List<CsxInquiryDto> result = projections.stream()
            .map(CsxInquiryDto::new).toList();

        log.info("Data retrieved: {}", result);
        return result;
    }
}
