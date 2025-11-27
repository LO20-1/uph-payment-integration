package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * ps_u_sf_epay_det entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "ps_u_sf_epay_det", schema = "SYSADM")
public class PsSfEpayDet {

    @Id
    @Column(name = "EMPLID")
    private String emplid;

    @Column(name = "BUSINESS_UNIT")
    private String businessUnit;

    @Column(name = "CAMPUS_ID")
    private String campusId;

    @Column(name = "ITEM_TYPE")
    private String itemType;

    @Column(name = "DESCR")
    private String descr;

    @Column(name = "U_SF_FA_AMT")
    private BigDecimal usfFaAmt;

    @Column(name = "DUE_DT")
    private LocalDateTime dueDate;
}
