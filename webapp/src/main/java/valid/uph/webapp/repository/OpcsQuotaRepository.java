package valid.uph.webapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.OpcsQuota;
import valid.uph.webapp.model.key.OpcsQuotaId;
import valid.uph.webapp.model.request.OpcsQuotaFilterRequest;

@Repository
public interface OpcsQuotaRepository extends JpaRepository<OpcsQuota, OpcsQuotaId>, JpaSpecificationExecutor<OpcsQuota> {

    @Query(value = """
        SELECT * 
        FROM opcs_kuota 
        WHERE 
            (:#{#filter.areaCode} IS NULL OR AREA_CODE = :#{#filter.areaCode})
            AND (:#{#filter.strm} IS NULL OR STRM = :#{#filter.strm})
        """, nativeQuery = true)
    Page<OpcsQuota> findFiltered(@Param("filter") OpcsQuotaFilterRequest filter, Pageable pageable);
}

