package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsNimHistory;
import valid.uph.opcs.mapper.PsNimHistoryMapper;
import valid.uph.opcs.model.dto.PsNimHistoryDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.NimHistoryRequest;
import valid.uph.opcs.repository.PsNimHistoryRepository;

/**
 * Service implementation for PsNimHistory.
 */
@Slf4j
@Service
public class PsNimHistoryService
    extends BaseService<PsNimHistory, PsNimHistoryDto, BaseRequest, PsNimHistoryMapper, String> {

    private final PsNimHistoryRepository psNimHistoryrepository;

    public PsNimHistoryService(PsNimHistoryRepository repository, PsNimHistoryMapper mapper) {
        super(repository, mapper, PsNimHistory.class);
        this.psNimHistoryrepository = repository;
    }

    @Override
    protected PsNimHistory mapToEntity(BaseRequest request) {
        if (request instanceof NimHistoryRequest nimHistoryRequest) {
            log.info("Mapping to entity from request: {}", nimHistoryRequest);
            return mapper.toEntity(nimHistoryRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsNimHistory entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof NimHistoryRequest nimHistoryRequest) {
            log.info("Data to be updated: {}", nimHistoryRequest);
            mapper.toUpdate(entity, nimHistoryRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsNimHistoryDto mapEntityToDto(PsNimHistory entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof NimHistoryRequest nimHistoryRequest) {
            String id = nimHistoryRequest.getBusinessUnit();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsNimHistoryDto> getByNbrId(String studentId) {
        log.info("Getting NIM history by student ID: {}", studentId);
        List<PsNimHistory> psNimHistory = psNimHistoryrepository.getByNbrId(studentId);
        List<PsNimHistoryDto> nimHistoryDtoList = new ArrayList<>();

        for (PsNimHistory entity : psNimHistory) {
            nimHistoryDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved history data: {}", nimHistoryDtoList);
        return nimHistoryDtoList;
    }

    public List<PsNimHistoryDto> getLatestNim(String campusId) {
        log.info("Getting latest NIM history for campus ID: {}", campusId);
        List<PsNimHistory> psNimHistoryList = psNimHistoryrepository.getLatest(campusId);
        List<PsNimHistoryDto> nimHistoryDtoList = new ArrayList<>();

        for (PsNimHistory entity : psNimHistoryList) {
            nimHistoryDtoList.add(mapper.toDto(entity));
        }

        log.info("Latest NIM history: {}", nimHistoryDtoList);
        return nimHistoryDtoList;
    }

    public List<PsNimHistoryDto> getLatestForInquiry(String campusId, String studentId) {
        log.info("Getting latest NIM for inquiry with campus ID: {} and student ID: {}", campusId, studentId);
        List<PsNimHistory> psNimHistoryList = psNimHistoryrepository.getLatestForInquiry(campusId, studentId);
        List<PsNimHistoryDto> nimHistoryDtoList = new ArrayList<>();

        for (PsNimHistory entity : psNimHistoryList) {
            nimHistoryDtoList.add(mapper.toDto(entity));
        }

        log.info("Latest NIM inquiry result: {}", nimHistoryDtoList);
        return nimHistoryDtoList;
    }
}
