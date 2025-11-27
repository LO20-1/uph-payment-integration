package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfWpMthddet;
import valid.uph.opcs.mapper.PsSfWpMthddetMapper;
import valid.uph.opcs.model.dto.PsSfWpMthddetDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpMthddetRequest;
import valid.uph.opcs.repository.PsSfWpMthddetRepository;

@Slf4j
@Service
public class PsSfWpMthddetService
    extends BaseService<PsSfWpMthddet, PsSfWpMthddetDto, BaseRequest, PsSfWpMthddetMapper, String> {

    private final PsSfWpMthddetRepository psSfWpMthddetrepository;

    public PsSfWpMthddetService(PsSfWpMthddetRepository repository, PsSfWpMthddetMapper mapper) {
        super(repository, mapper, PsSfWpMthddet.class);
        this.psSfWpMthddetrepository = repository;
    }

    @Override
    protected PsSfWpMthddet mapToEntity(BaseRequest request) {
        if (request instanceof WpMthddetRequest wpMthddetRequest) {
            log.info("Mapping WpMthddetRequest to entity: {}", wpMthddetRequest);
            return mapper.toEntity(wpMthddetRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfWpMthddet entity, BaseRequest request) {
        if (request instanceof WpMthddetRequest wpMthddetRequest) {
            log.info("Updating PsSfWpMthddet entity: {} with data: {}", entity, wpMthddetRequest);
            mapper.toUpdate(entity, wpMthddetRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfWpMthddetDto mapEntityToDto(PsSfWpMthddet entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof WpMthddetRequest wpMthddetRequest) {
            String paymentMethodId = wpMthddetRequest.getPaymentMethodId();
            log.info("Extracted paymentMethodId: {}", paymentMethodId);
            return paymentMethodId;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfWpMthddetDto> getByPaymentMethodId(String flag, String paymentMethodId) {
        log.info("Fetching PsSfWpMthddet data with flag={} and paymentMethodId={}", flag, paymentMethodId);

        List<PsSfWpMthddet> psSfWpMthddetList =
            psSfWpMthddetrepository.findByPaymentMethodId(flag, paymentMethodId);
        List<PsSfWpMthddetDto> psSfWpMthddetDtoList = new ArrayList<>();

        for (PsSfWpMthddet entity : psSfWpMthddetList) {
            psSfWpMthddetDtoList.add(mapper.toDto(entity));
        }

        log.info("Retrieved {} PsSfWpMthddetDto entries", psSfWpMthddetDtoList.size());
        return psSfWpMthddetDtoList;
    }
}
