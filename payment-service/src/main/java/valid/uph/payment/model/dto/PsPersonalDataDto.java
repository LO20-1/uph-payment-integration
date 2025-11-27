package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsPersonalData entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsPersonalDataDto {

    private String emplid;
    private String countryNmFormat;
    private String name;
    private String nameInitials;
    private String namePrefix;
    private String nameSuffix;
    private String nameRoyalPrefix;
    private String nameRoyalSuffix;
    private String nameTitle;
    private String lastNameSrch;
    private String firstNameSrch;
    private String lastName;
    private String firstName;
    private String middleName;
    private String secondLastName;
    private String secondLastSrch;
    private String nameAc;
    private String prefFirstName;
    private String partnerLastName;
    private String partnerRoyPrefix;
    private String lastNamePrefNld;
    private String nameDisplay;
    private String nameFormal;
    private String country;
    private String address1;
    private String address2;
    private String address3;
    private String address4;
    private String city;
    private String num1;
    private String num2;
    private String houseType;
    private String addrField1;
    private String addrField2;
    private String addrField3;
    private String county;
    private String state;
    private String postal;
    private String geoCode;
    private String inCityLimit;
    private String sex;
    private String marStatus;
    private LocalDateTime marStatusDate;
    private LocalDateTime birthDate;
    private String birthPlace;
    private String birthCountry;
    private String birthState;
    private LocalDateTime dtOfDeath;
    private String highestEducLvl;
    private String ftStudent;
    private String langCd;
    private String alterEmplid;
    private String address1Ac;
    private String address2Ac;
    private String address3Ac;
    private String cityAc;
    private String countryOther;
    private String address1Other;
    private String address2Other;
    private String address3Other;
    private String address4Other;
    private String cityOther;
    private String countyOther;
    private String stateOther;
    private String postalOther;
    private String num1Other;
    private String num2Other;
    private String houseTypeOther;
    private String addrField1Other;
    private String addrField2Other;
    private String addrField3Other;
    private String inCityLmtOther;
    private String geoCodeOther;
    private String countryCode;
    private String phone;
    private String extension;
    private String vaBenefit;
    private String campusId;
    private String deathCertifNbr;
    private String ferpa;
    private String placeOfDeath;
    private String usWorkEligibility;
    private String militaryStatus;
    private String citizenProof1;
    private String citizenProof2;
    private LocalDateTime medicareEntldDt;
    private String honsekiJpn;
    private String militaryStatIta;
    private String militaryTypeIta;
    private String immunizFax;
    private String immunizEmail;
    private String livingStatus;
    private String fax;
    private String homePhone;
    private String cellPhone;
    private String emergPhone;
    private String primaryPhone;
    private String mailState;
    private String mailCountry;
    private String mailPostal;
    private String emergRelationship;
    private String emergFirstName;
    private String emergLastName;
    private String emergAddress1;
    private String emergAddress2;
    private String emergAddress3;
    private String emergCity;
    private String emergCounty;
    private String emergState;
}
