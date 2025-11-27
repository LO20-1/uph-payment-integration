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
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestTemplate;
//import valid.uph.payment.entity.AreaProjection;
//import valid.uph.payment.entity.CaMaster;
//import valid.uph.payment.entity.ChannelMaster;
//import valid.uph.payment.model.dto.InquiryAcadDto;
//import valid.uph.payment.model.dto.PsNimHistoryDto;
//import valid.uph.payment.model.dto.PsSfEpayInqryDto;
//import valid.uph.payment.model.properties.OpcServiceProperties;
//import valid.uph.payment.model.properties.StudentCreditResult;
//import valid.uph.payment.model.request.InquiryRequest;
//import valid.uph.payment.model.response.BaseValueResponse;
//import valid.uph.payment.repository.BeasiswaBlockRepository;
//import valid.uph.payment.repository.CaMasterRepository;
//import valid.uph.payment.repository.ChannelMasterRepository;
//import valid.uph.payment.repository.InquiryHeaderOcsRepository;
//import valid.uph.payment.repository.InquiryLogRepository;
//import valid.uph.payment.repository.InquiryTrxRepository;
//import valid.uph.payment.repository.MatrixCaAreaProgRepository;
//import valid.uph.payment.repository.MstUphRepository;
//import valid.uph.payment.repository.OpcsKuotaRepository;
//import valid.uph.payment.repository.PaymentBatchRepository;
//import valid.uph.payment.repository.PaymentTrxRepository;
//import valid.uph.payment.repository.TrxTypeMasterRepository;
//import valid.uph.payment.repository.UPHAreaMasterRepository;
//import valid.uph.payment.service.impl.CreditSuruchiService;
//import valid.uph.payment.service.impl.CreditTechlogixService;
//import valid.uph.payment.service.impl.InquiryService;
//import valid.uph.payment.service.impl.RespondDescriptionService;
//
//@ExtendWith(MockitoExtension.class)
//public class InquiryServiceTest {
//
//    @Mock
//    private RespondDescriptionService respondDescriptionService;
//
//    @Mock
//    private CreditSuruchiService creditSuruchiService;
//
//    @InjectMocks
//    private CreditTechlogixService creditTechlogixService;
//
//    @Mock
//    private InquiryLogRepository inquiryLogRepository;
//
//    @Mock
//    private InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
//
//    @Mock
//    private PaymentBatchRepository paymentBatchRepository;
//
//    @Mock
//    private MstUphRepository mstUphRepository;
//
//    @Mock
//    private CaMasterRepository caMasterRepository;
//
//    @Mock
//    private ChannelMasterRepository channelMasterRepository;
//
//    @Mock
//    private TrxTypeMasterRepository trxTypeMasterRepository;
//
//    @Mock
//    private BeasiswaBlockRepository beasiswaBlockRepository;
//
//    @Mock
//    private MatrixCaAreaProgRepository matrixCAAreaProgRepository;
//
//    @Mock
//    private UPHAreaMasterRepository uphAreaMasterRepository;
//
//    @Mock
//    private OpcsKuotaRepository opcsKuotaRepository;
//
//    @Mock
//    private PaymentTrxRepository paymentTrxRepository;
//
//    @Mock
//    private InquiryTrxRepository inquiryTrxRepository;
//
//    @Mock
//    private OpcServiceProperties opcServiceProperties;
//
//    @Mock
//    private RestTemplate restTemplate;
//
//    @InjectMocks
//    private InquiryService service;
//
//    private InquiryRequest request;
//
//    @BeforeEach
//    void setUp() {
//        request = new InquiryRequest();
//        request.setStudentId("01659230031");
//        request.setCaId("000014");
//        request.setChannelCode("5133");
//    }
//
//    @Test
//    void test_Success() {
//
//        List<PsSfEpayInqryDto> mockEpayInquiryDtoList = new ArrayList<>();
//
//        PsSfEpayInqryDto inquiryItem1 = new PsSfEpayInqryDto();
//        inquiryItem1.setEmplid("01659230031");
//        inquiryItem1.setCampusId("2351210200");
//        inquiryItem1.setName("BENNY");
//        inquiryItem1.setAcadCareer("S2");
//        inquiryItem1.setAcadProg("GR001");
//        inquiryItem1.setAcadYear("2023");
//        inquiryItem1.setStrm(" ");
//        inquiryItem1.setAcadYearCl(" ");
//        inquiryItem1.setItemType("021000000000");
//        inquiryItem1.setItemNbr(" ");
//        inquiryItem1.setDescr("BPP-Mag Hukum");
//        inquiryItem1.setUSffmaamt(null);
//        inquiryItem1.setDueDt(null);
//        inquiryItem1.setBusinessUnit("UPH");
//        inquiryItem1.setSccRowAddDttm(LocalDateTime.of(2025, 1, 23, 16, 15));
//
//        mockEpayInquiryDtoList.add(inquiryItem1);
//        mockEpayInquiryDtoList.add(inquiryItem1);
//        mockEpayInquiryDtoList.add(inquiryItem1);
//
//        ResponseEntity<List<PsSfEpayInqryDto>> itemDtoResponse =
//            ResponseEntity.ok(mockEpayInquiryDtoList);
//
//        String baseUrl = opcServiceProperties.getBaseUrl();
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/epayinqry/01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(itemDtoResponse);
//
//
//        List<CaMaster> mockCaMasterList = new ArrayList<>();
//
//        CaMaster caMaster = new CaMaster();
//        caMaster.setCaId("000014");
//        caMaster.setShortName("BCA");
//        caMaster.setFullName("BANK CENTRAL ASIA");
//        caMaster.setProviderId("SYB");
//        caMaster.setRekeningBank("7610575000");
//        caMaster.setUrutCicil("V");
//
//        mockCaMasterList.add(caMaster);
//
//        when(caMasterRepository.findByIdentity(anyString())).thenReturn(mockCaMasterList);
//
//        List<ChannelMaster> mockChannelMasterList = new ArrayList<>();
//
//        ChannelMaster channelMaster = new ChannelMaster();
//        channelMaster.setChannelCode("5133");
//        channelMaster.setChannelName("ATM");
//
//        mockChannelMasterList.add(channelMaster);
//
//        when(channelMasterRepository.findByIdentity(anyString())).thenReturn(mockChannelMasterList);
//
//        when(beasiswaBlockRepository.findBlockForStudent(any())).thenReturn(0);
//
//        List<InquiryAcadDto> mockInquiryAcadList = new ArrayList<>();
//
//        InquiryAcadDto inquiryAcadDto = new InquiryAcadDto();
//        inquiryAcadDto.setEmplid("01659230031");
//        inquiryAcadDto.setCampusId("2351210200");
//        inquiryAcadDto.setAcadCareer("S2");
//        inquiryAcadDto.setAcadProg("GR001");
//        inquiryAcadDto.setInstitution("UPH");
//        inquiryAcadDto.setAdmitTerm("1231");
//        inquiryAcadDto.setStrm(" ");
//
//        mockInquiryAcadList.add(inquiryAcadDto);
//
//        ResponseEntity<List<InquiryAcadDto>> inquiryAcadResponse =
//            ResponseEntity.ok(mockInquiryAcadList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/epayinqry/inqry-acad-prog/01659230031"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(inquiryAcadResponse);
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
//
//        mockNimHistoryList.add(nimHistoryDto);
//
//        ResponseEntity<List<PsNimHistoryDto>> nimHistoryResponse =
//            ResponseEntity.ok(mockNimHistoryList);
//
//        when(restTemplate.exchange(
//            Mockito.eq(
//                baseUrl + "/opcs/sysadm/nimhistory/nim-campusid/2351210200"),
//            Mockito.eq(HttpMethod.GET),
//            isNull(),
//            Mockito.any(ParameterizedTypeReference.class)
//        )).thenReturn(nimHistoryResponse);
//
//        AreaProjection areaProjection = mock(AreaProjection.class);
//        when(areaProjection.getAreaCode()).thenReturn("100");
//        when(areaProjection.getAreaName()).thenReturn("UPH");
//        when(matrixCAAreaProgRepository.findAreaDetails(any(), any(), any())).thenReturn(
//            List.of(areaProjection));
//
//
//        StudentCreditResult creditResult = new StudentCreditResult();
//        creditResult.setRc("00");
//        creditResult.setNama("BENNY");
//        creditResult.setTrxAmountMoney(new BigDecimal("10100000.000000"));
//        creditResult.setKetItemrow1("SPP");
//        creditResult.setKetItemrow2("BPP POK+SKS");
//        creditResult.setKetItemrow3("LAB/HER/DLL");
//        creditResult.setKetItemrow4("eBook");
//        creditResult.setKetItemrow5(null);
//        creditResult.setItemRow1(new BigDecimal("0.00"));
//        creditResult.setItemRow2(new BigDecimal("9300000.00"));
//        creditResult.setItemRow3(new BigDecimal("800000.00"));
//        creditResult.setItemRow4(new BigDecimal("0.00"));
//        creditResult.setItemRow5(null);
//        creditResult.setAreaCode("100");
//        creditResult.setAreaName("UPH KARAWACI");
//        creditResult.setEmplid("01659230031");
//        creditResult.setTrxTypeId("OCS");
//
//        when(creditSuruchiService.process(any())).thenReturn(creditResult);
//
//        when(respondDescriptionService.process(any())).thenReturn("Successful");
//
//        BaseValueResponse result = service.process(request);
//
//        assertNotNull(result);
////        assertEquals(true, result.getSuccess());
////        assertEquals("success", result.getMessage());
//
//    }
//
//}
