package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsSfVendorMst;
import valid.uph.opcs.mapper.PsSfVendorMstMapper;
import valid.uph.opcs.model.dto.PsSfVendorMstDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.VendorMstRequest;
import valid.uph.opcs.repository.PsSfVendorMstRepository;

/**
 * Service implementation for PsSfVendorMst.
 */
@Slf4j
@Service
public class PsSfVendorMstService
    extends BaseService<PsSfVendorMst, PsSfVendorMstDto, BaseRequest, PsSfVendorMstMapper, String> {

    private final PsSfVendorMstRepository psSfVendorMstrepository;

    public PsSfVendorMstService(PsSfVendorMstRepository repository,
                                PsSfVendorMstMapper mapper) {
        super(repository, mapper, PsSfVendorMst.class);
        this.psSfVendorMstrepository = repository;
    }

    @Override
    protected PsSfVendorMst mapToEntity(BaseRequest request) {
        if (request instanceof VendorMstRequest vendorMstRequest) {
            log.info("Mapping to entity from request: {}", vendorMstRequest);
            return mapper.toEntity(vendorMstRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsSfVendorMst entity, BaseRequest request) {
        log.info("Updating entity: {}", entity);
        if (request instanceof VendorMstRequest vendorMstRequest) {
            log.info("Update request: {}", vendorMstRequest);
            mapper.toUpdate(entity, vendorMstRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsSfVendorMstDto mapEntityToDto(PsSfVendorMst entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        if (request instanceof VendorMstRequest vendorMstRequest) {
            String id = vendorMstRequest.getCaId();
            log.info("Extracted CA ID from request: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsSfVendorMstDto> findSharedKey(String institution, String bank) {
        log.info("Finding shared key with institution={} and bank={}", institution, bank);
        List<PsSfVendorMst> psSfVendorMstList = psSfVendorMstrepository.findSharedKey(institution, bank);

        List<PsSfVendorMstDto> psSfVendorMstDtoList = new ArrayList<>();
        for (PsSfVendorMst entity : psSfVendorMstList) {
            psSfVendorMstDtoList.add(mapper.toDto(entity));
        }

        log.info("Found {} shared key(s)", psSfVendorMstDtoList.size());
        return psSfVendorMstDtoList;
    }

    public PsSfVendorMstDto findSharedKeyRedirect(String institution, String caId, String flag) {
        log.info("Finding shared key for redirect with institution={}, caId={}, flag={}", institution, caId, flag);
        PsSfVendorMst psSfVendorMst = psSfVendorMstrepository.findRedirectKey(institution, caId, flag);
        return mapper.toDto(psSfVendorMst);
    }
}
