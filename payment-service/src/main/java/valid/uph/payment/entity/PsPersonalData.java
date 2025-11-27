package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PSPersonalData entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_PERSONAL_DATA", schema = "SYSADM")
public class PsPersonalData {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "COUNTRY_NM_FORMAT", length = 3)
    private String countryNmFormat;

    @Column(name = "NAME", length = 50)
    private String name;

    @Column(name = "NAME_INITIALS", length = 6)
    private String nameInitials;

    @Column(name = "NAME_PREFIX", length = 4)
    private String namePrefix;

    @Column(name = "NAME_SUFFIX", length = 15)
    private String nameSuffix;

    @Column(name = "NAME_ROYAL_PREFIX", length = 15)
    private String nameRoyalPrefix;

    @Column(name = "NAME_ROYAL_SUFFIX", length = 15)
    private String nameRoyalSuffix;

    @Column(name = "NAME_TITLE", length = 30)
    private String nameTitle;

    @Column(name = "LAST_NAME_SRCH", length = 30)
    private String lastNameSrch;

    @Column(name = "FIRST_NAME_SRCH", length = 30)
    private String firstNameSrch;

    @Column(name = "LAST_NAME", length = 30)
    private String lastName;

    @Column(name = "FIRST_NAME", length = 30)
    private String firstName;

    @Column(name = "MIDDLE_NAME", length = 30)
    private String middleName;

    @Column(name = "SECOND_LAST_NAME", length = 30)
    private String secondLastName;

    @Column(name = "SECOND_LAST_SRCH", length = 30)
    private String secondLastSrch;

    @Column(name = "NAME_AC", length = 50)
    private String nameAc;

    @Column(name = "PREF_FIRST_NAME", length = 30)
    private String prefFirstName;

    @Column(name = "PARTNER_LAST_NAME", length = 30)
    private String partnerLastName;

    @Column(name = "PARTNER_ROY_PREFIX", length = 15)
    private String partnerRoyPrefix;

    @Column(name = "LAST_NAME_PREF_NLD", length = 1)
    private String lastNamePrefNld;

    @Column(name = "NAME_DISPLAY", length = 50)
    private String nameDisplay;

    @Column(name = "NAME_FORMAL", length = 60)
    private String nameFormal;

    @Column(name = "COUNTRY", length = 3)
    private String country;

    @Column(name = "ADDRESS1", length = 55)
    private String address1;

    @Column(name = "ADDRESS2", length = 55)
    private String address2;

    @Column(name = "ADDRESS3", length = 55)
    private String address3;

    @Column(name = "ADDRESS4", length = 55)
    private String address4;

    @Column(name = "CITY", length = 30)
    private String city;

    @Column(name = "NUM1", length = 6)
    private String num1;

    @Column(name = "NUM2", length = 6)
    private String num2;

    @Column(name = "HOUSE_TYPE", length = 2)
    private String houseType;

    @Column(name = "ADDR_FIELD1", length = 2)
    private String addrField1;

    @Column(name = "ADDR_FIELD2", length = 4)
    private String addrField2;

    @Column(name = "ADDR_FIELD3", length = 4)
    private String addrField3;

    @Column(name = "COUNTY", length = 30)
    private String county;

    @Column(name = "STATE", length = 6)
    private String state;

    @Column(name = "POSTAL", length = 12)
    private String postal;

    @Column(name = "GEO_CODE", length = 11)
    private String geoCode;

    @Column(name = "IN_CITY_LIMIT", length = 1)
    private String inCityLimit;

    @Column(name = "SEX", length = 1)
    private String sex;

    @Column(name = "MAR_STATUS", length = 1)
    private String marStatus;

    @Column(name = "MAR_STATUS_DT")
    private LocalDateTime marStatusDate;

    @Column(name = "BIRTHDATE")
    private LocalDateTime birthDate;

    @Column(name = "BIRTHPLACE", length = 30)
    private String birthPlace;

    @Column(name = "BIRTHCOUNTRY", length = 3)
    private String birthCountry;

    @Column(name = "BIRTHSTATE", length = 6)
    private String birthState;

    @Column(name = "DT_OF_DEATH")
    private LocalDateTime dtOfDeath;

    @Column(name = "HIGHEST_EDUC_LVL", length = 2)
    private String highestEducLvl;

    @Column(name = "FT_STUDENT", length = 1)
    private String ftStudent;

    @Column(name = "LANG_CD", length = 3)
    private String langCd;

    @Column(name = "ALTER_EMPLID", length = 11)
    private String alterEmplid;

    @Column(name = "ADDRESS1_AC", length = 55)
    private String address1Ac;

    @Column(name = "ADDRESS2_AC", length = 55)
    private String address2Ac;

    @Column(name = "ADDRESS3_AC", length = 55)
    private String address3Ac;

    @Column(name = "CITY_AC", length = 30)
    private String cityAc;

    @Column(name = "COUNTRY_OTHER", length = 3)
    private String countryOther;

    @Column(name = "ADDRESS1_OTHER", length = 55)
    private String address1Other;

    @Column(name = "ADDRESS2_OTHER", length = 55)
    private String address2Other;

    @Column(name = "ADDRESS3_OTHER", length = 55)
    private String address3Other;

    @Column(name = "ADDRESS4_OTHER", length = 55)
    private String address4Other;

    @Column(name = "CITY_OTHER", length = 30)
    private String cityOther;

    @Column(name = "COUNTY_OTHER", length = 30)
    private String countyOther;

    @Column(name = "STATE_OTHER", length = 6)
    private String stateOther;

    @Column(name = "POSTAL_OTHER", length = 12)
    private String postalOther;

    @Column(name = "NUM1_OTHER", length = 6)
    private String num1Other;

    @Column(name = "NUM2_OTHER", length = 6)
    private String num2Other;

    @Column(name = "HOUSE_TYPE_OTHER", length = 2)
    private String houseTypeOther;

    @Column(name = "ADDR_FIELD1_OTHER", length = 2)
    private String addrField1Other;

    @Column(name = "ADDR_FIELD2_OTHER", length = 4)
    private String addrField2Other;

    @Column(name = "ADDR_FIELD3_OTHER", length = 4)
    private String addrField3Other;

    @Column(name = "IN_CITY_LMT_OTHER", length = 1)
    private String inCityLmtOther;

    @Column(name = "GEO_CODE_OTHER", length = 11)
    private String geoCodeOther;

    @Column(name = "COUNTRY_CODE", length = 3)
    private String countryCode;

    @Column(name = "PHONE", length = 24)
    private String phone;

    @Column(name = "EXTENSION", length = 6)
    private String extension;

    @Column(name = "VA_BENEFIT", length = 1)
    private String vaBenefit;

    @Column(name = "CAMPUS_ID", length = 16)
    private String campusId;

    @Column(name = "DEATH_CERTIF_NBR", length = 10)
    private String deathCertifNbr;

    @Column(name = "FERPA", length = 1)
    private String ferpa;

    @Column(name = "PLACE_OF_DEATH", length = 30)
    private String placeOfDeath;

    @Column(name = "US_WORK_ELIGIBILTY", length = 1)
    private String usWorkEligibility;

    @Column(name = "MILITARY_STATUS", length = 1)
    private String militaryStatus;

    @Column(name = "CITIZEN_PROOF1", length = 10)
    private String citizenProof1;

    @Column(name = "CITIZEN_PROOF2", length = 10)
    private String citizenProof2;

    @Column(name = "MEDICARE_ENTLD_DT")
    private LocalDateTime medicareEntldDt;

    @Column(name = "HONSEKI_JPN", length = 2)
    private String honsekiJpn;

    @Column(name = "MILITARY_STAT_ITA", length = 1)
    private String militaryStatIta;

    @Column(name = "MILITARY_TYPE_ITA", length = 1)
    private String militaryTypeIta;

    @Column(name = "MILITARY_RANK_ITA", length = 50)
    private String militaryRankIta;

    @Column(name = "MILITARY_END_ITA")
    private LocalDateTime militaryEndIta;

    @Column(name = "ENTRY_DT_FRA")
    private LocalDateTime entryDtFra;

    @Column(name = "MILIT_SITUATN_FRA", length = 3, nullable = false)
    private String militarySituationFra;

    @Column(name = "CPAMID", length = 6, nullable = false)
    private String cpamid;

    @Column(name = "BILINGUALISM_CODE", length = 1, nullable = false)
    private String bilingualismCode;

    @Column(name = "HEALTH_CARE_NBR", length = 12, nullable = false)
    private String healthCareNbr;

    @Column(name = "HEALTH_CARE_STATE", length = 6, nullable = false)
    private String healthCareState;

    @Column(name = "MILIT_SITUATN_ESP", length = 3, nullable = false)
    private String militSituationEsp;

    @Column(name = "SOC_SEC_AFF_DT", length = 3)
    private String socSecAffDt;

    @Column(name = "MILITARY_STAT_GER", length = 1, nullable = false)
    private String militaryStatGer;

    @Column(name = "EXPCTD_MILITARY_DT")
    private LocalDateTime expctdMilitaryDt;

    @Column(name = "HR_RESPONSIBLE_ID", length = 11, nullable = false)
    private String hrResponsibleId;

    @Column(name = "SMOKER", length = 1, nullable = false)
    private String smoker;

    @Column(name = "SMOKER_DT")
    private LocalDateTime smokerDt;

    @Column(name = "GVT_CRED_MIL_SVCE", length = 4, nullable = false)
    private String gvtCredMilSvce;

    @Column(name = "GVT_MILITARY_COMP", length = 1, nullable = false)
    private String gvtMilitaryComp;

    @Column(name = "GVT_MIL_GRADE", length = 3, nullable = false)
    private String gvtMilitaryGrade;

    @Column(name = "GVT_MIL_RESRVE_CAT", length = 1, nullable = false)
    private String gvtMilResrveCat;

    @Column(name = "GVT_MIL_SEP_RET", length = 1, nullable = false)
    private String gvtMilSepRet;

    @Column(name = "GVT_MIL_SVCE_END")
    private LocalDateTime gvtMilSvceEnd;

    @Column(name = "GVT_MIL_SVCE_START")
    private LocalDateTime gvtMilSvceStart;

    @Column(name = "GVT_MIL_VERIFY", length = 1, nullable = false)
    private String gvtMilVerify;

    @Column(name = "GVT_PAR_NBR_LAST", nullable = false)
    private Long gvtParNbrLast;

    @Column(name = "GVT_UNIF_SVC_CTR", length = 1, nullable = false)
    private String gvtUnifSvcCtr;

    @Column(name = "GVT_VET_PREF_APPT", length = 1, nullable = false)
    private String gvtVetPrefAppt;

    @Column(name = "GVT_VET_PREF_RIF", length = 1, nullable = false)
    private String gvtVetPrefRif;

    @Column(name = "GVT_CHANGE_FLAG", length = 1, nullable = false)
    private String gvtChangeFlag;

    @Column(name = "GVT_DRAFT_STATUS", length = 1, nullable = false)
    private String gvtDraftStatus;

    @Column(name = "GVT_YR_ATTAINED")
    private LocalDateTime gvtYrAttained;

    @Column(name = "DISABLED_VET", length = 1, nullable = false)
    private String disabledVet;

    @Column(name = "DISABLED", length = 1, nullable = false)
    private String disabled;

    @Column(name = "GVT_DISABILITY_CD", length = 2, nullable = false)
    private String gvtDisabilityCd;

    @Column(name = "GRADE", length = 2, nullable = false)
    private String grade;

    @Column(name = "SAL_ADMIN_PLAN", length = 4, nullable = false)
    private String salAdminPlan;

    @Column(name = "GVT_CURR_AGCY_EMPL", length = 1, nullable = false)
    private String gvtCurrAgcyEmpl;

    @Column(name = "GVT_CURR_FED_EMPL", length = 1, nullable = false)
    private String gvtCurrFedEmpl;

    @Column(name = "GVT_HIGH_PAY_PLAN", length = 2, nullable = false)
    private String gvtHighPayPlan;

    @Column(name = "GVT_HIGH_GRADE", length = 3, nullable = false)
    private String gvtHighGrade;

    @Column(name = "GVT_PREV_AGCY_EMPL", length = 1, nullable = false)
    private String gvtPrevAgcyEmpl;

    @Column(name = "GVT_PREV_FED_EMPL", length = 1, nullable = false)
    private String gvtPrevFedEmpl;

    @Column(name = "GVT_SEP_INCENTIVE", length = 1, nullable = false)
    private String gvtSepIncentive;

    @Column(name = "GVT_SEP_INCENT_DT")
    private LocalDateTime gvtSepIncentDt;

    @Column(name = "GVT_TENURE", length = 1, nullable = false)
    private String gvtTenure;

    @Column(name = "GVT_PAY_PLAN", length = 2, nullable = false)
    private String gvtPayPlan;

    @Column(name = "BARG_UNIT", length = 4, nullable = false)
    private String bargUnit;

    @Column(name = "LASTUPDDTTM")
    private LocalDateTime lastupddttm;
}
