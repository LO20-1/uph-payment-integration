package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.TestEntity;

/**
 * Repository for Test entity.
 */
@Repository
public interface TestRepository extends JpaRepository<TestEntity, Long> {
}