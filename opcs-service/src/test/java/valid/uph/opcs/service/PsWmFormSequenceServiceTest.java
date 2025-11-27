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
import valid.uph.opcs.entity.PsWmFormSequence;
import valid.uph.opcs.mapper.PsWmFormSequenceMapper;
import valid.uph.opcs.model.dto.PsWmFormSequenceDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WmFormSequenceRequest;
import valid.uph.opcs.repository.PsWmFormSequenceRepository;

/**
 * Unit Test Class for PsWmFormSequenceService.
 */
class PsWmFormSequenceServiceTest {

    @Mock
    private PsWmFormSequenceRepository repository;

    @Mock
    private PsWmFormSequenceMapper mapper;

    private TestablePsWmFormSequenceService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsWmFormSequenceService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        WmFormSequenceRequest request = new WmFormSequenceRequest();
        PsWmFormSequence expectedEntity = new PsWmFormSequence();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsWmFormSequence actualEntity = service.mapToEntity(request);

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
        PsWmFormSequence entity = new PsWmFormSequence();
        WmFormSequenceRequest request = new WmFormSequenceRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsWmFormSequence entity = new PsWmFormSequence();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        WmFormSequenceRequest request = new WmFormSequenceRequest();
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
        PsWmFormSequence entity = new PsWmFormSequence();
        PsWmFormSequenceDto expectedDto = new PsWmFormSequenceDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsWmFormSequenceDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsWmFormSequenceService
        extends valid.uph.opcs.service.impl.PsWmFormSequenceService {
        public TestablePsWmFormSequenceService(PsWmFormSequenceRepository repository,
                                               PsWmFormSequenceMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsWmFormSequence mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsWmFormSequence entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public Long getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsWmFormSequenceDto mapEntityToDto(PsWmFormSequence entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
