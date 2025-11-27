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
import valid.uph.opcs.entity.PsSfEpayInqry;
import valid.uph.opcs.mapper.PsSfEpayInqryMapper;
import valid.uph.opcs.model.dto.PsSfEpayInqryDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.EpayInquiryRequest;
import valid.uph.opcs.repository.PsSfEpayInqryRepository;

/**
 * Unit Test Class for PsSfEpayInqryService.
 */
class PsSfEpayInqryServiceTest {

    @Mock
    private PsSfEpayInqryRepository repository;

    @Mock
    private PsSfEpayInqryMapper mapper;

    private TestablePsSfEpayInqryService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsSfEpayInqryService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        EpayInquiryRequest request = new EpayInquiryRequest();
        PsSfEpayInqry expectedEntity = new PsSfEpayInqry();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsSfEpayInqry actualEntity = service.mapToEntity(request);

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
        PsSfEpayInqry entity = new PsSfEpayInqry();
        EpayInquiryRequest request = new EpayInquiryRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsSfEpayInqry entity = new PsSfEpayInqry();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        EpayInquiryRequest request = new EpayInquiryRequest();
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
        PsSfEpayInqry entity = new PsSfEpayInqry();
        PsSfEpayInqryDto expectedDto = new PsSfEpayInqryDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsSfEpayInqryDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsSfEpayInqryService
        extends valid.uph.opcs.service.impl.PsSfEpayInqryService {
        public TestablePsSfEpayInqryService(PsSfEpayInqryRepository repository,
                                            PsSfEpayInqryMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsSfEpayInqry mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsSfEpayInqry entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public String getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsSfEpayInqryDto mapEntityToDto(PsSfEpayInqry entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
