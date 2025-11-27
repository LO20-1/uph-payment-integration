package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Inquiry Header OCS entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Inquiry_Header_OCS")
public class InquiryHeaderOcs {

    @Id
    @Column(name = "Inquiry_ID", nullable = false, length = 30)
    private String inquiryId;

    @NotNull
    @Size(max = 15)
    @Column(name = "Student_Id", nullable = false, length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String studentId;

    @Size(max = 20)
    @Column(name = "EmplID", length = 20
        , columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String emplId;

    @Size(max = 20)
    @Column(name = "campus_id", length = 20
        , columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String campusId;

    @Size(max = 50)
    @Column(name = "nama", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String nama;

    @Size(max = 5)
    @Column(name = "JENJANG", length = 5
        , columnDefinition = "varchar(5) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String jenjang;

    @Size(max = 10)
    @Column(name = "Thn_Masuk", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnMasuk;

    @Size(max = 10)
    @Column(name = "Piutang_Sem", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String piutangSem;

    @Size(max = 10)
    @Column(name = "Piutang_Thn", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String piutangThn;

    @Size(max = 2)
    @Column(name = "Respon_Code", length = 2
        , columnDefinition = "varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String responCode;

    @Size(max = 10)
    @Column(name = "CA_ID", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String caId;

    @Column(name = "Trx_Amount", columnDefinition = "money")
    private BigDecimal trxAmount;

    @NotNull
    @Column(name = "Inquiry_Date", nullable = false)
    private LocalDateTime inquiryDate;

    @Size(max = 4)
    @Column(name = "THN_AKD", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnAkd;

    @Column(name = "SEM_AKD")
    private Long semAkd;

    @Column(name = "FLAG_UPDATE_KUOTA")
    private Integer flagUpdateKuota;

    @Size(max = 20)
    @Column(name = "ACAD_PROG", length = 20
        , columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String acadProg;

    @Size(max = 20)
    @Column(name = "STRM", length = 20
        , columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String strm;

    @Column(name = "scc_row_add_dttm")
    private LocalDateTime sccRowAddDttm;
}
