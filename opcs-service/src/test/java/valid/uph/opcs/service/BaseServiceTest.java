package valid.uph.opcs.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.BaseRepository;
import valid.uph.opcs.service.impl.BaseService;

/**
 * Unit Test Class for BaseService.
 */
class BaseServiceTest {

    @Mock
    private BaseRepository<TestEntity, String> repository;

    @Mock
    private TestMapper mapper;

    private TestableBaseService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new TestableBaseService(repository, mapper);
    }

    @Test
    void testCreate() {
        BaseRequest request = mock(BaseRequest.class);
        TestEntity entity = new TestEntity();
        ObjectDto dto = new ObjectDto();

        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(dto);

        ObjectDto result = service.create(request);

        assertNotNull(result);
        assertEquals(dto, result);
    }

    @Test
    void testUpdate_EntityNotFound() {
        BaseRequest request = mock(BaseRequest.class);
        when(repository.findByIdentity("1")).thenReturn(Arrays.asList());

        assertThrows(IllegalArgumentException.class, () -> service.update("1", request));
    }

    @Test
    void testUpdate() {
        BaseRequest request = mock(BaseRequest.class);
        TestEntity entity = new TestEntity();
        ObjectDto dto = new ObjectDto();

        when(repository.findByIdentity("1")).thenReturn(Arrays.asList(entity));
        doNothing().when(mapper).updateEntityFromRequest(entity, request);
        when(mapper.toDto(entity)).thenReturn(dto);

        List<ObjectDto> result = service.update("1", request);

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testDelete_EntityNotFound() {
        when(repository.findByIdentity("1")).thenReturn(Arrays.asList());

        assertThrows(IllegalArgumentException.class, () -> service.delete("1"));
    }

    @Test
    void testDelete() {
        TestEntity entity = new TestEntity();
        ObjectDto dto = new ObjectDto();

        when(repository.findByIdentity("1")).thenReturn(Arrays.asList(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        List<ObjectDto> result = service.delete("1");

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetByIdentity() {
        TestEntity entity = new TestEntity();
        ObjectDto dto = new ObjectDto();

        when(repository.findByIdentity("1")).thenReturn(Arrays.asList(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        List<ObjectDto> result = service.getByIdentity("1");

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetAll() {
        TestEntity entity1 = new TestEntity();
        TestEntity entity2 = new TestEntity();
        ObjectDto dto = new ObjectDto();

        when(repository.findAll()).thenReturn(Arrays.asList(entity1, entity2));
        when(mapper.toDto(entity1)).thenReturn(dto);
        when(mapper.toDto(entity2)).thenReturn(dto);

        List<ObjectDto> result = service.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    // ==== Supporting classes ====

    private static class TestEntity {}

    private static class ObjectDto {}

    private interface TestMapper {
        TestEntity toEntity(BaseRequest request);

        void updateEntityFromRequest(TestEntity entity, BaseRequest request);

        ObjectDto toDto(TestEntity entity);
    }

    private static class TestableBaseService extends
        BaseService<TestEntity, ObjectDto, BaseRequest, TestMapper, String> {

        public TestableBaseService(BaseRepository<TestEntity, String> repository, TestMapper mapper) {
            super(repository, mapper, TestEntity.class);
        }

        @Override
        protected TestEntity mapToEntity(BaseRequest request) {
            return mapper.toEntity(request);
        }

        @Override
        protected void updateEntityFromRequest(TestEntity entity, BaseRequest request) {
            mapper.updateEntityFromRequest(entity, request);
        }

        @Override
        protected ObjectDto mapEntityToDto(TestEntity entity) {
            return mapper.toDto(entity);
        }

        @Override
        protected String getEntityId(BaseRequest request) {
            return "1";
        }
    }
}
