package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import valid.uph.opcs.entity.PsEmailAddresses;
import valid.uph.opcs.mapper.PsEmailAddressMapper;
import valid.uph.opcs.model.dto.PsEmailAddressDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.EmailAddressesRequest;
import valid.uph.opcs.repository.PsEmailAddressRepository;

@Slf4j
@Service
public class PsSfEmailService
    extends
    BaseService<PsEmailAddresses, PsEmailAddressDto, BaseRequest, PsEmailAddressMapper, String> {

    private final PsEmailAddressRepository psEmailAddressrepository;

    public PsSfEmailService(PsEmailAddressRepository repository, PsEmailAddressMapper mapper) {
        super(repository, mapper, PsEmailAddresses.class);
        this.psEmailAddressrepository = repository;
    }

    @Override
    protected PsEmailAddresses mapToEntity(BaseRequest request) {
        if (request instanceof EmailAddressesRequest emailAddressesRequest) {
            log.info("Mapping to entity from request: {}", emailAddressesRequest);
            return mapper.toEntity(emailAddressesRequest);
        }
        throw new IllegalArgumentException("Invalid request type for create operation");
    }

    @Override
    protected void updateEntityFromRequest(PsEmailAddresses entity, BaseRequest request) {
        log.info("Updating entity from table {}", entityClass.getSimpleName());
        if (request instanceof EmailAddressesRequest emailAddressesRequest) {
            log.info("Data to be updated: {}", emailAddressesRequest);
            mapper.toUpdate(entity, emailAddressesRequest);
        } else {
            throw new IllegalArgumentException("Invalid request type for update operation");
        }
    }

    @Override
    protected PsEmailAddressDto mapEntityToDto(PsEmailAddresses entity) {
        return mapper.toDto(entity);
    }

    @Override
    protected String getEntityId(BaseRequest request) {
        log.info("Retrieving ID from: {}", request);
        if (request instanceof EmailAddressesRequest emailAddressesRequest) {
            String id = emailAddressesRequest.getEmplid();
            log.info("ID: {}", id);
            return id;
        }
        throw new IllegalArgumentException("Unsupported request type for retrieving entity ID");
    }

    public List<PsEmailAddressDto> findEmailById(String prefFlag, String emplid) {
        log.info("Retrieving emails by emplid: {} and prefFlag: {}", emplid, prefFlag);
        List<PsEmailAddresses> emailAddressesList = psEmailAddressrepository.findByIdAndFlag(emplid, prefFlag);
        List<PsEmailAddressDto> emailAddressDtoList = new ArrayList<>();

        for (PsEmailAddresses entity : emailAddressesList) {
            emailAddressDtoList.add(mapper.toDto(entity));
        }

        log.info("Email data retrieved: {}", emailAddressDtoList);
        return emailAddressDtoList;
    }
}
