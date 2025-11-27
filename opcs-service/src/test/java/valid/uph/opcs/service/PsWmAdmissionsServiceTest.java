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
import valid.uph.opcs.entity.PsWmAdmissions;
import valid.uph.opcs.mapper.PsWmAdmissionsMapper;
import valid.uph.opcs.model.dto.PsWmAdmissionsDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WmAdmissionRequest;
import valid.uph.opcs.repository.PsWmAdmissionsRepository;

/**
 * Unit Test Class for PsWmAdmissionsService.
 */
class PsWmAdmissionsServiceTest {

    @Mock
    private PsWmAdmissionsRepository repository;

    @Mock
    private PsWmAdmissionsMapper mapper;

    private TestablePsWmAdmissionsService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsWmAdmissionsService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        WmAdmissionRequest request = new WmAdmissionRequest();
        PsWmAdmissions expectedEntity = new PsWmAdmissions();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsWmAdmissions actualEntity = service.mapToEntity(request);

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
        PsWmAdmissions entity = new PsWmAdmissions();
        WmAdmissionRequest request = new WmAdmissionRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsWmAdmissions entity = new PsWmAdmissions();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        WmAdmissionRequest request = new WmAdmissionRequest();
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
        PsWmAdmissions entity = new PsWmAdmissions();
        PsWmAdmissionsDto expectedDto = new PsWmAdmissionsDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsWmAdmissionsDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsWmAdmissionsService
        extends valid.uph.opcs.service.impl.PsWmAdmissionsService {
        public TestablePsWmAdmissionsService(PsWmAdmissionsRepository repository,
                                             PsWmAdmissionsMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsWmAdmissions mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsWmAdmissions entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public Long getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsWmAdmissionsDto mapEntityToDto(PsWmAdmissions entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
