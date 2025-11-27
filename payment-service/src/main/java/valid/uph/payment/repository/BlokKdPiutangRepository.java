package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.BlokKdPiutang;

/**
 * Repository for BlokKdPiutang entity.
 */
@Repository
public interface BlokKdPiutangRepository extends BaseRepository<BlokKdPiutang, String> {

    @Query("""
        SELECT b FROM BlokKdPiutang b WHERE b.kdPiut = :id
        """)
    List<BlokKdPiutang> findByIdentity(String id);
}
