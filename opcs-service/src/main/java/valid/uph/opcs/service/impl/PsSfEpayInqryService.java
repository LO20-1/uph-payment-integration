package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.InquiryAcadProjection;
import valid.uph.opcs.entity.InquiryItemProjection;
import valid.uph.opcs.entity.PsSfEpayInqry;
import valid.uph.opcs.mapper.PsSfEpayInqryMapper;
import valid.uph.opcs.model.dto.InquiryAcadDto;
import valid.uph.opcs.model.dto.InquiryItemDto;
import valid.uph.opcs.model.dto.PsSfEpayInqryDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.EpayInquiryRequest;
import valid.uph.opcs.repository.PsSfEpayInqryRepository;

@Slf4j
@Service
public class PsSfEpayInqryService
    extends BaseService<PsSfEpayInqry, PsSfEpayInqryDto, BaseRequest, PsSfEpayInqryMapper, String> {

    private final PsSfEpayInqryRepository psSfEpayInqryrepository;

    public PsSfEpayInqryService(PsSfEpayInqryRepository repository, PsSfEpayInqryMapper mapper) {
        super(repository, mapper, PsSfEpayInqry.class);
        this.psSfEpayInqryrepository = repository;
    }

    @Override
    protected PsSfEpayInqry mapToEntity(BaseRequest request) {
        if (request instanceof EpayInquiryRequest epayInquiryRequest) {
            log.info("Mapping to entity from request: {}", epayInquiryRequest);
            return mapper.toEntity(epayInquiryRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfEpayInqry entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof EpayInquiryRequest epayInquiryRequest) {
            log.info("Data to be updated: {}", epayInquiryRequest);
            mapper.toUpdate(entity, epayInquiryRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfEpayInqryDto mapEntityToDto(PsSfEpayInqry entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof EpayInquiryRequest epayInquiryRequest) {
            String id = epayInquiryRequest.getEmplid();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<InquiryAcadDto> getInquiryByAcadProg(String studentId) {
        log.info("Retrieving academic inquiry by studentId: {}", studentId);
        List<InquiryAcadProjection> projections = psSfEpayInqryrepository.findInquiryByAcadProg(studentId);
        List<InquiryAcadDto> result = projections.stream().map(InquiryAcadDto::new).toList();
        log.info("Data retrieved: {}", result);
        return result;
    }

    public List<InquiryItemDto> getInquiryByInstitutionAndEmplidParse(String institution, String emplidParse) {
        log.info("Retrieving item inquiry by institution: {}, emplidParse: {}", institution, emplidParse);
        List<InquiryItemProjection> projections =
            psSfEpayInqryrepository.findByInstitutionAndEmplidParse(institution, emplidParse);
        List<InquiryItemDto> result = projections.stream().map(InquiryItemDto::new).toList();
        log.info("Data: {}", result);
        return result;
    }

    public List<PsSfEpayInqryDto> getByStudentId(String studentId) {
        log.info("Retrieving PsSfEpayInqry by studentId: {}", studentId);
        List<PsSfEpayInqry> psSfEpayInqryList = psSfEpayInqryrepository.findByStudentId(studentId);
        List<PsSfEpayInqryDto> psSfEpayInqryDtoList = new ArrayList<>();
        for (PsSfEpayInqry entity : psSfEpayInqryList) {
            psSfEpayInqryDtoList.add(mapper.toDto(entity));
        }
        log.info("Data retrieved: {}", psSfEpayInqryDtoList);
        return psSfEpayInqryDtoList;
    }

    public String getBusinessUnitByStudentOrEmplid(String businessUnit, String emplid) {
        log.info("Fetching business unit with businessUnit: {}, emplid: {}", businessUnit, emplid);
        String result = psSfEpayInqryrepository.findBusinessUnitByStudentOrEmplid(businessUnit, emplid);
        log.info("Result: {}", result);
        return result;
    }
}
