package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfWpDatVw;
import valid.uph.opcs.mapper.PsSfWpDatVwMapper;
import valid.uph.opcs.model.dto.PsSfWpDatVwDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpDatVwRequest;
import valid.uph.opcs.repository.PsSfWpDatVwRepository;

@Slf4j
@Service
public class PsSfWpDatVwService
    extends BaseService<PsSfWpDatVw, PsSfWpDatVwDto, BaseRequest, PsSfWpDatVwMapper, String> {

    private final PsSfWpDatVwRepository psSfWpDatVwrepository;

    public PsSfWpDatVwService(PsSfWpDatVwRepository repository, PsSfWpDatVwMapper mapper) {
        super(repository, mapper, PsSfWpDatVw.class);
        this.psSfWpDatVwrepository = repository;
    }

    @Override
    protected PsSfWpDatVw mapToEntity(BaseRequest request) {
        if (request instanceof WpDatVwRequest wpDatVwRequest) {
            log.info("Mapping WpDatVwRequest to entity: {}", wpDatVwRequest);
            return mapper.toEntity(wpDatVwRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWpDatVw entity, BaseRequest request) {
        if (request instanceof WpDatVwRequest wpDatVwRequest) {
            log.info("Updating entity: {}, with request: {}", entity, wpDatVwRequest);
            mapper.toUpdate(entity, wpDatVwRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfWpDatVwDto mapEntityToDto(PsSfWpDatVw entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpDatVwRequest wpDatVwRequest) {
            String emplid = wpDatVwRequest.getEmplid();
            log.info("Extracted emplid: {}", emplid);
            return emplid;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfWpDatVwDto> findByIdentity(String emplid) {
        log.info("Fetching PsSfWpDatVw records for emplid: {}", emplid);

        List<PsSfWpDatVw> sfWpDatVwList = repository.findByIdentity(emplid);

        List<PsSfWpDatVwDto> sfWpDatVwDtoList = new ArrayList<>();
        for (PsSfWpDatVw entity : sfWpDatVwList) {
            sfWpDatVwDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved {} PsSfWpDatVwDto records", sfWpDatVwDtoList.size());
        return sfWpDatVwDtoList;
    }
}
