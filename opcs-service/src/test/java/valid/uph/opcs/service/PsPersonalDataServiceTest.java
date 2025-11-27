package valid.uph.opcs.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import valid.uph.opcs.entity.PsPersonalData;
import valid.uph.opcs.mapper.PsPersonalDataMapper;
import valid.uph.opcs.model.dto.PsPersonalDataDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.PersonalDataRequest;
import valid.uph.opcs.repository.PsPersonalDataRepository;

/**
 * Unit Test Class for PsPersonalDataService.
 */
class PsPersonalDataServiceTest {

    @Mock
    private PsPersonalDataRepository repository;

    @Mock
    private PsPersonalDataMapper mapper;

    private TestablePsPersonalDataService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsPersonalDataService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        PersonalDataRequest request = new PersonalDataRequest();
        PsPersonalData expectedEntity = new PsPersonalData();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsPersonalData actualEntity = service.mapToEntity(request);

        assertEquals(expectedEntity, actualEntity);
        verify(mapper).toEntity(request);
    }

    @Test
    void testMapToEntity_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.mapToEntity(invalidRequest));
    }

    @Test
    void testUpdateEntityFromRequest_ValidRequest() {
        PsPersonalData entity = new PsPersonalData();
        PersonalDataRequest request = new PersonalDataRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsPersonalData entity = new PsPersonalData();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        PersonalDataRequest request = new PersonalDataRequest();
        request.setEmplid("EMPL123");

        String entityId = service.getEntityId(request);

        assertEquals("EMPL123", entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsPersonalData entity = new PsPersonalData();
        PsPersonalDataDto expectedDto = new PsPersonalDataDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsPersonalDataDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsPersonalDataService
        extends valid.uph.opcs.service.impl.PsPersonalDataService {
        public TestablePsPersonalDataService(PsPersonalDataRepository repository,
                                             PsPersonalDataMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsPersonalData mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsPersonalData entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsPersonalDataDto mapEntityToDto(PsPersonalData entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
