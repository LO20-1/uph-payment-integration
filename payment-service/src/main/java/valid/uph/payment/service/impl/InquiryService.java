package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.entity.BeasiswaBlock;
import valid.uph.payment.entity.CaMaster;
import valid.uph.payment.entity.ChannelMaster;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.entity.InquiryLog;
import valid.uph.payment.entity.InquiryTrx;
import valid.uph.payment.entity.MstUph;
import valid.uph.payment.entity.OPCSKuota;
import valid.uph.payment.entity.PaymentBatchTrx;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.TrxTypeMaster;
import valid.uph.payment.entity.UPHAreaMaster;
import valid.uph.payment.enums.MessageEnum;
import valid.uph.payment.model.dto.InquiryAcadDto;
import valid.uph.payment.model.dto.PsAdmApplProgDto;
import valid.uph.payment.model.dto.PsNimHistoryDto;
import valid.uph.payment.model.dto.PsSfEpayInqryDto;
import valid.uph.payment.model.dto.PsUsfWpExcludeDto;
import valid.uph.payment.model.properties.CreditInquiryProperties;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.model.request.AcadProgActionRequest;
import valid.uph.payment.model.request.AcadProgPersonalDataRequest;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.ValidateExcludeRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.model.response.InquiryResponse;
import valid.uph.payment.service.entity.BeasiswaBlockService;
import valid.uph.payment.service.entity.CaMasterService;
import valid.uph.payment.service.entity.ChannelMasterService;
import valid.uph.payment.service.entity.InquiryHeaderOcsService;
import valid.uph.payment.service.entity.InquiryLogService;
import valid.uph.payment.service.entity.InquiryTrxService;
import valid.uph.payment.service.entity.MatrixCaAreaProgService;
import valid.uph.payment.service.entity.MstUphService;
import valid.uph.payment.service.entity.OpcsKuotaService;
import valid.uph.payment.service.entity.PaymentBatchService;
import valid.uph.payment.service.entity.PaymentTrxService;
import valid.uph.payment.service.entity.TrxTypeMasterService;
import valid.uph.payment.service.entity.UphAreaMasterService;

@Service
@RequiredArgsConstructor
public class InquiryService {

    private static final Logger logger = LoggerFactory.getLogger(InquiryService.class);

    private final OpcServiceProperties opcServiceProperties;
    private static final String INQUIRY_INCOMING = "INQUIRY_INCOMING";
    private static final String INQUIRY_OUTGOING = "INQUIRY_OUTGOING";

    private final HttpCallService httpCallService;
    private final RespondDescriptionService respondDescriptionService;
    private final CreditSuruchiService creditSuruchiService;
    private final CreditTechlogixService creditTechlogixService;

    private final InquiryLogService inquiryLogService;
    private final InquiryHeaderOcsService inquiryHeaderOcsService;
    private final PaymentBatchService paymentBatchService;
    private final MstUphService mstUphService;
    private final CaMasterService caMasterService;
    private final ChannelMasterService channelMasterService;
    private final TrxTypeMasterService trxTypeMasterService;
    private final BeasiswaBlockService beasiswaBlockService;
    private final MatrixCaAreaProgService matrixCaAreaProgService;
    private final UphAreaMasterService uphAreaMasterService;
    private final OpcsKuotaService opcsKuotaService;
    private final PaymentTrxService paymentTrxService;
    private final InquiryTrxService inquiryTrxService;

