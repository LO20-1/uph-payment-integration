package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * MST_UPH entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "MST_UPH")
public class MstUph {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MST_UPH", nullable = false)
    private Integer idMstUph;

    @Column(name = "AKTIF", nullable = false, columnDefinition = "bit DEFAULT 0")
    private Boolean aktif;

    @Column(name = "THN_AKD", length = 4
        , columnDefinition = "char(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnAkd;

    @Column(name = "SEM_AKD")
    private Byte semAkd;

    @Column(name = "THN_SKS", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnSks;

    @Column(name = "THN_REG", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnReg;

    @Column(name = "THN_BPP", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnBpp;

    @Column(name = "NM_UNIV", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'UNIVERSITAS PELITA HARAPAN'")
    private String nmUniv;

    @Column(name = "AL_UNIV", length = 255
        , columnDefinition = "varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'KARAWACI'")
    private String alUniv;

    @Column(name = "NM_REKTOR", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Jonathan L. Parapak, M.Eng.Sc.'")
    private String nmRektor;

    @Column(name = "NM_DIR", length = 100
        , columnDefinition = "varchar(100) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Drs. Demson R.H. Goeltom,M.Pd'")
    private String nmDir;

    @Column(name = "NM_PR1", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Prof. Dr. John E. Batubara'")
    private String nmPr1;

    @Column(name = "NM_PR2", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String nmPr2;

    @Column(name = "NM_PR3", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String nmPr3;

    @Column(name = "NM_PR4", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String nmPr4;

    @Column(name = "NM_PR5", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String nmPr5;

    @Column(name = "TGL_AW_NILAI_UTS")
    private LocalDateTime tglAwNilaiUts;

    @Column(name = "TGL_AK_NILAI_UTS")
    private LocalDateTime tglAkNilaiUts;

    @Column(name = "TGL_AW_NILAI_UAS")
    private LocalDateTime tglAwNilaiUas;

    @Column(name = "TGL_AK_NILAI_UAS")
    private LocalDateTime tglAkNilaiUas;

    @Column(name = "TGL_BTS_BT_MHS")
    private LocalDateTime tglBtsBtMhs;

    @Column(name = "TGL_BTS_BT_ADAK")
    private LocalDateTime tglBtsBtAdak;

    @Column(name = "KD_PTI_KOP", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 31034")
    private String kdPtiKop;

    @Column(name = "KD_YYS", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 1031034")
    private String kdYys;

    @Column(name = "EMAIL", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'infomhs@uph.edu'")
    private String email;

    @Column(name = "WEBSITE", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'www.uph.edu'")
    private String website;

    @Column(name = "TGL_BTS_SYR_MK")
    private LocalDateTime tglBtsSyrMk;

    @Column(name = "TGL_BTS_JAD_UJI")
    private LocalDateTime tglBtsJadUji;

    @Column(name = "TGL_BTS_JAD_FK")
    private LocalDateTime tglBtsJadFk;

    @Column(name = "JudulReport", length = 255
        , columnDefinition = "varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String judulReport;

    @Column(name = "Tanggal_Batas_Bayar_Semester")
    private LocalDateTime tanggalBatasBayarSemester;

    @Column(name = "Tanggal_Batas_Bobot")
    private LocalDateTime tanggalBatasBobot;

    @Column(name = "Maks_OpenClass")
    private Integer maksOpenClass;
}
