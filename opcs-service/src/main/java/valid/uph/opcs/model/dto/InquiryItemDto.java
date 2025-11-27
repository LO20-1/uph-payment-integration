package valid.uph.opcs.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.opcs.entity.InquiryItemProjection;

/**
 * DTO for PsSfInquiry and PsItemTbl entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InquiryItemDto {
    private String emplid;

    private String campusId;

    private String name;

    private String acadCareer;

    private String acadYear;

    private String acadYearCl;

    private String itemType;

    private String itemNbr;

    private String descr;

    private String keyword1;

    private String keyword2;

    private String keyword3;

    private BigDecimal usfFaAmt;

    private LocalDateTime dueDt;

    private LocalDateTime sccRowAddDttm;

    public InquiryItemDto(InquiryItemProjection projection) {
        this.emplid = projection.getEmplid();
        this.campusId = projection.getCampusId();
        this.name = projection.getName();
        this.acadCareer = projection.getAcadCareer();
        this.acadYear = projection.getAcadYear();
        this.acadYearCl = projection.getAcadYearCl();
        this.itemType = projection.getItemType();
        this.itemNbr = projection.getItemNbr();
        this.descr = projection.getDescr();
        this.keyword1 = projection.getKeyword1();
        this.keyword2 = projection.getKeyword2();
        this.keyword3 = projection.getKeyword3();
        this.usfFaAmt = projection.getUsfFaAmt();
        this.dueDt = projection.getDueDt();
        this.sccRowAddDttm = projection.getSccRowAddDttm();
    }
}