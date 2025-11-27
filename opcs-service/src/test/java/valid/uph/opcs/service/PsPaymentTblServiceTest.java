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
import valid.uph.opcs.entity.PsPaymentTbl;
import valid.uph.opcs.mapper.PsPaymentTblMapper;
import valid.uph.opcs.model.dto.PsPaymentTblDto;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.model.request.PaymentRequest;
import valid.uph.opcs.repository.PsPaymentTblRepository;

/**
 * Unit Test Class for PsPaymentTblService.
 */
class PsPaymentTblServiceTest {

    @Mock
    private PsPaymentTblRepository repository;

    @Mock
    private PsPaymentTblMapper mapper;

    private TestablePsPaymentTblService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestablePsPaymentTblService(repository, mapper);
    }

    @Test
    void testMapToEntity_ValidRequest() {
        PaymentRequest request = new PaymentRequest();
        PsPaymentTbl expectedEntity = new PsPaymentTbl();
        when(mapper.toEntity(request)).thenReturn(expectedEntity);

        PsPaymentTbl actualEntity = service.mapToEntity(request);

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
        PsPaymentTbl entity = new PsPaymentTbl();
        PaymentRequest request = new PaymentRequest();
        doNothing().when(mapper).toUpdate(entity, request);

        service.updateEntityFromRequest(entity, request);

        verify(mapper).toUpdate(entity, request);
    }

    @Test
    void testUpdateEntityFromRequest_InvalidRequest() {
        PsPaymentTbl entity = new PsPaymentTbl();
        BaseRequest invalidRequest = mock(BaseRequest.class);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateEntityFromRequest(entity, invalidRequest));
    }

    @Test
    void testGetEntityId_ValidRequest() {
        PaymentRequest request = new PaymentRequest();
        request.setPaymentIdNbr(123L);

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
        PsPaymentTbl entity = new PsPaymentTbl();
        PsPaymentTblDto expectedDto = new PsPaymentTblDto();
        when(mapper.toDto(entity)).thenReturn(expectedDto);

        PsPaymentTblDto actualDto = service.mapEntityToDto(entity);

        assertEquals(expectedDto, actualDto);
        verify(mapper).toDto(entity);
    }

    private static class TestablePsPaymentTblService
        extends valid.uph.opcs.service.impl.PsPaymentTblService {
        public TestablePsPaymentTblService(PsPaymentTblRepository repository,
                                           PsPaymentTblMapper mapper) {
            super(repository, mapper);
        }

        @Override
        public PsPaymentTbl mapToEntity(BaseRequest request) {
            return super.mapToEntity(request);
        }

        @Override
        public void updateEntityFromRequest(PsPaymentTbl entity, BaseRequest request) {
            super.updateEntityFromRequest(entity, request);
        }

        @Override
        public Long getEntityId(BaseRequest request) {
            return super.getEntityId(request);
        }

        @Override
        public PsPaymentTblDto mapEntityToDto(PsPaymentTbl entity) {
            return super.mapEntityToDto(entity);
        }
    }
}
