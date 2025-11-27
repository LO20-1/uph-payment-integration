package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfEpayDet;
import valid.uph.opcs.mapper.PsSfEpayDetMapper;
import valid.uph.opcs.model.dto.PsSfEpayDetDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.EpayDetRequest;
import valid.uph.opcs.repository.PsSfEpayDetRepository;

@Slf4j
@Service
public class PsSfEpayDetService
    extends BaseService<PsSfEpayDet, PsSfEpayDetDto, BaseRequest, PsSfEpayDetMapper, String> {

    private final PsSfEpayDetRepository psSfEpayDetrepository;

    public PsSfEpayDetService(PsSfEpayDetRepository repository, PsSfEpayDetMapper mapper) {
        super(repository, mapper, PsSfEpayDet.class);
        this.psSfEpayDetrepository = repository;
    }

    @Override
    protected PsSfEpayDet mapToEntity(BaseRequest request) {
        if (request instanceof EpayDetRequest epayDetRequest) {
            log.info("Mapping to entity from request: {}", epayDetRequest);
            return mapper.toEntity(epayDetRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfEpayDet entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof EpayDetRequest epayDetRequest) {
            log.info("Data to be updated: {}", epayDetRequest);
            mapper.toUpdate(entity, epayDetRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfEpayDetDto mapEntityToDto(PsSfEpayDet entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof EpayDetRequest epayDetRequest) {
            String id = epayDetRequest.getEmplid();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfEpayDetDto> findByIdentity(String emplid) {
        log.info("Retrieving EpayDet by emplid: {}", emplid);

        List<PsSfEpayDet> epayDetList = repository.findByIdentity(emplid);
        List<PsSfEpayDetDto> epayDetDtoList = new ArrayList<>();

        for (PsSfEpayDet entity : epayDetList) {
            epayDetDtoList.add(mapper.toDto(entity));
        }

        log.info("Data retrieved: {}", epayDetDtoList);
        return epayDetDtoList;
    }
}
