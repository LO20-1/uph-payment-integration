package valid.uph.payment.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreditSuruchiContext {
        private String inquiryId;
        private String emplidParse;
        private String strm;
        private String caId;
        private String institution;
        private String studentId;
        private String acadProg;
        private String rc = "";
        private String ketItemRow1;
        private String ketItemRow2;
        private String ketItemRow3;
        private String ketItemRow4;
        private String ketItemRow5;
        private BigDecimal itemRow1;
        private BigDecimal itemRow2;
        private BigDecimal itemRow3;
        private BigDecimal itemRow4;
        private BigDecimal itemRow5;
        private String areaCode;
        private String areaName;
        private LocalDateTime sccRowAddDttm;
        private LocalDateTime lastSccRowAddDttm;
        private String emplid;
        private String curEmplid;
        private String campusId;
        private String emplidExclude;
        private BigDecimal sumPiutangAmt;
        private BigDecimal saldoPiutang;
        private BigDecimal totalPiutang;
        private BigDecimal feeTrxToStudent;
        private BigDecimal totalDenda;
        private BigDecimal trxAmount;
        private String trxTypeId;
        private String name;
        private Long thnMasuk;
        private Long thnAkd;
        private String semAkd;
        private String studentTypeId;
        private BigDecimal minTrxAmount;
        private BigDecimal byPassMinAmountTrx;
        private BigDecimal feeMinAmtTrxToStudent;
        private BigDecimal feeNormalAmtTrxToStudent;
        private Short screenLayoutId;
        private BigDecimal feeBaseTotal;
        private BigDecimal minTrxAmountCa;
        private BigDecimal maxTrxAmountCa;
    }
