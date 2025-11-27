package valid.uph.webapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.webapp.model.MatrixCaAreaProg;
import valid.uph.webapp.model.key.MatrixCaAreaProgId;
import valid.uph.webapp.model.request.MatrixCaAreaProgFilterRequest;

@Repository
public interface MatrixCaAreaProgRepository extends JpaRepository<MatrixCaAreaProg, MatrixCaAreaProgId>, JpaSpecificationExecutor<MatrixCaAreaProg> {

    @Query(value = """
        SELECT * 
        FROM matrix_ca_area_prog  
        WHERE 
            (ca_id LIKE :#{#request.field} OR area_code LIKE :#{#request.field} OR acad_prog LIKE :#{#request.field} OR :#{#request.field} IS NULL)
            AND
            (:#{#request.beginEffectiveDate} IS NULL OR 
            begin_effective_date >=  CAST(:#{#request.beginEffectiveDate} AS DATE)) 
            AND 
            (:#{#request.endEffectiveDate} IS NULL OR 
            end_effective_date <= CAST(:#{#request.endEffectiveDate} AS DATE))
    """, nativeQuery = true)
    Page<MatrixCaAreaProg> getFiltered(
        @Param("request") MatrixCaAreaProgFilterRequest request, 
        Pageable pageable
    );

    @Query(value = """
        select * 
        from matrix_ca_area_prog
        where 
            acad_prog = :acadProg
            AND area_code = :areaCode
            AND ca_id = :caId
    """, nativeQuery = true)
    MatrixCaAreaProg findByCaIdAreaProg(@Param("caId") String caId, @Param("areaCode") String areaCode, @Param("acadProg") String acadProg);
}
