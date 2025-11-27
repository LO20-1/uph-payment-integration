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
import valid.uph.opcs.entity.PsStdntCarTerm;
import valid.uph.opcs.mapper.PsStdntCarTermMapper;
import valid.uph.opcs.model.dto.PsStdntCarTermDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.StdntCarTermRequest;
import valid.uph.opcs.repository.PsStdntCarTermRepository;

/**
 * Unit Test Class for PsStdntCarTermService.
 */
class PsStdntCarTermServiceTest {

    @Mock
    private PsStdntCarTermRepository repository;

    @Mock
    private PsStdntCarTermMapper mapper;

    private TestablePsStdntCarTermService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsStdntCarTermService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        StdntCarTermRequest request = new StdntCarTermRequest();
        PsStdntCarTerm expectedEntity = new PsStdntCarTerm();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsStdntCarTerm actualEntity = service.mapToEntity(request);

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
        PsStdntCarTerm entity = new PsStdntCarTerm();
        StdntCarTermRequest request = new StdntCarTermRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsStdntCarTerm entity = new PsStdntCarTerm();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        StdntCarTermRequest request = new StdntCarTermRequest();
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
        PsStdntCarTerm entity = new PsStdntCarTerm();
        PsStdntCarTermDto expectedDto = new PsStdntCarTermDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsStdntCarTermDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsStdntCarTermService
        extends valid.uph.opcs.service.impl.PsStdntCarTermService {
        public TestablePsStdntCarTermService(PsStdntCarTermRepository repository,
                                             PsStdntCarTermMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsStdntCarTerm mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsStdntCarTerm entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsStdntCarTermDto mapEntityToDto(PsStdntCarTerm entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
