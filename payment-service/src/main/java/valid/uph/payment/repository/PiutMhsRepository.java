package valid.uph.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.PiutMhs;

@Repository
public interface PiutMhsRepository extends BaseRepository<PiutMhs, Integer> {

    @Query(value = """
        SELECT p FROM Piutmhs p
        WHERE p.nim = :studentId
        """, nativeQuery = true)
    List<PiutMhs> getListByStudentId(
        @Param("studentId") String studentId
    );
}

