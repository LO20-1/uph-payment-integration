package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfWpEmail;
import valid.uph.opcs.mapper.PsSfWpEmailMapper;
import valid.uph.opcs.model.dto.PsSfWpEmailDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpEmailRequest;
import valid.uph.opcs.repository.PsSfWpEmailRepository;

@Slf4j
@Service
public class PsSfWpEmailService extends
    BaseService<PsSfWpEmail, PsSfWpEmailDto, BaseRequest, PsSfWpEmailMapper, String> {

    private final PsSfWpEmailRepository psSfWpEmailrepository;

    public PsSfWpEmailService(PsSfWpEmailRepository repository, PsSfWpEmailMapper mapper) {
        super(repository, mapper, PsSfWpEmail.class);
        this.psSfWpEmailrepository = repository;
    }

    @Override
    protected PsSfWpEmail mapToEntity(BaseRequest request) {
        if (request instanceof WpEmailRequest wpEmailRequest) {
            log.info("Mapping WpEmailRequest to entity: {}", wpEmailRequest);
            return mapper.toEntity(wpEmailRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWpEmail entity, BaseRequest request) {
        if (request instanceof WpEmailRequest wpEmailRequest) {
            log.info("Updating PsSfWpEmail entity: {} with data: {}", entity, wpEmailRequest);
            mapper.toUpdate(entity, wpEmailRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfWpEmailDto mapEntityToDto(PsSfWpEmail entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpEmailRequest wpEmailRequest) {
            String emailType = wpEmailRequest.getEmailType();
            log.info("Extracted emailType as entity ID: {}", emailType);
            return emailType;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfWpEmailDto> findByInst(String institution, String acadCareer, String type) {
        log.info("Fetching PsSfWpEmail data with institution={}, acadCareer={}, type={}",
                 institution, acadCareer, type);

        List<PsSfWpEmail> psSfWpEmailList = psSfWpEmailrepository.findByInst(institution, acadCareer, type);
        List<PsSfWpEmailDto> psSfWpEmailDtoList = new ArrayList<>();

        for (PsSfWpEmail entity : psSfWpEmailList) {
            psSfWpEmailDtoList.add(mapper.toDto(entity));
        }

        log.info("Found {} PsSfWpEmailDto entries", psSfWpEmailDtoList.size());
        return psSfWpEmailDtoList;
    }
}
