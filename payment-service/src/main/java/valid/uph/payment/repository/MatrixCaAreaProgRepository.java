package valid.uph.payment.repository;

import java.util.List;

import org.antlr.v4.runtime.atn.SemanticContext.AND;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.entity.MatrixCAAreaProg;
import valid.uph.payment.model.VariableMatrixCaAreaProg;

/**
 * Repository for MatrixCAAreaProg entity.
 */
@Repository
public interface MatrixCaAreaProgRepository extends BaseRepository<MatrixCAAreaProg, String> {

    @Query(value = """
        SELECT 
            mca.area_code, 
            uam.area_name 
        FROM Matrix_CA_Area_Prog mca 
        INNER JOIN UPH_Area_Master uam ON mca.area_code = uam.area_code 
        WHERE mca.ca_id = :caId 
        AND (:acadProg IS NULL OR mca.acad_prog = :acadProg) 
        AND uam.institution = :institution 
        AND getdate() BETWEEN mca.Begin_Effective_Date AND mca.End_Effective_Date 
        AND getdate() BETWEEN uam.Begin_Effective_Date AND uam.End_Effective_Date
        """, nativeQuery = true)
    List<AreaProjection> findAreaDetails(
        @Param("caId") String caId,
        @Param("acadProg") String acadProg,
        @Param("institution") String institution
    );

    @Query(value = """
        SELECT top 1
            A.Area_Code, 
            Area_Name, 
            A.sofi_code
        FROM 
            [Matrix_CA_Area_Prog] A
            INNER JOIN [UPH_Area_Master] B ON A.Area_Code=B.Area_Code 
        WHERE 
            A.CA_ID = :caId
            AND A.ACAD_PROG = :acadProg
            AND B.Institution = :institution
            AND getdate() between A.Begin_Effective_Date and A.End_Effective_Date
            AND getdate() between B.Begin_Effective_Date and B.End_Effective_Date
        """, nativeQuery = true)
    VariableMatrixCaAreaProg getVariablesFromMatrixCaAreaProg(
        @Param("caId") String caId,
        @Param("acadProg") String acadProg,
        @Param("institution") String institution
    );

    
    @Query(value = """
        SELECT TOP 1 sofi_code 
        from Matrix_CA_Area_Prog
	    WHERE
            CA_ID = :caId 
            AND area_code = :areaCode
        """, nativeQuery = true)
    String getSofiCodeByCaAndAreaCode(
        @Param("caId") String caId,
        @Param("areaCode") String areaCode
    );
}
