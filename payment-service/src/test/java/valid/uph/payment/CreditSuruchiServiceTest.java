//package valid.uph.payment;
//
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.ArgumentMatchers.isNull;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.ArgumentMatchers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestTemplate;
//import valid.uph.payment.entity.AreaProjection;
//import valid.uph.payment.entity.CAFee;
//import valid.uph.payment.entity.InquiryHeaderOcs;
//import valid.uph.payment.entity.ScreenLayoutMasterSummary;
//import valid.uph.payment.entity.StudentCAScreenStrukLayout;
//import valid.uph.payment.entity.StudentTypeMaster;
//import valid.uph.payment.model.dto.InquiryItemDto;
//import valid.uph.payment.model.dto.PsAcadProgDto;
//import valid.uph.payment.model.dto.PsNimHistoryDto;
//import valid.uph.payment.model.dto.PsUsfWpExcludeDto;
//import valid.uph.payment.model.properties.CreditInquiryProperties;
//import valid.uph.payment.model.properties.OpcServiceProperties;
//import valid.uph.payment.model.properties.StudentCreditResult;
//import valid.uph.payment.repository.BlokKdPiutangRepository;
//import valid.uph.payment.repository.CaFeeRepository;
//import valid.uph.payment.repository.CreditBalanceRepository;
//import valid.uph.payment.repository.InquiryDetailOcsRepository;
//import valid.uph.payment.repository.InquiryHeaderOcs2Repository;
//import valid.uph.payment.repository.InquiryHeaderOcsRepository;
//import valid.uph.payment.repository.MatrixCaAreaProgRepository;
//import valid.uph.payment.repository.PaymentTrxRepository;
//import valid.uph.payment.repository.ScreenLayoutMasterRepository;
//import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
//import valid.uph.payment.repository.StudentTypeMasterRepository;
//import valid.uph.payment.service.impl.CreditSuruchiService;
//
//@ExtendWith(MockitoExtension.class)
//public class CreditSuruchiServiceTest {
//
//    @Mock
//    private RestTemplate restTemplate;
//
//    @Mock
//    private MatrixCaAreaProgRepository matrixCAAreaProgRepository;
//
//    @Mock
//    private BlokKdPiutangRepository blokKdPiutangRepository;
//
//    @Mock
//    private PaymentTrxRepository paymentTrxRepository;
//
//    @Mock
//    private StudentTypeMasterRepository studentTypeMasterRepository;
//
//    @Mock
//    private StudentCAScreenStrukLayoutRepository strukLayoutRepository;
//
//    @Mock
//    private InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
//
//    @Mock
//    private InquiryHeaderOcs2Repository inquiryHeaderOcs2Repository;
//
//    @Mock
//    private InquiryDetailOcsRepository inquiryDetailOcsRepository;
//
//    @Mock
//    private CreditBalanceRepository creditBalanceRepository;
//
//    @Mock
//    private ScreenLayoutMasterRepository screenLayoutMasterRepository;
//
//    @Mock
//    private CaFeeRepository caFeeRepository;
//
//    @Mock
//    private OpcServiceProperties opcServiceProperties;
//
//    @InjectMocks
//    private CreditSuruchiService service;
//
//    private CreditInquiryProperties properties;
//
//    @BeforeEach
//    void setUp() {
//        properties = new CreditInquiryProperties();
//        properties.setStudentId("01659230031");
//        properties.setCaId("000014");
//        properties.setChannelCode("5133");
//        properties.setInquiryDate(LocalDateTime.now());
//        properties.setEmplidParse("01659230031");
//        properties.setStrm("");
//        properties.setFlagUpdateKuota((short) 0);
//        properties.setInstitution("UPH");
//    }
//
//    @Test
//    void test_Success() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(new BigDecimal("6500000"));
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(new BigDecimal("2800000"));
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(new BigDecimal("800000"));
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        PsNimHistoryDto nimHistoryDto = new PsNimHistoryDto();
//        nimHistoryDto.setBusinessUnit("UPH");
//        nimHistoryDto.setFirstEmplid("01659230031");
//        nimHistoryDto.setURunNbrId(null);
//        nimHistoryDto.setPrevEmplid("00000095277");
//        nimHistoryDto.setCurrentEmplid("01659230031");
//        nimHistoryDto.setCampusId("2351210200");
//        nimHistoryDto.setLastUpdDttm(LocalDateTime.of(2023, 6, 19, 23, 24, 30));
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("10");
//        studentTypeMaster.setStudentTypeName("CAMA");
//        studentTypeMaster.setCheckLifeYearEntry(false);
//        studentTypeMaster.setLifeYearEntry(null);
//        studentTypeMaster.setMinTrxAmount(new BigDecimal(50000.0000));
//        studentTypeMaster.setMaxTrxAmount(new BigDecimal(999999999.0000));
//        studentTypeMaster.setByPassMinAmountTrx(BigDecimal.ZERO);
//        studentTypeMaster.setFeeMinAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setFeeNormalAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setBeginEffectiveDate(null);
//        studentTypeMaster.setEndEffectiveDate(null);
//
//        when(studentTypeMasterRepository.findForInquiry(any(), any(), any(), any())).thenReturn(
//            studentTypeMaster);
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("10");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 1);
//        layout.setStrukLayoutId((short) 1);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 1);
//        caFee.setCaTrxFee(new BigDecimal("4450.0000"));
//        caFee.setCaPaymentMethod((short) 1);
//        caFee.setFeeBaseTotal(new BigDecimal("5000.0000"));
//        caFee.setMinTrxNumber(BigDecimal.ZERO);
//        caFee.setMinTrxAmmount(new BigDecimal("50000.0000"));
//        caFee.setMaxTrxNumber(new BigDecimal("9999999"));
//        caFee.setMaxTrxAmmount(new BigDecimal("999999999.0000"));
//        caFee.setBeginEffectiveDate(null);
//        caFee.setEndEffectiveDate(null);
//
//        when(caFeeRepository.findByCaId(any())).thenReturn(List.of(caFee));
//
//        when(inquiryHeaderOcsRepository.getLatestInquiryId()).thenReturn(1L);
//
//
//        List<PsAcadProgDto> mockAcadProgDtoList = new ArrayList<>();
//
//        PsAcadProgDto acadProgDto = new PsAcadProgDto();
//        acadProgDto.setEmplid("01659230031");
//        acadProgDto.setAcadCareer("S2");
//        acadProgDto.setStdntCarNbr(0L);
//        acadProgDto.setEffdt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setEffseq(2L);
//        acadProgDto.setInstitution("UPH");
//        acadProgDto.setAcadProg("GR001");
//        acadProgDto.setProgStatus("AC");
//        acadProgDto.setProgAction("MATR");
//        acadProgDto.setActionDt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setProgReason(" ");
//        acadProgDto.setAdmitTerm("1231");
//        acadProgDto.setExpGradTerm(" ");
//        acadProgDto.setReqTerm("1231");
//        acadProgDto.setAcadLoadAppr("F");
//        acadProgDto.setCampus("UPHKC");
//
//        ResponseEntity<List<PsAcadProgDto>> acadProgDtoResponse =
//            ResponseEntity.ok(mockAcadProgDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/acadprog/acadprog-data-headerocs2/01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(acadProgDtoResponse);
//
//        InquiryHeaderOcs headerOcs = new InquiryHeaderOcs();
//        headerOcs.setInquiryId(1L);
//
//        when(inquiryHeaderOcsRepository.save(any())).thenReturn(headerOcs);
//
//        List<ScreenLayoutMasterSummary> finalResultMock = new ArrayList<>();
//
//        ScreenLayoutMasterSummary summary1 = new ScreenLayoutMasterSummary();
//        summary1.setRowNo((short) 1);
//        summary1.setDescRow("SPP");
//        summary1.setTrx(new BigDecimal("0.00"));
//
//        ScreenLayoutMasterSummary summary2 = new ScreenLayoutMasterSummary();
//        summary2.setRowNo((short) 2);
//        summary2.setDescRow("BPP POK+SKS");
//        summary2.setTrx(new BigDecimal("9300000.00"));
//
//        ScreenLayoutMasterSummary summary3 = new ScreenLayoutMasterSummary();
//        summary3.setRowNo((short) 3);
//        summary3.setDescRow("LAB/HER/DLL");
//        summary3.setTrx(new BigDecimal("800000.00"));
//
//        ScreenLayoutMasterSummary summary4 = new ScreenLayoutMasterSummary();
//        summary4.setRowNo((short) 4);
//        summary4.setDescRow("eBook");
//        summary4.setTrx(new BigDecimal("0.00"));
//
//        finalResultMock.add(summary1);
//        finalResultMock.add(summary2);
//        finalResultMock.add(summary3);
//        finalResultMock.add(summary4);
//
//        when(screenLayoutMasterRepository.findInquiryFinalResult2(any(), any())).thenReturn(
//            finalResultMock);
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("00", result.getRc());
//    }
//
//    @Test
//    void test_SuccessRecheckCurrentEmplidNotMatch() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(new BigDecimal("6500000"));
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(new BigDecimal("2800000"));
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(new BigDecimal("800000"));
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        PsNimHistoryDto nimHistoryDto = new PsNimHistoryDto();
//        nimHistoryDto.setBusinessUnit("UPH");
//        nimHistoryDto.setFirstEmplid("01659230032");
//        nimHistoryDto.setURunNbrId(null);
//        nimHistoryDto.setPrevEmplid("00000095277");
//        nimHistoryDto.setCurrentEmplid("01659230032");
//        nimHistoryDto.setCampusId("2351210200");
//        nimHistoryDto.setLastUpdDttm(LocalDateTime.of(2023, 6, 19, 23, 24, 30));
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//
//        List<PsUsfWpExcludeDto> mockWpExcludeDtoList = new ArrayList<>();
//
//        PsUsfWpExcludeDto wpExclude = new PsUsfWpExcludeDto();
//        wpExclude.setEmplid("01659230031");
//
//        mockWpExcludeDtoList.add(wpExclude);
//
//        ResponseEntity<List<PsUsfWpExcludeDto>> wpExcludeDtoResponse =
//            ResponseEntity.ok(mockWpExcludeDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/wpexclude/get-exclude-emplid"),
//            Mockito.eq(HttpMethod.GET),
//            any(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(wpExcludeDtoResponse);
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("10");
//        studentTypeMaster.setStudentTypeName("CAMA");
//        studentTypeMaster.setCheckLifeYearEntry(false);
//        studentTypeMaster.setLifeYearEntry(null);
//        studentTypeMaster.setMinTrxAmount(new BigDecimal(50000.0000));
//        studentTypeMaster.setMaxTrxAmount(new BigDecimal(999999999.0000));
//        studentTypeMaster.setByPassMinAmountTrx(BigDecimal.ZERO);
//        studentTypeMaster.setFeeMinAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setFeeNormalAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setBeginEffectiveDate(null);
//        studentTypeMaster.setEndEffectiveDate(null);
//
//        when(studentTypeMasterRepository.findForInquiry(any(), any(), any(), any())).thenReturn(
//            studentTypeMaster);
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("10");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 1);
//        layout.setStrukLayoutId((short) 1);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 1);
//        caFee.setCaTrxFee(new BigDecimal("4450.0000"));
//        caFee.setCaPaymentMethod((short) 1);
//        caFee.setFeeBaseTotal(new BigDecimal("5000.0000"));
//        caFee.setMinTrxNumber(BigDecimal.ZERO);
//        caFee.setMinTrxAmmount(new BigDecimal("50000.0000"));
//        caFee.setMaxTrxNumber(new BigDecimal("9999999"));
//        caFee.setMaxTrxAmmount(new BigDecimal("999999999.0000"));
//        caFee.setBeginEffectiveDate(null);
//        caFee.setEndEffectiveDate(null);
//
//        when(caFeeRepository.findByCaId(any())).thenReturn(List.of(caFee));
//
//        when(inquiryHeaderOcsRepository.getLatestInquiryId()).thenReturn(1L);
//
//
//        List<PsAcadProgDto> mockAcadProgDtoList = new ArrayList<>();
//
//        PsAcadProgDto acadProgDto = new PsAcadProgDto();
//        acadProgDto.setEmplid("01659230031");
//        acadProgDto.setAcadCareer("S2");
//        acadProgDto.setStdntCarNbr(0L);
//        acadProgDto.setEffdt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setEffseq(2L);
//        acadProgDto.setInstitution("UPH");
//        acadProgDto.setAcadProg("GR001");
//        acadProgDto.setProgStatus("AC");
//        acadProgDto.setProgAction("MATR");
//        acadProgDto.setActionDt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setProgReason(" ");
//        acadProgDto.setAdmitTerm("1231");
//        acadProgDto.setExpGradTerm(" ");
//        acadProgDto.setReqTerm("1231");
//        acadProgDto.setAcadLoadAppr("F");
//        acadProgDto.setCampus("UPHKC");
//
//        ResponseEntity<List<PsAcadProgDto>> acadProgDtoResponse =
//            ResponseEntity.ok(mockAcadProgDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/acadprog/acadprog-data-headerocs2/01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(acadProgDtoResponse);
//
//        InquiryHeaderOcs headerOcs = new InquiryHeaderOcs();
//        headerOcs.setInquiryId(1L);
//
//        when(inquiryHeaderOcsRepository.save(any())).thenReturn(headerOcs);
//
//        List<ScreenLayoutMasterSummary> finalResultMock = new ArrayList<>();
//
//        ScreenLayoutMasterSummary summary1 = new ScreenLayoutMasterSummary();
//        summary1.setRowNo((short) 1);
//        summary1.setDescRow("SPP");
//        summary1.setTrx(new BigDecimal("0.00"));
//
//        ScreenLayoutMasterSummary summary2 = new ScreenLayoutMasterSummary();
//        summary2.setRowNo((short) 2);
//        summary2.setDescRow("BPP POK+SKS");
//        summary2.setTrx(new BigDecimal("9300000.00"));
//
//        ScreenLayoutMasterSummary summary3 = new ScreenLayoutMasterSummary();
//        summary3.setRowNo((short) 3);
//        summary3.setDescRow("LAB/HER/DLL");
//        summary3.setTrx(new BigDecimal("800000.00"));
//
//        ScreenLayoutMasterSummary summary4 = new ScreenLayoutMasterSummary();
//        summary4.setRowNo((short) 4);
//        summary4.setDescRow("eBook");
//        summary4.setTrx(new BigDecimal("0.00"));
//
//        finalResultMock.add(summary1);
//        finalResultMock.add(summary2);
//        finalResultMock.add(summary3);
//        finalResultMock.add(summary4);
//
//        when(screenLayoutMasterRepository.findInquiryFinalResult2(any(), any())).thenReturn(
//            finalResultMock);
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("00", result.getRc());
//    }
//
//    @Test
//    void test_SuccessWithNimHistoryEmpty() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(new BigDecimal("6500000"));
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(new BigDecimal("2800000"));
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(new BigDecimal("800000"));
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//        List<PsUsfWpExcludeDto> mockWpExcludeDtoList = new ArrayList<>();
//        PsUsfWpExcludeDto wpExclude = new PsUsfWpExcludeDto();
//        wpExclude.setEmplid("01659230031");
//
//        mockWpExcludeDtoList.add(wpExclude);
//
//        ResponseEntity<List<PsUsfWpExcludeDto>> wpExcludeDtoResponse =
//            ResponseEntity.ok(mockWpExcludeDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/wpexclude/get-exclude-emplid"),
//            Mockito.eq(HttpMethod.GET),
//            any(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(wpExcludeDtoResponse);
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("10");
//        studentTypeMaster.setStudentTypeName("CAMA");
//        studentTypeMaster.setCheckLifeYearEntry(false);
//        studentTypeMaster.setLifeYearEntry(null);
//        studentTypeMaster.setMinTrxAmount(new BigDecimal(50000.0000));
//        studentTypeMaster.setMaxTrxAmount(new BigDecimal(999999999.0000));
//        studentTypeMaster.setByPassMinAmountTrx(BigDecimal.ZERO);
//        studentTypeMaster.setFeeMinAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setFeeNormalAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setBeginEffectiveDate(null);
//        studentTypeMaster.setEndEffectiveDate(null);
//
//        when(studentTypeMasterRepository.findForInquiry(any(), any(), any(), any())).thenReturn(
//            studentTypeMaster);
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("10");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 1);
//        layout.setStrukLayoutId((short) 1);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 1);
//        caFee.setCaTrxFee(new BigDecimal("4450.0000"));
//        caFee.setCaPaymentMethod((short) 1);
//        caFee.setFeeBaseTotal(new BigDecimal("5000.0000"));
//        caFee.setMinTrxNumber(BigDecimal.ZERO);
//        caFee.setMinTrxAmmount(new BigDecimal("50000.0000"));
//        caFee.setMaxTrxNumber(new BigDecimal("9999999"));
//        caFee.setMaxTrxAmmount(new BigDecimal("999999999.0000"));
//        caFee.setBeginEffectiveDate(null);
//        caFee.setEndEffectiveDate(null);
//
//        when(caFeeRepository.findByCaId(any())).thenReturn(List.of(caFee));
//
//        when(inquiryHeaderOcsRepository.getLatestInquiryId()).thenReturn(1L);
//
//        List<PsAcadProgDto> mockAcadProgDtoList = new ArrayList<>();
//
//        PsAcadProgDto acadProgDto = new PsAcadProgDto();
//        acadProgDto.setEmplid("01659230031");
//        acadProgDto.setAcadCareer("S2");
//        acadProgDto.setStdntCarNbr(0L);
//        acadProgDto.setEffdt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setEffseq(2L);
//        acadProgDto.setInstitution("UPH");
//        acadProgDto.setAcadProg("GR001");
//        acadProgDto.setProgStatus("AC");
//        acadProgDto.setProgAction("MATR");
//        acadProgDto.setActionDt(LocalDateTime.of(2023, 6, 18, 00, 00, 00));
//        acadProgDto.setProgReason(" ");
//        acadProgDto.setAdmitTerm("1231");
//        acadProgDto.setExpGradTerm(" ");
//        acadProgDto.setReqTerm("1231");
//        acadProgDto.setAcadLoadAppr("F");
//        acadProgDto.setCampus("UPHKC");
//
//        ResponseEntity<List<PsAcadProgDto>> acadProgDtoResponse =
//            ResponseEntity.ok(mockAcadProgDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/acadprog/acadprog-data-headerocs2/01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(acadProgDtoResponse);
//
//        InquiryHeaderOcs headerOcs = new InquiryHeaderOcs();
//        headerOcs.setInquiryId(1L);
//
//        when(inquiryHeaderOcsRepository.save(any())).thenReturn(headerOcs);
//
//        List<ScreenLayoutMasterSummary> finalResultMock = new ArrayList<>();
//
//        ScreenLayoutMasterSummary summary1 = new ScreenLayoutMasterSummary();
//        summary1.setRowNo((short) 1);
//        summary1.setDescRow("SPP");
//        summary1.setTrx(new BigDecimal("0.00"));
//
//        ScreenLayoutMasterSummary summary2 = new ScreenLayoutMasterSummary();
//        summary2.setRowNo((short) 2);
//        summary2.setDescRow("BPP POK+SKS");
//        summary2.setTrx(new BigDecimal("9300000.00"));
//
//        ScreenLayoutMasterSummary summary3 = new ScreenLayoutMasterSummary();
//        summary3.setRowNo((short) 3);
//        summary3.setDescRow("LAB/HER/DLL");
//        summary3.setTrx(new BigDecimal("800000.00"));
//
//        ScreenLayoutMasterSummary summary4 = new ScreenLayoutMasterSummary();
//        summary4.setRowNo((short) 4);
//        summary4.setDescRow("eBook");
//        summary4.setTrx(new BigDecimal("0.00"));
//
//        finalResultMock.add(summary1);
//        finalResultMock.add(summary2);
//        finalResultMock.add(summary3);
//        finalResultMock.add(summary4);
//
//        when(screenLayoutMasterRepository.findInquiryFinalResult2(any(), any())).thenReturn(
//            finalResultMock);
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("00", result.getRc());
//    }
//
//    @Test
//    void test_ScreenLayoutIdNull() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(new BigDecimal("6500000"));
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(new BigDecimal("2800000"));
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(new BigDecimal("800000"));
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        PsNimHistoryDto nimHistoryDto = new PsNimHistoryDto();
//        nimHistoryDto.setBusinessUnit("UPH");
//        nimHistoryDto.setFirstEmplid("01659230031");
//        nimHistoryDto.setURunNbrId(null);
//        nimHistoryDto.setPrevEmplid("00000095277");
//        nimHistoryDto.setCurrentEmplid("01659230031");
//        nimHistoryDto.setCampusId("2351210200");
//        nimHistoryDto.setLastUpdDttm(LocalDateTime.of(2023, 6, 19, 23, 24, 30));
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("10");
//        studentTypeMaster.setStudentTypeName("CAMA");
//        studentTypeMaster.setCheckLifeYearEntry(false);
//        studentTypeMaster.setLifeYearEntry(null);
//        studentTypeMaster.setMinTrxAmount(new BigDecimal(50000.0000));
//        studentTypeMaster.setMaxTrxAmount(new BigDecimal(999999999.0000));
//        studentTypeMaster.setByPassMinAmountTrx(BigDecimal.ZERO);
//        studentTypeMaster.setFeeMinAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setFeeNormalAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setBeginEffectiveDate(null);
//        studentTypeMaster.setEndEffectiveDate(null);
//
//        when(studentTypeMasterRepository.findForInquiry(any(), any(), any(), any())).thenReturn(
//            studentTypeMaster);
//
//        List<StudentCAScreenStrukLayout> mockLayoutMasterList = new ArrayList<>();
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            mockLayoutMasterList);
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 1);
//        caFee.setCaTrxFee(new BigDecimal("4450.0000"));
//        caFee.setCaPaymentMethod((short) 1);
//        caFee.setFeeBaseTotal(new BigDecimal("5000.0000"));
//        caFee.setMinTrxNumber(BigDecimal.ZERO);
//        caFee.setMinTrxAmmount(new BigDecimal("50000.0000"));
//        caFee.setMaxTrxNumber(new BigDecimal("9999999"));
//        caFee.setMaxTrxAmmount(new BigDecimal("999999999.0000"));
//        caFee.setBeginEffectiveDate(null);
//        caFee.setEndEffectiveDate(null);
//
//        when(caFeeRepository.findByCaId(any())).thenReturn(List.of(caFee));
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("59", result.getRc());
//    }
//
//    @Test
//    void test_SaldoPiutangIsZero() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(BigDecimal.ZERO);
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(BigDecimal.ZERO);
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(BigDecimal.ZERO);
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        PsNimHistoryDto nimHistoryDto = new PsNimHistoryDto();
//        nimHistoryDto.setBusinessUnit("UPH");
//        nimHistoryDto.setFirstEmplid("01659230031");
//        nimHistoryDto.setURunNbrId(null);
//        nimHistoryDto.setPrevEmplid("00000095277");
//        nimHistoryDto.setCurrentEmplid("01659230031");
//        nimHistoryDto.setCampusId("2351210200");
//        nimHistoryDto.setLastUpdDttm(LocalDateTime.of(2023, 6, 19, 23, 24, 30));
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("10");
//        studentTypeMaster.setStudentTypeName("CAMA");
//        studentTypeMaster.setCheckLifeYearEntry(false);
//        studentTypeMaster.setLifeYearEntry(null);
//        studentTypeMaster.setMinTrxAmount(new BigDecimal(50000.0000));
//        studentTypeMaster.setMaxTrxAmount(new BigDecimal(999999999.0000));
//        studentTypeMaster.setByPassMinAmountTrx(BigDecimal.ZERO);
//        studentTypeMaster.setFeeMinAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setFeeNormalAmtTrxToStudent(BigDecimal.ZERO);
//        studentTypeMaster.setBeginEffectiveDate(null);
//        studentTypeMaster.setEndEffectiveDate(null);
//
//        when(studentTypeMasterRepository.findForInquiry(any(), any(), any(), any())).thenReturn(
//            studentTypeMaster);
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("10");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 1);
//        layout.setStrukLayoutId((short) 1);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 1);
//        caFee.setCaTrxFee(new BigDecimal("4450.0000"));
//        caFee.setCaPaymentMethod((short) 1);
//        caFee.setFeeBaseTotal(new BigDecimal("5000.0000"));
//        caFee.setMinTrxNumber(BigDecimal.ZERO);
//        caFee.setMinTrxAmmount(new BigDecimal("50000.0000"));
//        caFee.setMaxTrxNumber(new BigDecimal("9999999"));
//        caFee.setMaxTrxAmmount(new BigDecimal("999999999.0000"));
//        caFee.setBeginEffectiveDate(null);
//        caFee.setEndEffectiveDate(null);
//
//        when(caFeeRepository.findByCaId(any())).thenReturn(List.of(caFee));
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("54", result.getRc());
//    }
//
//    @Test
//    void test_WpExcludeNull() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        InquiryItemDto item1 = new InquiryItemDto();
//        item1.setEmplid("01659230031");
//        item1.setCampusId("2351210200");
//        item1.setName("BENNY");
//        item1.setAcadCareer("S2");
//        item1.setAcadYear("2023");
//        item1.setAcadYearCl(" ");
//        item1.setItemType("021000000000");
//        item1.setItemNbr(" ");
//        item1.setDescr("BPP-Mag Hukum");
//        item1.setKeyword1("S2");
//        item1.setKeyword2("FEE_BPP");
//        item1.setKeyword3(" ");
//        item1.setUsfFaAmt(new BigDecimal("6500000"));
//        item1.setDueDt(null);
//        item1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item2 = new InquiryItemDto();
//        item2.setEmplid("01659230031");
//        item2.setCampusId("2351210200");
//        item2.setName("BENNY");
//        item2.setAcadCareer("S2");
//        item2.setAcadYear("2023");
//        item2.setAcadYearCl(" ");
//        item2.setItemType("022000000000");
//        item2.setItemNbr(" ");
//        item2.setDescr("SKS-Mag Hukum");
//        item2.setKeyword1("S2");
//        item2.setKeyword2("FEE_SKS");
//        item2.setKeyword3(" ");
//        item2.setUsfFaAmt(new BigDecimal("2800000"));
//        item2.setDueDt(null);
//        item2.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        InquiryItemDto item3 = new InquiryItemDto();
//        item3.setEmplid("01659230031");
//        item3.setCampusId("2351210200");
//        item3.setName("BENNY");
//        item3.setAcadCareer("S2");
//        item3.setAcadYear("2023");
//        item3.setAcadYearCl(" ");
//        item3.setItemType("023000000000");
//        item3.setItemNbr(" ");
//        item3.setDescr("HER-Mag Hukum");
//        item3.setKeyword1("S2");
//        item3.setKeyword2("FEE_HER");
//        item3.setKeyword3(" ");
//        item3.setUsfFaAmt(new BigDecimal("800000"));
//        item3.setDueDt(null);
//        item3.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockPsWmAdmissionsDtoList.add(item1);
//        mockPsWmAdmissionsDtoList.add(item2);
//        mockPsWmAdmissionsDtoList.add(item3);
//
//        ResponseEntity<List<InquiryItemDto>> itemDtoResponse =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=UPH&emplidParse=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
////        InquiryTimeProjection mockProjection = Mockito.mock(InquiryTimeProjection.class);
////
////        Mockito.when(mockProjection.getInquiryId()).thenReturn("test");
////        Mockito.when(mockProjection.getLastSccRowAddDttm())
////            .thenReturn(LocalDateTime.of(2025, 1, 23, 16, 15));
////
////        when(paymentTrxRepository.findLatestValidTransaction(any())).thenReturn(mockProjection);
//
//        List<PsNimHistoryDto> mockNimHistoryList = new ArrayList<>();
//
//        PsNimHistoryDto nimHistoryDto = new PsNimHistoryDto();
//        nimHistoryDto.setBusinessUnit("UPH");
//        nimHistoryDto.setFirstEmplid("01659230032");
//        nimHistoryDto.setURunNbrId(null);
//        nimHistoryDto.setPrevEmplid("00000095277");
//        nimHistoryDto.setCurrentEmplid("01659230032");
//        nimHistoryDto.setCampusId("2351210200");
//        nimHistoryDto.setLastUpdDttm(LocalDateTime.of(2023, 6, 19, 23, 24, 30));
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryDtoResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl +
//                    "/opcs/sysadm/nimhistory/nim-inquiry?campusId=2351210200&studentId=01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(nimHistoryDtoResponse);
//
//
//        List<PsUsfWpExcludeDto> mockWpExcludeDtoList = new ArrayList<>();
//
//        ResponseEntity<List<PsUsfWpExcludeDto>> wpExcludeDtoResponse =
//            ResponseEntity.ok(mockWpExcludeDtoList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/wpexclude/get-exclude-emplid"),
//            Mockito.eq(HttpMethod.GET),
//            any(),
//            Mockito.any(ParameterizedTypeReference.class))).thenReturn(wpExcludeDtoResponse);
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("33", result.getRc());
//    }
//
//    @Test
//    void test_InquiryItemIsNull() {
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//        List<InquiryItemDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        ResponseEntity<List<InquiryItemDto>> responseEntity =
//            ResponseEntity.ok(mockPsWmAdmissionsDtoList);
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<InquiryItemDto>>>any())).thenReturn(
//            responseEntity);
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("55", result.getRc());
//    }
//}
