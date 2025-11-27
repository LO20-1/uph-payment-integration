//package valid.uph.payment;
//
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.mockito.ArgumentMatchers.isNull;
//import static org.mockito.Mockito.any;
//import static org.mockito.Mockito.anyString;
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
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestTemplate;
//import valid.uph.payment.entity.AreaProjection;
//import valid.uph.payment.entity.CAFee;
//import valid.uph.payment.entity.ScreenLayoutMasterSummary;
//import valid.uph.payment.entity.StudentCAScreenStrukLayout;
//import valid.uph.payment.entity.StudentTypeMaster;
//import valid.uph.payment.model.dto.AdmissionFormDto;
//import valid.uph.payment.model.properties.FormPurchasingProperties;
//import valid.uph.payment.model.properties.OpcServiceProperties;
//import valid.uph.payment.model.properties.StudentCreditResult;
//import valid.uph.payment.repository.CaFeeRepository;
//import valid.uph.payment.repository.CreditBalanceRepository;
//import valid.uph.payment.repository.MatrixCaAreaProgRepository;
//import valid.uph.payment.repository.ScreenLayoutMasterRepository;
//import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
//import valid.uph.payment.repository.StudentTypeMasterRepository;
//import valid.uph.payment.service.impl.CamaFormPurchasingService;
//
//@ExtendWith(MockitoExtension.class)
//class CamaFormPurchasingServiceTest {
//
//    @Mock
//    private RestTemplate restTemplate;
//
//    @Mock
//    private MatrixCaAreaProgRepository matrixCAAreaProgRepository;
//
//    @Mock
//    private StudentTypeMasterRepository studentTypeMasterRepository;
//
//    @Mock
//    private StudentCAScreenStrukLayoutRepository strukLayoutRepository;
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
//    private CamaFormPurchasingService service;
//
//    private FormPurchasingProperties properties;
//
//    @BeforeEach
//    void setUp() {
//        properties = new FormPurchasingProperties();
//        properties.setStudentId("900201609000442");
//        properties.setCaId("000014");
//        properties.setChannelCode("5133");
//        properties.setInquiryDate(LocalDateTime.now());
//        properties.setEmplidParse("900201609000442");
//        properties.setInstitution("UPH");
//        properties.setAcadProg(null);
//    }
//
//    @Test
//    void test_Success() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg("201609000442");
//        admissionsDto.setFirstName("Cornelia");
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm(" ");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(2L);
//        admissionsDto.setAdmitTerm("1171");
//        admissionsDto.setHargaForm(new BigDecimal("300000"));
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("AREA001");
//        when(areaProjection.getAreaName()).thenReturn("Test Area");
//        when(matrixCAAreaProgRepository.findAreaDetails(properties.getCaId(), null,
//            admissionsDto.getInstitution())).thenReturn(List.of(areaProjection));
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("11");
//        studentTypeMaster.setStudentTypeName("S1-CAMA-FORMULIR");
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
//        when(studentTypeMasterRepository.findByTypeName(anyString())).thenReturn(
//            List.of(studentTypeMaster));
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("11");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 2);
//        layout.setStrukLayoutId((short) 2);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 2);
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
//        List<ScreenLayoutMasterSummary> finalResultMock = new ArrayList<>();
//
//        ScreenLayoutMasterSummary summary = new ScreenLayoutMasterSummary();
//        summary.setRowNo((short) 3);
//        summary.setDescRow("LAB/HER/DLL");
//        summary.setTrx(new BigDecimal("300000.00"));
//
//        finalResultMock.add(summary);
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
//    void testProcess_AreaDetailsEmpty() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg("201609000442");
//        admissionsDto.setFirstName("Cornelia");
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm(" ");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(2L);
//        admissionsDto.setAdmitTerm("1171");
//        admissionsDto.setHargaForm(new BigDecimal("300000"));
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any()))
//            .thenReturn(new ArrayList<>());
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("26", result.getRc());
//    }
//
//    @Test
//    void testProcess_InvalidNameOrNoReg() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg(null);
//        admissionsDto.setFirstName(null);
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm(" ");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(2L);
//        admissionsDto.setAdmitTerm("1171");
//        admissionsDto.setHargaForm(new BigDecimal("300000"));
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("AREA001");
//        when(areaProjection.getAreaName()).thenReturn("Test Area");
//        when(matrixCAAreaProgRepository.findAreaDetails(properties.getCaId(), null,
//            admissionsDto.getInstitution())).thenReturn(List.of(areaProjection));
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("33", result.getRc());
//    }
//
//    @Test
//    void testProcess_InvalidAdmitTerm() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg("201609000442");
//        admissionsDto.setFirstName("Cornelia");
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm("12345");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(6L);
//        admissionsDto.setAdmitTerm("1161");
//        admissionsDto.setHargaForm(new BigDecimal("300000"));
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("AREA001");
//        when(areaProjection.getAreaName()).thenReturn("Test Area");
//        when(matrixCAAreaProgRepository.findAreaDetails(properties.getCaId(), null,
//            admissionsDto.getInstitution())).thenReturn(List.of(areaProjection));
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("33", result.getRc());
//    }
//
//    @Test
//    void testProcess_InvalidNoFormAndBlock() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg("201609000442");
//        admissionsDto.setFirstName("Cornelia");
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm("12345");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(6L);
//        admissionsDto.setAdmitTerm("1171");
//        admissionsDto.setHargaForm(new BigDecimal("300000"));
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("AREA001");
//        when(areaProjection.getAreaName()).thenReturn("Test Area");
//        when(matrixCAAreaProgRepository.findAreaDetails(properties.getCaId(), null,
//            admissionsDto.getInstitution())).thenReturn(List.of(areaProjection));
//
//        StudentCreditResult result = service.process(properties);
//
//        assertNotNull(result);
////        assertEquals("55", result.getRc());
//    }
//
//    @Test
//    void test_TrxAmountIsZero() {
//        List<AdmissionFormDto> mockPsWmAdmissionsDtoList = new ArrayList<>();
//
//        AdmissionFormDto admissionsDto = new AdmissionFormDto();
//        admissionsDto.setNoReg("201609000442");
//        admissionsDto.setFirstName("Cornelia");
//        admissionsDto.setMiddleName(null);
//        admissionsDto.setLastName("Kwanarta");
//        admissionsDto.setInstitution("UPH");
//        admissionsDto.setAcadCareer("S1");
//        admissionsDto.setNoForm(" ");
//        admissionsDto.setPayment(0L);
//        admissionsDto.setPaymentBy(0L);
//        admissionsDto.setPaymentDate(null);
//        admissionsDto.setAmount(new BigDecimal(0));
//        admissionsDto.setBlock(2L);
//        admissionsDto.setAdmitTerm("1171");
//        admissionsDto.setHargaForm(BigDecimal.ZERO);
//
//        mockPsWmAdmissionsDtoList.add(admissionsDto);
//
//        ResponseEntity<List<AdmissionFormDto>> responseEntity =
//            ResponseEntity.ok(List.of(admissionsDto));
//
//        when(restTemplate.exchange(anyString(), any(HttpMethod.class), isNull(),
//            ArgumentMatchers.<ParameterizedTypeReference<List<AdmissionFormDto>>>any())).thenReturn(
//            responseEntity);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("AREA001");
//        when(areaProjection.getAreaName()).thenReturn("Test Area");
//        when(matrixCAAreaProgRepository.findAreaDetails(properties.getCaId(), null,
//            admissionsDto.getInstitution())).thenReturn(List.of(areaProjection));
//
//        StudentTypeMaster studentTypeMaster = new StudentTypeMaster();
//        studentTypeMaster.setStudentTypeId("11");
//        studentTypeMaster.setStudentTypeName("S1-CAMA-FORMULIR");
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
//        when(studentTypeMasterRepository.findByTypeName(anyString())).thenReturn(
//            List.of(studentTypeMaster));
//
//        StudentCAScreenStrukLayout layout = new StudentCAScreenStrukLayout();
//        layout.setStudentTypeId("11");
//        layout.setCaId("000014");
//        layout.setAreaCode("100");
//        layout.setScreenLayoutId((short) 2);
//        layout.setStrukLayoutId((short) 2);
//        layout.setBeginEffectiveDate(null);
//        layout.setEndEffectiveDate(null);
//
//        when(strukLayoutRepository.findByTypeAndCaId(anyString(), any(), any())).thenReturn(
//            List.of(layout));
//
//        CAFee caFee = new CAFee();
//        caFee.setCaId("000014");
//        caFee.setProviderTrxFee(new BigDecimal("550.0000"));
//        caFee.setProviderPaymentMethod((short) 2);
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
//}
