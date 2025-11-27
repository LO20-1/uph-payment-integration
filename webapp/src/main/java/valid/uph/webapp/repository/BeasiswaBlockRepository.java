package valid.uph.webapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import valid.uph.webapp.model.BeasiswaBlock;
import valid.uph.webapp.model.request.BeasiswaBlockFilterRequest;

public interface BeasiswaBlockRepository extends JpaRepository<BeasiswaBlock, String>, JpaSpecificationExecutor<BeasiswaBlock> {

    @Query(value = """
        SELECT * FROM beasiswa_block
        WHERE (:#{#request.studentId} = '%%' OR student_id LIKE :#{#request.studentId})
        """, nativeQuery = true)
    Page<BeasiswaBlock> findByFilter(@Param("request") BeasiswaBlockFilterRequest request, Pageable pageable);
}
