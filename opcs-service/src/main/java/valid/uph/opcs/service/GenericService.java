package valid.uph.opcs.service;

import java.util.List;

/**
 * Generic service interface to define common CRUD operations.
 */
public interface GenericService<D, R, I> {

    /**
     * Create a new entity.
     *
     * @param request The entity to create.
     * @return The created entity as a DTO.
     */
    D create(R request);

    /**
     * Update an existing entity.
     *
     * @param request The request object containing the data to update.
     * @return A list of updated entities as DTOs.
     */
    List<D> update(I id, R request);

    /**
     * Delete an entity by its ID.
     *
     * @param id The id of the entity to delete.
     * @return A list of deleted entities as DTOs.
     */
    List<D> delete(I id);

    /**
     * Get all entities.
     *
     * @return A list of all entities as DTOs.
     */
    List<D> getAll();

    /**
     * Get all entities by id.
     *
     * @return A list of all entities as DTOs.
     */
    List<D> getByIdentity(I id);
}
