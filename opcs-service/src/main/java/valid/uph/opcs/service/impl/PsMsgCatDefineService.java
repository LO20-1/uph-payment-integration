package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsMsgCatDefine;
import valid.uph.opcs.mapper.PsMsgCatDefineMapper;
import valid.uph.opcs.model.dto.PsMsgCatDefineDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.MsgCatDefineRequest;
import valid.uph.opcs.repository.PsMsgCatDefineRepository;

@Slf4j
@Service
public class PsMsgCatDefineService extends
    BaseService<PsMsgCatDefine, PsMsgCatDefineDto, BaseRequest, PsMsgCatDefineMapper, String> {

    private final PsMsgCatDefineRepository psMsgCatDefinerepository;

    public PsMsgCatDefineService(PsMsgCatDefineRepository repository, PsMsgCatDefineMapper mapper) {
        super(repository, mapper, PsMsgCatDefine.class);
        this.psMsgCatDefinerepository = repository;
    }

    @Override
    protected PsMsgCatDefine mapToEntity(BaseRequest request) {
        if (request instanceof MsgCatDefineRequest msgCatDefineRequest) {
            log.info("Mapping to entity from request: {}", msgCatDefineRequest);
            return mapper.toEntity(msgCatDefineRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsMsgCatDefine entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof MsgCatDefineRequest msgCatDefineRequest) {
            log.info("Data to be updated: {}", msgCatDefineRequest);
            mapper.toUpdate(entity, msgCatDefineRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsMsgCatDefineDto mapEntityToDto(PsMsgCatDefine entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof MsgCatDefineRequest msgCatDefineRequest) {
            String id = String.valueOf(msgCatDefineRequest.getMessageSetNbr());
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsMsgCatDefineDto> findByNbr(Long setNbr, String msgNbr) {
        log.info("Finding message category by setNbr: {} and msgNbr: {}", setNbr, msgNbr);
        List<PsMsgCatDefine> psMsgCatDefines = psMsgCatDefinerepository.findByNbr(setNbr, msgNbr);

        List<PsMsgCatDefineDto> psMsgCatDefineDtoList = new ArrayList<>();
        for (PsMsgCatDefine entity : psMsgCatDefines) {
            psMsgCatDefineDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved data: {}", psMsgCatDefineDtoList);
        return psMsgCatDefineDtoList;
    }
}
