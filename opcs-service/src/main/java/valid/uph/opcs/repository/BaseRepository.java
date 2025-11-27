package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

/**
 * Base repository interface for common CRUD operations.
 */
@Repository
@NoRepositoryBean
public interface BaseRepository<T, I> extends JpaRepository<T, I> {

    List<T> findByIdentity(I id);
}
