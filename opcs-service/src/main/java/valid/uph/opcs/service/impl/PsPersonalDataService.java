package valid.uph.opcs.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsPersonalData;
import valid.uph.opcs.mapper.PsPersonalDataMapper;
import valid.uph.opcs.model.dto.PsPersonalDataDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.PersonalDataRequest;
import valid.uph.opcs.repository.PsPersonalDataRepository;

/**
 * Service implementation for PsPersonal.
 */
@Slf4j
@Service
public class PsPersonalDataService
    extends BaseService<PsPersonalData, PsPersonalDataDto, BaseRequest, PsPersonalDataMapper, String> {

    public PsPersonalDataService(PsPersonalDataRepository repository, PsPersonalDataMapper mapper) {
        super(repository, mapper, PsPersonalData.class);
    }

    @Override
    protected PsPersonalData mapToEntity(BaseRequest request) {
        if (request instanceof PersonalDataRequest personalDataRequest) {
            log.info("Mapping to entity from request: {}", personalDataRequest);
            return mapper.toEntity(personalDataRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsPersonalData entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof PersonalDataRequest personalDataRequest) {
            log.info("Data to be updated: {}", personalDataRequest);
            mapper.toUpdate(entity, personalDataRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsPersonalDataDto mapEntityToDto(PsPersonalData entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof PersonalDataRequest personalDataRequest) {
            String id = personalDataRequest.getEmplid();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public PsPersonalData getByIdOrCampusId(String emplid, String campusId) {
        log.info("Finding personal data by emplid: {} or campusId: {}", emplid, campusId);
        PsPersonalData result = ((PsPersonalDataRepository) repository).findByIdentityOrCampus(emplid, campusId);
        log.info("Retrieved personal data: {}", result);
        return result;
    }
}
