package valid.uph.opcs.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.opcs.entity.InquiryAcadProjection;

/**
 * DTO for PsSfInquiry and Acad prog entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InquiryAcadDto {

    private String emplid;

    private String campusId;

    private String acadCareer;

    private String acadProg;

    private String institution;

    private String admitTerm;

    private String strm;

    public InquiryAcadDto(InquiryAcadProjection projection) {
        this.emplid = projection.getEmplid();
        this.campusId = projection.getCampusId();
        this.acadCareer = projection.getAcadCareer();
        this.acadProg = projection.getAcadProg();
        this.institution = projection.getInstitution();
        this.admitTerm = projection.getAdmitTerm();
        this.strm = projection.getStrm();
    }
}