package valid.uph.webapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.UphAreaMaster;
import valid.uph.webapp.model.request.UphAreaMasterFilterRequest;

@Repository
public interface UphAreaMasterRepository extends JpaRepository<UphAreaMaster, String>, JpaSpecificationExecutor<UphAreaMaster> {

    @Query(value = """
        SELECT * 
        FROM uph_area_master  
        WHERE 
            (:#{#request.beginEffectiveDate} IS NULL OR 
            begin_effective_date >=  CAST(:#{#request.beginEffectiveDate} AS DATE)) 
            AND 
            (:#{#request.endEffectiveDate} IS NULL OR 
            end_effective_date <= CAST(:#{#request.endEffectiveDate} AS DATE))
    """, nativeQuery = true)
    Page<UphAreaMaster> getFiltered(
        @Param("request") UphAreaMasterFilterRequest request, 
        Pageable pageable
    );
}
