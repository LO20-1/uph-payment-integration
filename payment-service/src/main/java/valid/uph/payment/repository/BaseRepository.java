package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

/**
 * Base repository interface.
 */
@Repository
@NoRepositoryBean
public interface BaseRepository<T, I> extends JpaRepository<T, I> {

}
