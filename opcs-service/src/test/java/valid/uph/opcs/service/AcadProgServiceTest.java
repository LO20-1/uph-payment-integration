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
import valid.uph.opcs.entity.PsAcadProg;
import valid.uph.opcs.mapper.PsAcadProgMapper;
import valid.uph.opcs.model.dto.PsAcadProgDto;
import valid.uph.opcs.model.request.AcadProgRequest;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.PsAcadProgRepository;

/**
 * Unit Test Class for PsAcadProgService.
 */
class AcadProgServiceTest {

    @Mock
    private PsAcadProgRepository repository;

    @Mock
    private PsAcadProgMapper mapper;

    private TestablePsAcadProgService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsAcadProgService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        AcadProgRequest request = new AcadProgRequest();
        PsAcadProg expectedEntity = new PsAcadProg();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsAcadProg actualEntity = service.mapToEntity(request);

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
        PsAcadProg entity = new PsAcadProg();
        AcadProgRequest request = new AcadProgRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsAcadProg entity = new PsAcadProg();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        AcadProgRequest request = new AcadProgRequest();
        request.setEmplid("EMPLID123");

        String entityId = service.getEntityId(request);

        assertEquals("EMPLID123", entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsAcadProg entity = new PsAcadProg();
        PsAcadProgDto expectedDto = new PsAcadProgDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsAcadProgDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsAcadProgService
        extends valid.uph.opcs.service.impl.PsAcadProgService {
        public TestablePsAcadProgService(PsAcadProgRepository repository, PsAcadProgMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsAcadProg mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsAcadProg entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsAcadProgDto mapEntityToDto(PsAcadProg entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
