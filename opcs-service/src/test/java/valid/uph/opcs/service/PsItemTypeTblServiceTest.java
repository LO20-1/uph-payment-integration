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
import valid.uph.opcs.entity.PsItemTypeTbl;
import valid.uph.opcs.mapper.PsItemTypeTblMapper;
import valid.uph.opcs.model.dto.PsItemTypeTblDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.ItemTypeRequest;
import valid.uph.opcs.repository.PsItemTypeTblRepository;

/**
 * Service implementation for PsItemTypeTblService.
 */
class PsItemTypeTblServiceTest {

    @Mock
    private PsItemTypeTblRepository repository;

    @Mock
    private PsItemTypeTblMapper mapper;

    private TestablePsItemTypeTblService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsItemTypeTblService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        ItemTypeRequest request = new ItemTypeRequest();
        PsItemTypeTbl expectedEntity = new PsItemTypeTbl();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsItemTypeTbl actualEntity = service.mapToEntity(request);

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
        PsItemTypeTbl entity = new PsItemTypeTbl();
        ItemTypeRequest request = new ItemTypeRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsItemTypeTbl entity = new PsItemTypeTbl();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        ItemTypeRequest request = new ItemTypeRequest();
        request.setSetId("SETID123");

        String entityId = service.getEntityId(request);

        assertEquals("SETID123", entityId);
    }

    @Test
    void testGetEntityId_InvalidRequest() {
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class, () -> service.getEntityId(invalidRequest));
    }

    @Test
    void testMapEntityToDto() {
        PsItemTypeTbl entity = new PsItemTypeTbl();
        PsItemTypeTblDto expectedDto = new PsItemTypeTblDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsItemTypeTblDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsItemTypeTblService
        extends valid.uph.opcs.service.impl.PsItemTypeTblService {
        public TestablePsItemTypeTblService(PsItemTypeTblRepository repository,
                                            PsItemTypeTblMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsItemTypeTbl mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsItemTypeTbl entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsItemTypeTblDto mapEntityToDto(PsItemTypeTbl entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
