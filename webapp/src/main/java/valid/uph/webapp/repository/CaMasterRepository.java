package valid.uph.webapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.CaMaster;
import valid.uph.webapp.model.request.CaMasterFilterRequest;

@Repository
public interface CaMasterRepository extends JpaRepository<CaMaster, String>, JpaSpecificationExecutor<CaMaster> {

    @Query(value = """
        SELECT * 
        FROM ca_master  
        WHERE 
            (:#{#request.provider} IS NULL OR provider_id = :#{#request.provider}) 
            AND 
            (:#{#request.beginEffectiveDate} IS NULL OR 
            begin_effective_date >=  CAST(:#{#request.beginEffectiveDate} AS DATE)) 
            AND 
            (:#{#request.endEffectiveDate} IS NULL OR 
            end_effective_date <= CAST(:#{#request.endEffectiveDate} AS DATE))
    """, nativeQuery = true)
    Page<CaMaster> getFiltered(
        @Param("request") CaMasterFilterRequest request, 
        Pageable pageable
    );
}