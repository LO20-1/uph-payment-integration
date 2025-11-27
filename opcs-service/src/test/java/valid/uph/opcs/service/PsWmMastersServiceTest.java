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
import valid.uph.opcs.entity.PsWmMasters;
import valid.uph.opcs.mapper.PsWmMastersMapper;
import valid.uph.opcs.model.dto.PsWmMastersDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WmMastersRequest;
import valid.uph.opcs.repository.PsWmMastersRepository;

/**
 * Unit Test Class for PsWmMastersService.
 */
class PsWmMastersServiceTest {

    @Mock
    private PsWmMastersRepository repository;

    @Mock
    private PsWmMastersMapper mapper;

    private TestablePsWmMastersService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsWmMastersService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        WmMastersRequest request = new WmMastersRequest();
        PsWmMasters expectedEntity = new PsWmMasters();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsWmMasters actualEntity = service.mapToEntity(request);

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
        PsWmMasters entity = new PsWmMasters();
        WmMastersRequest request = new WmMastersRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsWmMasters entity = new PsWmMasters();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        WmMastersRequest request = new WmMastersRequest();
        request.setId(123L);

        Long entityId = service.getEntityId(request);

        assertEquals(123, entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsWmMasters entity = new PsWmMasters();
        PsWmMastersDto expectedDto = new PsWmMastersDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsWmMastersDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsWmMastersService
        extends valid.uph.opcs.service.impl.PsWmMastersService {
        public TestablePsWmMastersService(PsWmMastersRepository repository,
                                          PsWmMastersMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsWmMasters mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsWmMasters entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public Long getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsWmMastersDto mapEntityToDto(PsWmMasters entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