    public BaseValueResponse process(InquiryRequest request) {
        logger.info(
            "====================================================================================");
        BaseValueResponse response = new BaseValueResponse();
        StudentCreditResult studentCreditResult = new StudentCreditResult();
        List<PsSfEpayInqryDto> inquiryDtoList = new ArrayList<>();
        List<InquiryAcadDto> inquiryAcadDtoList = new ArrayList<>();
        List<PsNimHistoryDto> nimHistoryDtoList = new ArrayList<>();
        List<PsUsfWpExcludeDto> psUsfWpExcludeDtoList = new ArrayList<>();
        List<PsAdmApplProgDto> admApplProgDtoList = new ArrayList<>();
        PsNimHistoryDto nimHistoryDto = null;
        String url = "";
        String rc = "";
        String inquiryId = null;
        String responDescription = null;
        String emplidExclude = null;
        String curEmplid = null;
        Integer kuotaCur = null;
        Boolean flagUpdateKuota = null;
        Boolean jmlRecord = null;
        BigDecimal trxAmount = null;
        LocalDateTime inquiryDate = LocalDateTime.now();
        String nama = "";

        inquiryDate = inquiryDate.truncatedTo(ChronoUnit.MILLIS);
        jmlRecord = false;

        if (!isValidStudentId(request.getStudentId())) {
            InquiryLog inquiryLog =
                prepareInquiryLog(request.getStudentId(), null, INQUIRY_INCOMING,
                    LocalDateTime.now());

            inquiryLogService.saveInquiryLog(inquiryLog);
        } else {
            inquiryId = getLatestInquiryId();

            InquiryLog inquiryLog =
                prepareInquiryLog(request.getStudentId(), inquiryId, INQUIRY_INCOMING,
                    LocalDateTime.now());

            inquiryLogService.saveInquiryLog(inquiryLog);
        }

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        try {
            url = String.format("/opcs/sysadm/epayinqry/%s", request.getStudentId());
            inquiryDtoList =
                httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            inquiryDtoList = null;
            logger.info("Inquiy process: failed retriving Inquiry Dto List setting value to null");
            logger.info("With Exception: {}", e.getMessage());
        }

        if (inquiryDtoList == null) {
            rc = "33";

            responDescription = respondDescriptionService.process(rc);

            InquiryResponse inquiryResponse =
                prepareInquiryResponse(rc, responDescription, request.getStudentId(), nama,
                    trxAmount, request.getCaId(), request.getChannelCode(), null, null,
                    null, null, null, null, null, null,
                    null, null, null, null, null);

            fillResponse(response, false, MessageEnum.STUDENT_ID_NOT_EMPLID.getMessage(),
                inquiryResponse);

            logger.info(
                "====================================================================================");

            return response;
        }

        String emplid = "";
        String trxTypeId = null;
        String areaCode = null;
        String areaName = null;
        String acadProg = null;
        String campusId = null;
        String admitTerm = null;
        String institution = null;
        String strm = null;
        String emplidParse = null;
        String acadProgInq = null;
        String institutionInq = null;
        String thnAkd = ""; //
        String semAkd = ""; //

        if (rc.isBlank()) {

            List<PaymentBatchTrx> paymentBatchList =
                paymentBatchService.getUnpostedPaymentBatch(request.getStudentId());

            if (!paymentBatchList.isEmpty()) {
                rc = "55";
                MstUph mstUph = mstUphService.getActive(true);
                thnAkd = mstUph.getThnAkd();
                semAkd = String.valueOf(mstUph.getSemAkd());
                System.out.println("payment batch is empty");
            }

            List<CaMaster> caMasterList = caMasterService.findByIdentity(request.getCaId());

            List<ChannelMaster> channelMasters =
                channelMasterService.findByIdentity(request.getChannelCode());

            logger.info(
                "caid & camMaster : " + caMasterList + " " + channelMasters + " " + request);

            if (caMasterList.isEmpty() || channelMasters.isEmpty()) {
                logger.info("ca master list or channel master list - is empty");
                rc = "26";
            } else {
                if (request.getStudentId().length() > 11 &&
                    request.getStudentId().startsWith("900")) {

                    TrxTypeMaster trxTypeMaster =
                        trxTypeMasterService.findTrxTypeId(request.getStudentId());

                    trxTypeId = trxTypeMaster.getTrxTypeId();

                    if (trxTypeMaster != null) {
                        if (trxTypeMaster.getTrxTypeId().equals("900")) {
                            // TODO : usp_Inquiry_ePayment_900 (SPA)
                        }
                    } else {
                        rc = "33";
                        logger.info("entering student_id xxxx " + request.getStudentId());
                        logger.info("Trx_Type_ID = " +
                            (trxTypeMaster.getTrxTypeId() != null ? trxTypeMaster.getTrxTypeId() :
                                "trx type is empty"));
                    }
                } else {
                    Integer beasiswaBlockCount =
                        beasiswaBlockService.findBlockForStudent(request.getStudentId());

                    if (beasiswaBlockCount > 0 && rc.isEmpty()) {
                        logger.info("Filter by beasiswa block");
                        rc = "55";
                    } else {
                        url = String.format("/opcs/sysadm/epayinqry/inqry-acad-prog/%s",
                            request.getStudentId());

                        inquiryAcadDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET,
                                null, new ParameterizedTypeReference<>() {
                                });

                        if (inquiryAcadDtoList != null) {
                            if (!inquiryAcadDtoList.isEmpty()) {
                                InquiryAcadDto inquiryAcadDto =
                                    filterAndFillStudentInquiry(inquiryAcadDtoList,
                                        request.getStudentId());
                                if (
                                    inquiryAcadDto == null
                                ) {
                                    fillResponse(response, false, "inquiry not found", null);
                                    return response;
                                } else {
                                    emplid = inquiryAcadDto.getEmplid();
                                    campusId = inquiryAcadDto.getCampusId();
                                    admitTerm = inquiryAcadDto.getAdmitTerm();
                                    acadProg = inquiryAcadDto.getAcadProg();
                                    institution = inquiryAcadDto.getInstitution();
                                    strm = inquiryAcadDto.getStrm();
                                    emplidParse = inquiryAcadDto.getEmplid();
                                    acadProgInq = inquiryAcadDto.getAcadProg();
                                    institutionInq = inquiryAcadDto.getInstitution();
                                }
                            }
                        }

                        if (campusId == null) {

                            url = String.format("/opcs/sysadm/nimhistory/nim-nbrid/%s",
                                request.getStudentId());

                            nimHistoryDto = httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                            if (nimHistoryDto != null) {
                                campusId = nimHistoryDto.getCampusId();
                            }

                            url = String.format("/opcs/sysadm/epayinqry/inqry-acad-prog/%s",
                                request.getStudentId());

                            if (inquiryAcadDtoList != null) {
                                inquiryAcadDtoList.clear();
                            }


                            inquiryAcadDtoList =
                                httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                    HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                    });

                            if (inquiryAcadDtoList != null) {
                                if (!inquiryAcadDtoList.isEmpty()) {
                                    InquiryAcadDto inquiryAcadDto =
                                        filterAndFillStudentInquiry(inquiryAcadDtoList,
                                            request.getStudentId());
                                    if (
                                        inquiryAcadDto == null
                                    ) {
                                        fillResponse(response, false, "inquiry not found", null);
                                        return response;
                                    } else {
                                        emplid = inquiryAcadDto.getEmplid();
                                        campusId = inquiryAcadDto.getCampusId();
                                        admitTerm = inquiryAcadDto.getAdmitTerm();
                                        acadProg = inquiryAcadDto.getAcadProg();
                                        institution = inquiryAcadDto.getInstitution();
                                        strm = inquiryAcadDto.getStrm();
                                        emplidParse = inquiryAcadDto.getEmplid();
                                        acadProgInq = inquiryAcadDto.getAcadProg();
                                        institutionInq = inquiryAcadDto.getInstitution();
                                    }
                                }
                            }
                        }

                        url = String.format("/opcs/sysadm/nimhistory/nim-campusid/%s", campusId);

                        nimHistoryDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET,
                                null, new ParameterizedTypeReference<>() {
                                });

                        // emplid had been changed, need to check the validation of this emplid
                        if (nimHistoryDtoList != null) {
                            if (nimHistoryDtoList.size() > 0) {
                                PsNimHistoryDto nim = nimHistoryDtoList.get(0);

                                if (!nim.getCurrentEmplid().equals(emplid)) {
                                    ValidateExcludeRequest excludeEmplidRequest =
                                        prepareEmplidExcludeRequest(request, nim, emplid);

                                    url =
                                        String.format("/opcs/sysadm/wpexclude/get-exclude-emplid");

                                    psUsfWpExcludeDtoList =
                                        httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                            HttpMethod.POST, excludeEmplidRequest,
                                            new ParameterizedTypeReference<>() {
                                            });

                                    if (psUsfWpExcludeDtoList != null &&
                                        !psUsfWpExcludeDtoList.isEmpty()) {
                                        emplidExclude =
                                            filterAndGetExcludedEmplid(psUsfWpExcludeDtoList,
                                                emplid,
                                                request.getStudentId(), nim.getCurrentEmplid());
                                    }

                                    if (emplidExclude != null) {
                                        emplid = emplidExclude;
                                        curEmplid = emplid;
                                    } else {
                                        rc = "33";
                                        logger.info(
                                            "EMPLID DI PS_U_SF_EPAYINQRY NOT THE LATEST, COMPARED TO PS_U_NIM_HISTORY");
                                    }
                                } else {
                                    logger.info("nim current emplid is equals to emplid");
                                }
                            }
                        } else {
                            curEmplid = emplid;
                        }

