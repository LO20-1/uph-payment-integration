package valid.uph.opcs.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import valid.uph.opcs.model.request.BaseRequest;
import valid.uph.opcs.repository.BaseRepository;
import valid.uph.opcs.service.GenericService;

/**
 * Base service implementation to handle basic CRUD operations with dynamic mapping.
 */
@Service
@Slf4j
public abstract class BaseService<T, D, R extends BaseRequest, M, I>
    implements GenericService<D, R, I> {

    protected final BaseRepository<T, I> repository;

    protected final M mapper;
    protected final Class<T> entityClass;
    protected BaseService(BaseRepository<T, I> repository, M mapper, Class<T> entityClass) {
        this.repository = repository;
        this.mapper = mapper;
        this.entityClass = entityClass;
    }

    @Override
    public D create(R request) {
        T entity = mapToEntity(request);
        T savedEntity = repository.save(entity);
        log.info("Saving data to {}", entityClass.getSimpleName());
        return convertToDto(savedEntity);
    }

    @Override
    public List<D> update(I id, R request) {
        List<T> entitiesToBeUpdated = repository.findByIdentity(id);

        if (entitiesToBeUpdated.isEmpty()) {
            throw new IllegalArgumentException("Entity not found");
        }

        List<D> updatedList = new ArrayList<>();
        for (T entity : entitiesToBeUpdated) {
            updateEntityFromRequest(entity, request);
            updatedList.add(convertToDto(entity));
        }

        
        log.info("updateting data on table {} - {}", entityClass.getSimpleName(), entitiesToBeUpdated);
        repository.saveAll(entitiesToBeUpdated);
        return updatedList;
    }

    @Override
    public List<D> delete(I id) {
        List<T> entitiesToBeDeleted = repository.findByIdentity(id);

        if (entitiesToBeDeleted.isEmpty()) {
            throw new IllegalArgumentException("Entity not found");
        }
        log.info("deleteting data on table {} - {}", entityClass.getSimpleName(), entitiesToBeDeleted);
        repository.deleteAll(entitiesToBeDeleted);

        List<D> deletedList = new ArrayList<>();
        for (T entity : entitiesToBeDeleted) {
            deletedList.add(convertToDto(entity));
        }

        return deletedList;
    }

    @Override
    public List<D> getByIdentity(I id) {
        log.info("retriving data from table {}, with id {}", entityClass.getSimpleName(), id);
        List<T> entityList = repository.findByIdentity(id);
        List<D> dtoList = new ArrayList<>();
        for (T entity : entityList) {
            dtoList.add(convertToDto(entity));
        }
        log.info("data retrived: {}", dtoList);
        return dtoList;
    }

    @Override
    public List<D> getAll() {
        log.info("retriving all data from table {}", entityClass.getSimpleName());
        List<T> entities = repository.findAll();
        List<D> dtoList = new ArrayList<>();
        for (T entity : entities) {
            dtoList.add(convertToDto(entity));
        }
        log.info("data retrived: {}", dtoList);
        return dtoList;
    }

    protected abstract T mapToEntity(R request);

    protected abstract void updateEntityFromRequest(T entity, R request);

    protected D convertToDto(T entity) {
        return mapEntityToDto(entity);
    }

    protected abstract D mapEntityToDto(T entity);

    protected abstract I getEntityId(R request);
}
