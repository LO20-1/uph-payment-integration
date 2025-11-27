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
import valid.uph.opcs.entity.PsUSfWpExclude;
import valid.uph.opcs.mapper.PsUsfWpExcludeMapper;
import valid.uph.opcs.model.dto.PsUsfWpExcludeDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.WpExcludeRequest;
import valid.uph.opcs.repository.PsUsfWpExcludeRepository;

/**
 * Unit Test Class for PsUsfWpExcludeService.
 */
class PsUsfWpExcludeServiceTest {

    @Mock
    private PsUsfWpExcludeRepository repository;

    @Mock
    private PsUsfWpExcludeMapper mapper;

    private TestablePsUsfWpExcludeService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsUsfWpExcludeService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        WpExcludeRequest request = new WpExcludeRequest();
        PsUSfWpExclude expectedEntity = new PsUSfWpExclude();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsUSfWpExclude actualEntity = service.mapToEntity(request);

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
        PsUSfWpExclude entity = new PsUSfWpExclude();
        WpExcludeRequest request = new WpExcludeRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsUSfWpExclude entity = new PsUSfWpExclude();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        WpExcludeRequest request = new WpExcludeRequest();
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
        PsUSfWpExclude entity = new PsUSfWpExclude();
        PsUsfWpExcludeDto expectedDto = new PsUsfWpExcludeDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsUsfWpExcludeDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsUsfWpExcludeService
        extends valid.uph.opcs.service.impl.PsUsfWpExcludeService {
        public TestablePsUsfWpExcludeService(PsUsfWpExcludeRepository repository,
                                             PsUsfWpExcludeMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsUSfWpExclude mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsUSfWpExclude entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsUsfWpExcludeDto mapEntityToDto(PsUSfWpExclude entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