                        logger.info("condition data: {} {} {} {} {} {}", emplid, campusId,
                            admitTerm, acadProg, institution, strm
                        );

                        logger.info(
                            "rc: {}", rc
                        );

                        if ((emplid == null || !containsValidCharacters(emplid) ||
                            campusId == null || !containsValidCharacters(campusId) ||
                            admitTerm == null || !containsValidCharacters(admitTerm) ||
                            acadProg == null || !containsValidCharacters(acadProg) ||
                            institution == null || !containsValidCharacters(institution) ||
                            strm == null || !containsValidCharacters(strm)) && rc == null) {

                            AcadProgPersonalDataRequest acadProgRequest =
                                prepareAcadProgPersonalDataRequest(curEmplid, campusId);

                            url = String.format("/opcs/sysadm/acadprog/acadprog-current-emplid/");

                            inquiryAcadDtoList.clear();

                            inquiryAcadDtoList =
                                httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                    HttpMethod.GET, acadProgRequest,
                                    new ParameterizedTypeReference<>() {
                                    });

                            if (inquiryAcadDtoList != null) {
                                if (!inquiryAcadDtoList.isEmpty()) {
                                    InquiryAcadDto filteredDto =
                                        filterAndFillAcadProg(inquiryAcadDtoList,
                                            request.getStudentId());

                                    emplid = filteredDto.getEmplid();
                                    campusId = filteredDto.getCampusId();
                                    admitTerm = filteredDto.getAdmitTerm();
                                    acadProg = filteredDto.getAcadProg();
                                    institution = filteredDto.getInstitution();
                                    strm = filteredDto.getStrm();
                                    emplidParse = filteredDto.getEmplid();
                                }
                            }

