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
import valid.uph.opcs.entity.PsAdmApplProg;
import valid.uph.opcs.mapper.PsAdmApplProgMapper;
import valid.uph.opcs.model.dto.PsAdmApplProgDto;
import valid.uph.opcs.model.request.AdmApplProgRequest;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.PsAdmApplProgRepository;

/**
 * Unit Test Class for PsAdmApplProgService.
 */
class PsAdmApplProgServiceTest {

    @Mock
    private PsAdmApplProgRepository repository;

    @Mock
    private PsAdmApplProgMapper mapper;

    private TestablePsAdmApplProgService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsAdmApplProgService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        AdmApplProgRequest request = new AdmApplProgRequest();
        PsAdmApplProg expectedEntity = new PsAdmApplProg();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsAdmApplProg actualEntity = service.mapToEntity(request);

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
        PsAdmApplProg entity = new PsAdmApplProg();
        AdmApplProgRequest request = new AdmApplProgRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsAdmApplProg entity = new PsAdmApplProg();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        AdmApplProgRequest request = new AdmApplProgRequest();
        request.setEmplid("EMPLID456");

        String entityId = service.getEntityId(request);

        assertEquals("EMPLID456", entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsAdmApplProg entity = new PsAdmApplProg();
        PsAdmApplProgDto expectedDto = new PsAdmApplProgDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsAdmApplProgDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsAdmApplProgService
        extends valid.uph.opcs.service.impl.PsAdmApplProgService {
        public TestablePsAdmApplProgService(PsAdmApplProgRepository repository,
                                            PsAdmApplProgMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsAdmApplProg mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsAdmApplProg entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsAdmApplProgDto mapEntityToDto(PsAdmApplProg entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
