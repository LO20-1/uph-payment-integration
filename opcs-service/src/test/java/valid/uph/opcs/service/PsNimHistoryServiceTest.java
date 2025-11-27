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
import valid.uph.opcs.entity.PsNimHistory;
import valid.uph.opcs.mapper.PsNimHistoryMapper;
import valid.uph.opcs.model.dto.PsNimHistoryDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.NimHistoryRequest;
import valid.uph.opcs.repository.PsNimHistoryRepository;

/**
 * Unit Test Class for PsNimHistoryService.
 */
class PsNimHistoryServiceTest {

    @Mock
    private PsNimHistoryRepository repository;

    @Mock
    private PsNimHistoryMapper mapper;

    private TestablePsNimHistoryService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsNimHistoryService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        NimHistoryRequest request = new NimHistoryRequest();
        PsNimHistory expectedEntity = new PsNimHistory();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsNimHistory actualEntity = service.mapToEntity(request);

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
        PsNimHistory entity = new PsNimHistory();
        NimHistoryRequest request = new NimHistoryRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsNimHistory entity = new PsNimHistory();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        NimHistoryRequest request = new NimHistoryRequest();
        request.setBusinessUnit("BU123");

        String entityId = service.getEntityId(request);

        assertEquals("BU123", entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsNimHistory entity = new PsNimHistory();
        PsNimHistoryDto expectedDto = new PsNimHistoryDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsNimHistoryDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsNimHistoryService
        extends valid.uph.opcs.service.impl.PsNimHistoryService {
        public TestablePsNimHistoryService(PsNimHistoryRepository repository,
                                           PsNimHistoryMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsNimHistory mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsNimHistory entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsNimHistoryDto mapEntityToDto(PsNimHistory entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