                            if ((emplid == null || !containsValidCharacters(emplid) ||
                                campusId == null || !containsValidCharacters(campusId) ||
                                admitTerm == null || !containsValidCharacters(admitTerm) ||
                                acadProg == null || !containsValidCharacters(acadProg) ||
                                institution == null || !containsValidCharacters(institution) ||
                                strm == null || !containsValidCharacters(strm)) && rc == null) {

                                AcadProgPersonalDataRequest acadAdmApplProgRequest =
                                    prepareAcadProgPersonalDataRequest(curEmplid, campusId);

                                url = String.format(
                                    "/opcs/sysadm/admapplprog/admapplprog-current-emplid/");

                                inquiryAcadDtoList.clear();

                                inquiryAcadDtoList =
                                    httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                        HttpMethod.GET, acadAdmApplProgRequest,
                                        new ParameterizedTypeReference<>() {
                                        });

                                if (inquiryAcadDtoList != null) {
                                    if (!inquiryDtoList.isEmpty()) {
                                        InquiryAcadDto filteredDto =
                                            filterAndFillAdmApplProg(inquiryAcadDtoList,
                                                request.getStudentId());

                                        emplid = filteredDto.getEmplid();
                                        campusId = filteredDto.getCampusId();
                                        admitTerm = filteredDto.getAdmitTerm();
                                        acadProg = filteredDto.getAcadProg();
                                        institution = filteredDto.getInstitution();
                                        strm = filteredDto.getStrm();
                                        emplidParse = filteredDto.getEmplid();

                                        logger.info("filter dto emplid: " + emplid);
                                    }
                                }
                            }
                        }

                        if ((acadProg != null || institution != null) && rc.isBlank()) {
                            logger.info("@ACAD_PROG IS not NULL AND  @institution IS not NULL");
                            logger.info("current ca Id: {}", request.getCaId());
                            logger.info("current acad prog: {}", acadProg);
                            logger.info("current institution: {}", institution);

                            List<AreaProjection> matrixCAAreaProgList =
                                matrixCaAreaProgService.findAreaDetails(request.getCaId(), acadProg,
                                    institution);

                            if (!matrixCAAreaProgList.isEmpty()) {
                                logger.info("matrixCAAreaProg Found");
                                UPHAreaMaster areaMaster =
                                    filterAndFillMasterArea(matrixCAAreaProgList.get(0), acadProg,
                                        acadProgInq, institutionInq);
                                areaCode = areaMaster.getAreaCode();
                                areaName = areaMaster.getAreaName();
                                logger.info("area code: {}", areaCode);
                                logger.info("area name: {}", areaName);
                            }
                        }

                        if ((emplid == null || !containsValidCharacters(emplid) ||
                            campusId == null || !containsValidCharacters(campusId) ||
                            admitTerm == null || !containsValidCharacters(admitTerm) ||
                            acadProg == null || !containsValidCharacters(acadProg) ||
                            institution == null || !containsValidCharacters(institution) ||
                            strm == null || !containsValidCharacters(strm)) && rc == null) {

                            rc = "33";

                        } else {
                            if (areaCode == null || areaName == null && rc == null) {
                                rc = "26";
                            }
                        }

                        // checking study program & kuota, not first payment
                        OPCSKuota opcsKuota =
                            opcsKuotaService.findProgramStudyAndKuota(areaCode, areaName, strm);

                        if (opcsKuota == null || opcsKuota.getKuotaCur() == null) {
                            kuotaCur = 999999;
                        } else {
                            kuotaCur = opcsKuota.getKuotaCur();
                        }

                        flagUpdateKuota = false;

                        if (kuotaCur != 999999) {

                            AcadProgActionRequest acadProgActionRequest =
                                prepareAcadProgActionRequest(acadProg, emplidParse);

                            url = String.format(
                                "/opcs/sysadm/admapplprog/admapplprog-emplid-acadprog/");

                            admApplProgDtoList.clear();

                            admApplProgDtoList =
                                httpCallService.invokeOpcsService(OPCS_BASE_URL, url,
                                    HttpMethod.GET, acadProgActionRequest,
                                    new ParameterizedTypeReference<>() {
                                    });

                            PsAdmApplProgDto psAdmApplProgDto = null;

                            if (admApplProgDtoList != null) {
                                if (!admApplProgDtoList.isEmpty()) {
                                    psAdmApplProgDto =
                                        filterAdmApplProgFirstPayment(admApplProgDtoList);
                                }
                            }

                            if (psAdmApplProgDto != null) {
                                if (kuotaCur >= 0) {
                                    flagUpdateKuota = true;
                                } else {
                                    List<PaymentTrx> paymentTrxList =
                                        paymentTrxService.findValidTransactions(
                                            request.getStudentId());

                                    if (paymentTrxList.isEmpty()) {
                                        rc = "74";
                                        logger.info("DATA BLOCKING XXXXXXX");
                                    }
                                }
                            }
                        }

                        if (emplidExclude != null) {
                            emplidParse = emplidExclude;
                        }

                        BeasiswaBlock beasiswaExist =
                            beasiswaBlockService.getBeasiswaExist(emplidParse, campusId, emplid);

                        if (beasiswaExist != null && rc.isBlank()) {
                            rc = "55";
                        }

                        logger.info("Emplid parse: {}", emplidParse);
                        logger.info("Rc: {}", rc);

                        if (emplidParse != null && rc.isBlank()) {
                            logger.info(String.format(
                                "INQUIRY OPCS 2014 (SURUCHI) ADMIT_TERM = %s - STRM = %s",
                                admitTerm, strm));
                            CreditInquiryProperties properties = new CreditInquiryProperties();
                            properties.setStudentId(request.getStudentId());
                            properties.setCaId(request.getCaId());
                            properties.setChannelCode(request.getChannelCode());
                            properties.setInquiryDate(inquiryDate);
                            properties.setEmplidParse(emplidParse);
                            properties.setInstitution(institution);
                            properties.setAcadProg(acadProg);
                            properties.setStrm(strm);
                            properties.setInquiryId(inquiryId);
                            properties.setFlagUpdateKuota(
                                (short) (flagUpdateKuota.equals(true) ? 1 : 0));

                            studentCreditResult = creditSuruchiService.process(properties);
                        } else {
                            logger.info("NOT MHS or CAMA");

                            if (!rc.equals("74") && rc.isBlank()) {
                                rc = "33";
                            }
                        }
                    }
                }
            }
        }

        rc = studentCreditResult.getRc();
        nama = studentCreditResult.getNama();
        trxAmount = null;
        if (studentCreditResult.getTrxAmountMoney() != null) {
            trxAmount = studentCreditResult.getTrxAmountMoney().stripTrailingZeros()
                .setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        String ketItemRow1 = studentCreditResult.getKetItemrow1();
        String ketItemRow2 = studentCreditResult.getKetItemrow2();
        String ketItemRow3 = studentCreditResult.getKetItemrow3();
        String ketItemRow4 = studentCreditResult.getKetItemrow4();
        String ketItemRow5 = studentCreditResult.getKetItemrow5();
        BigDecimal itemRow1 = studentCreditResult.getItemRow1();
        BigDecimal itemRow2 = studentCreditResult.getItemRow2();
        BigDecimal itemRow3 = studentCreditResult.getItemRow3();
        BigDecimal itemRow4 = studentCreditResult.getItemRow4();
        BigDecimal itemRow5 = studentCreditResult.getItemRow5();
        areaCode = studentCreditResult.getAreaCode();
        areaName = studentCreditResult.getAreaName();

        if (rc == null || rc.isBlank()) {
            rc = "33";
        }

        if (request.getStudentId() != null) {
            if (!request.getStudentId().equals("900201508000999")) {
                InquiryTrx toSave = prepareInquiryTrx(request.getStudentId(), rc, request.getCaId(),
                    request.getChannelCode(), areaCode, trxAmount, inquiryDate, thnAkd, semAkd,
                    trxTypeId, emplid);
                logger.info("***************************************************");
                logger.info("Inquiry result for Student id: " + request.getStudentId());
                logger.info("***************************************************");
                logger.info("Emplid: " + request.getStudentId() + " Name: " + nama + " Amount: " +
                    trxAmount);
                logger.info("Emplid: " + studentCreditResult.getEmplid() + " Name: " +
                    studentCreditResult.getNama() + " Amount: " +
                    studentCreditResult.getTrxAmountMoney());
                logger.info("***************************************************");

                inquiryTrxService.saveInquiryTrx(toSave);
            }
        }

        responDescription = respondDescriptionService.process(rc);

        if (nama != null) {
            nama.replace(",", "");
        }

        responDescription = respondDescriptionService.process(rc);


        InquiryResponse inquiryResponse =
            prepareInquiryResponse(rc, responDescription, request.getStudentId(), nama, trxAmount,
                request.getCaId(), request.getChannelCode(), ketItemRow1, itemRow1, ketItemRow2,
                itemRow2, ketItemRow3, itemRow3, ketItemRow4, itemRow4, ketItemRow5, itemRow5, null,
                areaCode, areaName);

        emplid = studentCreditResult.getEmplid();
        trxTypeId = studentCreditResult.getTrxTypeId();

        fillResponse(response, true, "success", inquiryResponse);

        if (request.getStudentId() != null) {
            if (!request.getStudentId().isBlank() &&
                !request.getStudentId().equals("900201508000999")) {

                if (request.getStudentId().length() > 11 &&
                    request.getStudentId().startsWith("900")) {
                    InquiryLog inquiryLog =
                        prepareInquiryLog(request.getStudentId(), null, INQUIRY_OUTGOING,
                            inquiryDate);

                    inquiryLogService.saveInquiryLog(inquiryLog);
                } else {
                    String[] dateRange = getFormattedDateRange(inquiryDate);

                    InquiryHeaderOcs inquiryHeaderOcs =
                        inquiryHeaderOcsService.findOngoing(request.getStudentId(), dateRange[0],
                            dateRange[1]);

                    if (inquiryHeaderOcs != null) {
                        inquiryId = String.valueOf(inquiryHeaderOcs.getInquiryId());
                    }

                    if (inquiryId == null || inquiryHeaderOcs == null) {
                        //disable for deadlock temporary
                        // inquiryLogService.updateInquiryLogToNull(request.getStudentId(), null,
                        //     INQUIRY_OUTGOING);

                        inquiryLogService.insertOutgoingInquiryLog(request.getStudentId(), null,
                            INQUIRY_OUTGOING, inquiryDate);
                    } else {
                        InquiryLog inquiryLog =
                            prepareInquiryLog(request.getStudentId(), inquiryId, INQUIRY_OUTGOING,
                                inquiryDate);

                        inquiryLogService.saveInquiryLog(inquiryLog);
                    }
                }
            }
        }
        logger.info(
            "====================================================================================");

        return response;
    }

    private InquiryTrx prepareInquiryTrx(String studentId, String respondCode, String caId,
                                         String channelCode, String areaCode, BigDecimal trxAmount,
                                         LocalDateTime inquiryDate, String tahunAkad,
                                         String semAkad, String trxTypeId, String emplid) {
        InquiryTrx toSave = new InquiryTrx();

        toSave.setStudentId(studentId);
        toSave.setResponCode(respondCode);
        toSave.setCaId(caId);
        toSave.setChannelCode(channelCode);
        toSave.setAreaCode(areaCode);
        toSave.setTrxAmount(trxAmount);
        toSave.setInquiryDate(inquiryDate);
        toSave.setThnAkd(tahunAkad);
        toSave.setSemAkd(!semAkad.isBlank() ? safeLong(semAkad) : null);
        toSave.setTrxTypeId(trxTypeId);
        toSave.setEmplId(emplid);

        return toSave;
    }

    private Long safeLong(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? null : Long.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private ValidateExcludeRequest prepareEmplidExcludeRequest(InquiryRequest request,
                                                               PsNimHistoryDto nim, String emplid) {
        ValidateExcludeRequest excludeEmplidRequest = new ValidateExcludeRequest();
        excludeEmplidRequest.setStudentId(request.getStudentId());
        excludeEmplidRequest.setEmplid(emplid);
        excludeEmplidRequest.setCurrentEmplid(nim.getCurrentEmplid());
        return excludeEmplidRequest;
    }

    private AcadProgPersonalDataRequest prepareAcadProgPersonalDataRequest(String curEmplid,
                                                                           String campusId) {
        AcadProgPersonalDataRequest acadProgRequest = new AcadProgPersonalDataRequest();
        acadProgRequest.setCurrentEmplid(curEmplid);
        acadProgRequest.setCampusId(campusId);
        return acadProgRequest;
    }

    private AcadProgActionRequest prepareAcadProgActionRequest(String acadProg,
                                                               String emplidParse) {
        AcadProgActionRequest acadProgActionRequest = new AcadProgActionRequest();

        acadProgActionRequest.setAcadProg(acadProg);
        acadProgActionRequest.setEmplid(emplidParse);
        return acadProgActionRequest;
    }

    private InquiryResponse prepareInquiryResponse(String responCode, String responDescription,
                                                   String studentId, String nama,
                                                   BigDecimal trxAmount, String caId,
                                                   String channelCode, String ketItemRow1,
                                                   BigDecimal itemRow1, String ketItemRow2,
                                                   BigDecimal itemRow2, String ketItemRow3,
                                                   BigDecimal itemRow3, String ketItemRow4,
                                                   BigDecimal itemRow4, String ketItemRow5,
                                                   BigDecimal itemRow5, String dueDate,
                                                   String areaCode, String areaName) {
        InquiryResponse response = new InquiryResponse();

        response.setResponCode(responCode);
        response.setResponDescription(responDescription);
        response.setStudentId(studentId);
        response.setNama(nama);
        response.setTrxAmount(trxAmount != null ? trxAmount.toPlainString() : null);
        response.setCaId(caId);
        response.setChannelCode(channelCode);
        response.setKetItemRow1(ketItemRow1);
        response.setItemRow1(itemRow1 != null ? itemRow1.toPlainString() : "0");
        response.setKetItemRow2(ketItemRow2);
        response.setItemRow2(itemRow2 != null ? itemRow2.toPlainString() : "0");
        response.setKetItemRow3(ketItemRow3);
        response.setItemRow3(itemRow3 != null ? itemRow3.toPlainString() : "0");
        response.setKetItemRow4(ketItemRow4);
        response.setItemRow4(itemRow4 != null ? itemRow4.toPlainString() : "0");
        response.setKetItemRow5(ketItemRow5);
        response.setItemRow5(itemRow5 != null ? itemRow5.toPlainString() : "0");
        response.setDueDate(dueDate);
        response.setAreaCode(areaCode);
        response.setAreaName(areaName);

        return response;
    }

    public String[] getFormattedDateRange(LocalDateTime inquiryDate) {
        LocalDateTime roundedDate = inquiryDate.truncatedTo(ChronoUnit.MILLIS);

        // Create a small range of ±0.5ms
        LocalDateTime startDate = roundedDate.minusNanos(2000000);  // 0.5ms before
        LocalDateTime endDate = roundedDate.plusNanos(2000000);     // 0.5ms after

        // Format the start and end date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        String formattedStartDate = startDate.format(formatter);
        String formattedEndDate = endDate.format(formatter);

        return new String[] {formattedStartDate, formattedEndDate};
    }

    private PsAdmApplProgDto filterAdmApplProgFirstPayment(
        List<PsAdmApplProgDto> admApplProgDtoList) {

        return admApplProgDtoList.stream().filter(dto -> dto.getProgAction().equals("ADMT"))
            .findFirst().orElse(null);
    }

    private UPHAreaMaster filterAndFillMasterArea(AreaProjection area, String acadProg,
                                                  String acadProgInq, String institutionInq) {
        UPHAreaMaster areaMaster = UPHAreaMaster.builder().areaCode(area.getAreaCode())
            .areaName(area.getAreaName())
            .build();

        acadProg = (acadProg == null) ? acadProgInq : acadProg;

        if (area.getAreaCode().isBlank()) {
            List<UPHAreaMaster> uphAreaMasterList =
                uphAreaMasterService.findByInstitution(institutionInq);

            UPHAreaMaster uphAreaMaster = uphAreaMasterList.get(0);

            areaMaster.setAreaCode(uphAreaMaster.getAreaCode());
            areaMaster.setAreaName(uphAreaMaster.getAreaName());
        }

        return areaMaster;
    }

    private InquiryAcadDto filterAndFillAdmApplProg(List<InquiryAcadDto> source, String studentId) {
        InquiryAcadDto filteredDto = source.stream().filter(
            dto -> dto.getEmplid() != null && !dto.getEmplid().trim().isEmpty() &&
                dto.getCampusId() != null && !dto.getCampusId().trim().isEmpty() &&
                dto.getAcadProg() != null && !dto.getAcadProg().trim().isEmpty() &&
                dto.getAdmitTerm() != null && !dto.getAdmitTerm().trim().isEmpty() &&
                dto.getInstitution() != null && !dto.getInstitution().trim().isEmpty() &&
                dto.getStrm() != null && !dto.getStrm().trim().isEmpty()).findFirst().orElse(null);
        return filteredDto;
    }

    private InquiryAcadDto filterAndFillAcadProg(List<InquiryAcadDto> source, String studentId) {
        InquiryAcadDto filteredDto = source.stream().filter(
            dto -> dto.getEmplid() != null && !dto.getEmplid().trim().isEmpty() &&
                dto.getAcadProg() != null && !dto.getAcadProg().trim().isEmpty() &&
                dto.getAdmitTerm() != null && !dto.getAdmitTerm().trim().isEmpty() &&
                dto.getInstitution() != null && !dto.getInstitution().trim().isEmpty() &&
                dto.getStrm() != null && !dto.getStrm().trim().isEmpty()).findFirst().orElse(null);
        return filteredDto;
    }


    private boolean containsValidCharacters(String value) {
        String trimmedValue = value.trim();
        return !trimmedValue.isEmpty() && trimmedValue.matches(".*\\S.*");
    }

    private String filterAndGetExcludedEmplid(List<PsUsfWpExcludeDto> psUsfWpExcludeDtoList,
                                              String emplid, String studentId,
                                              String currentEmplid) {
        List<PsUsfWpExcludeDto> filteredList = psUsfWpExcludeDtoList.stream().filter(
            dto -> dto.getEmplid() != emplid || dto.getEmplid() != studentId ||
                dto.getEmplid() != currentEmplid).toList();

        if (filteredList.isEmpty()) {
            throw new RuntimeException("No valid wp exlcude data found");
        }

        return filteredList.get(0).getEmplid();
    }

    private InquiryAcadDto filterAndFillStudentInquiry(List<InquiryAcadDto> inquiryAcadDtoList,
                                                       String studentId) {
        if (!inquiryAcadDtoList.isEmpty()) {
            List<InquiryAcadDto> filteredList = inquiryAcadDtoList.stream().filter(
                dto -> dto.getEmplid() != null && dto.getCampusId() != null &&
                    dto.getAdmitTerm() != null && dto.getAcadProg() != null &&
                    dto.getInstitution() != null && dto.getStrm() != null &&
                    !dto.getEmplid().trim().isEmpty() && !dto.getCampusId().trim().isEmpty() &&
                    !dto.getAdmitTerm().trim().isEmpty() && !dto.getAcadProg().trim().isEmpty() &&
                    !dto.getInstitution().trim().isEmpty()).toList();

            if (filteredList.isEmpty()) {
                logger.info("No valid inquiry data found for student: " + studentId);
                return null;
            }

            return filteredList.get(0);
        }

        return null;
    }

    private void fillResponse(BaseValueResponse response, boolean success, String message,
                              Object value) {
        response.setSuccess(success);
        response.setMessage(message);
        response.setValue(value);
    }

    private String getLatestInquiryId() {
        long millis = System.currentTimeMillis();

        String nanoSuffix = String.valueOf(System.nanoTime()).substring(7);
        String randomPart = UUID.randomUUID().toString().replace("-", "").substring(0, 6);

        return millis + nanoSuffix + randomPart;
    }

    private InquiryLog prepareInquiryLog(String studentId, String inquiryId, String eventName,
                                         LocalDateTime inquiryDate) {
        InquiryLog inquiryLog = new InquiryLog();
        inquiryLog.setInquiryId(inquiryId == null || inquiryId.isEmpty() ? null : inquiryId);
        inquiryLog.setStudentId(studentId);
        inquiryLog.setEventName(eventName);
        inquiryLog.setTimeEvent(inquiryDate);
        return inquiryLog;
    }

    private boolean isValidStudentId(String studentId) {
        if (studentId == null || studentId.equals("900201508000999")) {
            return false;
        }
        return !(studentId.length() > 11 && studentId.startsWith("900"));
    }
}
