package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.misc.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.entity.BlokKdPiutang;
import valid.uph.payment.entity.CAFee;
import valid.uph.payment.entity.CreditBalance;
import valid.uph.payment.entity.InquiryDetailOcs;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.entity.InquiryHeaderOcs2;
import valid.uph.payment.entity.InquiryTimeProjection;
import valid.uph.payment.entity.ScreenLayoutMaster;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.entity.StudentTypeMaster;

import valid.uph.payment.model.dto.InquiryItemDto;
import valid.uph.payment.model.dto.PsAcadProgDto;
import valid.uph.payment.model.dto.PsNimHistoryDto;
import valid.uph.payment.model.dto.PsUsfWpExcludeDto;
import valid.uph.payment.model.properties.CreditBalanceProperties;
import valid.uph.payment.model.properties.CreditInquiryProperties;
import valid.uph.payment.model.properties.CreditPaymentProperties;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.model.request.ValidateExcludeRequest;
import valid.uph.payment.service.entity.BlokKdPiutangService;
import valid.uph.payment.service.entity.CaFeeService;
import valid.uph.payment.service.entity.InquiryDetailOcsService;
import valid.uph.payment.service.entity.InquiryHeaderOcs2Service;
import valid.uph.payment.service.entity.InquiryHeaderOcsService;
import valid.uph.payment.service.entity.MatrixCaAreaProgService;
import valid.uph.payment.service.entity.PaymentTrxService;
import valid.uph.payment.service.entity.ScreentLayoutMasterService;
import valid.uph.payment.service.entity.StudentCaScreenStrukLayoutService;
import valid.uph.payment.service.entity.StudentTypeMasterService;

/**
 * Service implementation for inquiry student credit (suruchi).
 */
@Service
@RequiredArgsConstructor
public class CreditSuruchiService {

    private static final Logger logger = LoggerFactory.getLogger(CreditSuruchiService.class);

    private final OpcServiceProperties opcServiceProperties;
    private final HttpCallService httpCallService;
    private final MatrixCaAreaProgService matrixCaAreaProgService;
    private final PaymentTrxService paymentTrxService;
    private final BlokKdPiutangService blokKdPiutangService;
    private final StudentTypeMasterService studentTypeMasterService;
    private final StudentCaScreenStrukLayoutService strukLayoutService;
    private final CaFeeService caFeeService;
    private final InquiryHeaderOcsService inquiryHeaderOcsService;
    private final InquiryDetailOcsService inquiryDetailOcsService;
    private final InquiryHeaderOcs2Service inquiryHeaderOcs2Service;
    private final ScreentLayoutMasterService screentLayoutMasterService;

    private static final String LOG_LINE_BREAK = "************************************************************************************";

    public StudentCreditResult process(CreditInquiryProperties properties) {
        logger.info(LOG_LINE_BREAK);
        logger.info("Starting credit suruchi sercie");
        StudentCreditResult result = new StudentCreditResult();

        String url = "";
        List<CreditPaymentProperties> firstCreditPayment = new ArrayList<>();
        List<InquiryItemDto> inquiryItemDtoList = new ArrayList<>();
        List<PsNimHistoryDto> nimHistoryDtoList = new ArrayList<>();
        List<PsUsfWpExcludeDto> psUsfWpExcludeDtoList = new ArrayList<>();
        List<CreditBalanceProperties> creditBalancePropertiesList = new ArrayList<>();
        List<PsAcadProgDto> acadProgDtoList = new ArrayList<>();

        String inquiryIdPrev = null;
        String inquiryId = properties.getInquiryId();

        String rc = "";
        String ketItemRow1 = null;
        String ketItemRow2 = null;
        String ketItemRow3 = null;
        String ketItemRow4 = null;
        String ketItemRow5 = null;
        BigDecimal itemRow1 = null;
        BigDecimal itemRow2 = null;
        BigDecimal itemRow3 = null;
        BigDecimal itemRow4 = null;
        BigDecimal itemRow5 = null;

        String areaCode = null;
        String areaName = null;
        LocalDateTime sccRowAddDttm = null;
        LocalDateTime lastSccRowAddDttm = null;
        String emplid = null ;
        String curEmplid = null ;
        String campusId = null ;
        String emplidExclude = null ;
        String emplidParse = properties.getEmplidParse();
        BigDecimal sumPiutangAmt = null;
        BigDecimal saldoPiutang = null;
        BigDecimal totalPiutang = null;
        BigDecimal feeTrxToStudent = null;
        BigDecimal totalDenda = null;
        BigDecimal trxAmount = null;

        String trxTypeId = null;
        String name = null;
        Long thnMasuk = null;
        Long thnAkd = null;
        String semAkd = null;
        String studentTypeId = null;
        BigDecimal minTrxAmount = null;
        BigDecimal byPassMinAmountTrx = null;
        BigDecimal feeMinAmtTrxToStudent = null;
        BigDecimal feeNormalAmtTrxToStudent = null;
        Short screenLayoutId = null;
        BigDecimal feeBaseTotal = null;
        BigDecimal minTrxAmountCa = null;
        BigDecimal maxTrxAmountCa = null;

        List<AreaProjection> areaDetails =
            matrixCaAreaProgService.findAreaDetails(properties.getCaId(), properties.getAcadProg(),
                properties.getInstitution());
                
        if (!areaDetails.isEmpty()) {
            AreaProjection matrixCAAreaProg = areaDetails.get(0);

            areaCode = matrixCAAreaProg.getAreaCode();
            areaName = matrixCAAreaProg.getAreaName();
        }

        if (areaCode == null || areaDetails == null) {
            rc = "26";
        }

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();



        url = String.format(
            "/opcs/sysadm/epayinqry/inqry-institution-emplidparse?institution=%s&emplidParse=%s",
            properties.getInstitution(), properties.getEmplidParse());

        inquiryItemDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (inquiryItemDtoList == null) {
            rc = "55";
            result.setRc(rc);
            result.setNama(name);
            result.setTrxAmountMoney(trxAmount);
            result.setTrxTypeId(trxTypeId);
            result.setKetItemrow1(ketItemRow1);
            result.setKetItemrow2(ketItemRow2);
            result.setKetItemrow3(ketItemRow3);
            result.setKetItemrow4(ketItemRow4);
            result.setKetItemrow5(ketItemRow5);
            result.setItemRow1(itemRow1);
            result.setItemRow2(itemRow2);
            result.setItemRow3(itemRow3);
            result.setItemRow4(itemRow4);
            result.setItemRow5(itemRow5);
            result.setAreaCode(areaCode);
            result.setAreaName(areaName);
            result.setEmplid(emplid);
            logger.info(LOG_LINE_BREAK);
            
            logger.info("rc: {} inquiryItemDtoList is null", rc);
            return result;
        }

        sccRowAddDttm = inquiryItemDtoList.get(0).getSccRowAddDttm();


        InquiryTimeProjection inquiryTimeProjection = null;


        try {
            inquiryTimeProjection =
                paymentTrxService.findLatestValidTransaction(properties.getEmplidParse());
        } catch (Exception ex) {
            logger.info(ex.getMessage());
        }

        if (inquiryTimeProjection != null) {
            lastSccRowAddDttm = inquiryTimeProjection.getLastSccRowAddDttm();
        }

        if (lastSccRowAddDttm != null) {
            if (lastSccRowAddDttm.isEqual(sccRowAddDttm)) {
                rc = "55";
                logger.info("rc: {} lastSccRowAddDttm isEqual sccRowAddDttm", rc);
            }
        }


        for (InquiryItemDto dto : inquiryItemDtoList) {

            List<BlokKdPiutang> exists = blokKdPiutangService.findByIdentity(dto.getItemType());

            if (exists.isEmpty()) {
                CreditPaymentProperties targetEntity = new CreditPaymentProperties();

                String kdPiut = mapPiutangCode(dto);

                targetEntity.setEmplid(dto.getEmplid());
                targetEntity.setCampusId(dto.getCampusId());
                targetEntity.setName(dto.getName());
                targetEntity.setJenjang(dto.getAcadCareer());
                targetEntity.setThnMasuk(safeLong(dto.getAcadYear()));
                targetEntity.setPiutangSem(properties.getStrm());
                targetEntity.setPiutangThn(dto.getAcadYearCl());
                targetEntity.setKdPiut(kdPiut);
                targetEntity.setDueDate(dto.getDueDt() != null ? dto.getDueDt() : defaultDate());
                targetEntity.setSemAkd(properties.getStrm());
                targetEntity.setThnAkd(
                    dto.getAcadYearCl().trim().equals("") ? safeLong(dto.getAcadYear()) :
                        safeLong(dto.getAcadYearCl()));
                targetEntity.setItemNbr(dto.getItemNbr());
                targetEntity.setItemType(dto.getItemType());
                targetEntity.setItemAmt(dto.getUsfFaAmt());
                targetEntity.setSccRowAddDttm(dto.getSccRowAddDttm());

                firstCreditPayment.add(targetEntity);
            }
        }


        emplid = firstCreditPayment.get(0).getEmplid();
        campusId = firstCreditPayment.get(0).getCampusId();

        url =
            String.format("/opcs/sysadm/nimhistory/nim-inquiry?campusId=%s&studentId=%s", campusId,
                properties.getStudentId());

        nimHistoryDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (nimHistoryDtoList != null && !nimHistoryDtoList.isEmpty()) {
            curEmplid = nimHistoryDtoList.get(0).getCurrentEmplid();

            if (!curEmplid.equals(emplid)) {
                ValidateExcludeRequest excludeEmplidRequest =
                    prepareValidateExcludeRequest(properties, emplid);

                url = String.format("/opcs/sysadm/wpexclude/get-exclude-emplid");

                psUsfWpExcludeDtoList =
                    httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET,
                        excludeEmplidRequest, new ParameterizedTypeReference<>() {
                        });

                if (psUsfWpExcludeDtoList != null) {
                    List<PsUsfWpExcludeDto> filteredList =
                        psUsfWpExcludeDtoList.stream().filter(dto -> dto.getEmplid().equals(emplidParse))
                            .toList();

                    if (!filteredList.isEmpty()) {
                        emplidExclude = filteredList.get(0).getEmplid();
                    }

                    if (emplidExclude != null) {
                        emplid =
                            (!emplidExclude.isEmpty() && !emplidExclude.isBlank()) ? emplidExclude : emplid;
                    }
                }

                curEmplid = emplid;

                if (emplidExclude != null && !emplidExclude.isBlank()) {
                    emplid = emplidExclude;
                    curEmplid = emplid;
                } else {
                    rc = "33";
                    result.setRc(rc);
                    result.setNama(name);
                    result.setTrxAmountMoney(trxAmount);
                    result.setTrxTypeId(trxTypeId);
                    result.setKetItemrow1(ketItemRow1);
                    result.setKetItemrow2(ketItemRow2);
                    result.setKetItemrow3(ketItemRow3);
                    result.setKetItemrow4(ketItemRow4);
                    result.setKetItemrow5(ketItemRow5);
                    result.setItemRow1(itemRow1);
                    result.setItemRow2(itemRow2);
                    result.setItemRow3(itemRow3);
                    result.setItemRow4(itemRow4);
                    result.setItemRow5(itemRow5);
                    result.setAreaCode(areaCode);
                    result.setAreaName(areaName);
                    result.setEmplid(emplid);
                    logger.info(LOG_LINE_BREAK);
                    return result;
                }
            }
            
        } else {
            ValidateExcludeRequest excludeEmplidRequest = prepareValidateExcludeRequest(properties, emplid);

            url = String.format("/opcs/sysadm/wpexclude/get-exclude-emplid");


            psUsfWpExcludeDtoList =
                httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET,
                    excludeEmplidRequest, new ParameterizedTypeReference<>() {
                    });

            if (psUsfWpExcludeDtoList != null) {
                List<PsUsfWpExcludeDto> filteredList =
                    psUsfWpExcludeDtoList.stream().filter(dto -> dto.getEmplid().equals(emplidParse))
                        .toList();
                if (!filteredList.isEmpty()) {
                    emplidExclude = filteredList.get(0).getEmplid();
                }

                if (emplidExclude != null) {
                    emplid =
                        (!emplidExclude.isEmpty() && !emplidExclude.isBlank()) ? emplidExclude : emplid;
                }
            }

            curEmplid = emplid;
        }

        if (emplid == null || campusId == null) {
            ValidateExcludeRequest excludeEmplidRequest = prepareValidateExcludeRequest(properties, emplid);

            url = String.format("/opcs/sysadm/wpexclude/get-exclude-emplid", OPCS_BASE_URL);

            psUsfWpExcludeDtoList.clear();

            psUsfWpExcludeDtoList =
                httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET,
                    excludeEmplidRequest, new ParameterizedTypeReference<>() {
                    });

            if (psUsfWpExcludeDtoList != null) {
                List<PsUsfWpExcludeDto> filteredList =
                    psUsfWpExcludeDtoList.stream().filter(dto -> dto.getEmplid().equals(emplidParse))
                        .toList();

                if (!filteredList.isEmpty()) {
                    emplidExclude = filteredList.get(0).getEmplid();
                }

                if (emplidExclude != null) {
                    emplid =
                        (!emplidExclude.isEmpty() && !emplidExclude.isBlank()) ? emplidExclude : emplid;
                }
            }

            curEmplid = emplid;

            if (emplidExclude == null) {
                curEmplid = emplid;
            } else {
                rc = "55";
                result.setRc(rc);
                result.setNama(name);
                result.setTrxAmountMoney(trxAmount);
                result.setTrxTypeId(trxTypeId);
                result.setKetItemrow1(ketItemRow1);
                result.setKetItemrow2(ketItemRow2);
                result.setKetItemrow3(ketItemRow3);
                result.setKetItemrow4(ketItemRow4);
                result.setKetItemrow5(ketItemRow5);
                result.setItemRow1(itemRow1);
                result.setItemRow2(itemRow2);
                result.setItemRow3(itemRow3);
                result.setItemRow4(itemRow4);
                result.setItemRow5(itemRow5);
                result.setAreaCode(areaCode);
                result.setAreaName(areaName);
                result.setEmplid(emplid);
                logger.info(LOG_LINE_BREAK);

                logger.info("rc: {} emplidExclude is not null", rc);
                return result;
            }
        }

        fillCreditBalance(creditBalancePropertiesList, firstCreditPayment, inquiryId);
        BigDecimal sum = BigDecimal.ZERO;

        for (CreditBalanceProperties source : creditBalancePropertiesList) {
            sum = sum.add(source.getSaldoPiutang());
        }


        sumPiutangAmt = sum;
        saldoPiutang = sumPiutangAmt;
        totalPiutang = sumPiutangAmt;
        CreditPaymentProperties source = firstCreditPayment.get(0);

        if (source.getThnMasuk() != null && source.getThnAkd() != null &&
            source.getJenjang() != null) {
            if (source.getThnMasuk().equals(source.getThnAkd()) &&
                source.getJenjang().equals("S1")) {
                trxTypeId = "800";
            } else if (source.getThnMasuk() < source.getThnAkd() &&
                source.getJenjang().equals("S1")) {
                trxTypeId = "700";
            } else if (source.getThnMasuk() < source.getThnAkd() &&
                source.getJenjang().equals("S2")) {
                trxTypeId = "600";
            } else {
                trxTypeId = "OCS";
            }
        }


        name = source.getName().replace(",", " ");
        thnMasuk = source.getThnMasuk();
        thnAkd = source.getThnAkd();
        semAkd = source.getSemAkd();

        if (thnMasuk == null) {
            thnMasuk = safeLong(properties.getStrm());
        }


        studentTypeId = studentTypeId != null ? studentTypeId : "10";

        String studentTypeName = "";
        StudentTypeMaster studentTypeMaster = null;


        if (trxTypeId != null) {
            if (trxTypeId.equals("700") || trxTypeId.equals("600")) {
                studentTypeName = "MAHASISWA%";
                studentTypeMaster = studentTypeMasterService.findStudentTypeMasterForMahasiswa(
                    String.valueOf(thnAkd), String.valueOf(thnMasuk));
            } else {
                studentTypeName = "CAMA";
                studentTypeMaster = studentTypeMasterService.findStudentTypeMasterForCama();
            }
        }

        if (studentTypeName != null) {
            if (studentTypeName.equals("MAHASISWA%")) {
                studentTypeId = studentTypeMaster != null ? studentTypeMaster.getStudentTypeId() : "20";
            } else {
                studentTypeId = studentTypeMaster != null ? studentTypeMaster.getStudentTypeId() : "10";
            }
        }

        if (studentTypeMaster != null) {
            minTrxAmount = studentTypeMaster.getMinTrxAmount();
            byPassMinAmountTrx = studentTypeMaster.getByPassMinAmountTrx();
            feeMinAmtTrxToStudent = studentTypeMaster.getFeeMinAmtTrxToStudent();
            feeNormalAmtTrxToStudent = studentTypeMaster.getFeeNormalAmtTrxToStudent();
        } else {
            minTrxAmount = BigDecimal.ZERO;
            byPassMinAmountTrx = BigDecimal.ZERO;
            feeMinAmtTrxToStudent = BigDecimal.ZERO;
            feeNormalAmtTrxToStudent = BigDecimal.ZERO;
        }
         if (areaCode != null && thnMasuk != null) {
            if (areaCode.equals("200") && thnMasuk > 2017) {
                studentTypeId = "65";
            } else if (areaCode.equals("200") && thnMasuk < 2017) {
                studentTypeId = "10";
            } else if (areaCode.equals("100")) {
                studentTypeId = "10";
            } else {
                studentTypeId = "10";
            }
        }

        List<StudentCAScreenStrukLayout> strukLayout =
            strukLayoutService.findByTypeAndCaId(String.valueOf(studentTypeId),
                properties.getCaId(), areaCode);

        if (!strukLayout.isEmpty()) {
            screenLayoutId = strukLayout.get(0).getScreenLayoutId();
        }

        List<CAFee> caFeeList = caFeeService.findByCaId(properties.getCaId());
        if (!caFeeList.isEmpty()) {
            CAFee caFee = caFeeList.get(0);
            feeBaseTotal = caFee.getFeeBaseTotal();
            minTrxAmountCa = caFee.getMinTrxAmmount();
            maxTrxAmountCa = caFee.getMaxTrxAmmount();
        } else {
            feeBaseTotal = BigDecimal.ZERO;
            minTrxAmountCa = BigDecimal.ZERO;
            maxTrxAmountCa = BigDecimal.ZERO;
        }

        if (screenLayoutId == null) {
            rc = "59";
            logger.info("rc: {} screen layout id is null", rc);
        }

        totalPiutang = totalPiutang != null ? totalPiutang : BigDecimal.ZERO;
        totalDenda = totalDenda != null ? totalDenda : BigDecimal.ZERO;
        saldoPiutang = saldoPiutang != null ? saldoPiutang : BigDecimal.ZERO;

        feeTrxToStudent = BigDecimal.ZERO;
        feeBaseTotal = BigDecimal.ZERO;

        BigDecimal totalAmount = totalPiutang.add(totalDenda);

        if (totalAmount.compareTo(BigDecimal.ZERO) <= 0 ||
            saldoPiutang.compareTo(BigDecimal.ZERO) <= 0) {
            rc = "54";
            logger.info("rc: {} totalAmount & saldoPiutang is less than 0", rc);
        } else {
            if (!caFeeList.isEmpty()) {
                if (totalAmount.compareTo(minTrxAmountCa) < 0 ||
                    totalAmount.compareTo(maxTrxAmountCa) > 0 || "55".equals(rc) ||
                    totalAmount.compareTo(BigDecimal.ZERO) <= 0) {

                    rc = (totalAmount.compareTo(BigDecimal.ZERO) <= 0 ||
                        saldoPiutang.compareTo(BigDecimal.ZERO) <= 0) ? "54" : "55";
                }
                logger.info("rc: {} ca fee list is empty invalid totalAmount", rc);
            } else {
                if (BigDecimal.ZERO.equals(byPassMinAmountTrx)) {
                    if (totalAmount.compareTo(minTrxAmount) < 0) {
                        feeTrxToStudent = feeMinAmtTrxToStudent.multiply(feeBaseTotal);
                    } else {
                        feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
                    }
                } else {
                    feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
                }


            }
        }

        BigDecimal studentFee = feeTrxToStudent != null ? feeTrxToStudent : BigDecimal.ZERO;

        creditBalancePropertiesList.add(
            new CreditBalanceProperties(String.valueOf(inquiryId), "F", studentFee));

        totalPiutang = (totalPiutang != null) ? totalPiutang : BigDecimal.ZERO;
        totalDenda = (totalDenda != null) ? totalDenda : BigDecimal.ZERO;

        trxAmount = studentFee.add(totalPiutang).add(totalDenda);

        if (rc.isEmpty() || rc.equals("")) {
            rc = "00";

            if (!creditBalancePropertiesList.isEmpty()) {
                if (properties.getInquiryId() != null) {
                    inquiryIdPrev = properties.getInquiryId();
                }

                InquiryHeaderOcs header =
                    prepareInquiryHeaderOcs(firstCreditPayment.get(0), properties, rc, campusId, trxAmount, name,  thnAkd,  thnMasuk,  semAkd);

                if (header != null) {
                    inquiryHeaderOcsService.saveInquiryHeaderOcs(header);
                }

                inquiryId = header.getInquiryId();

                if (inquiryId != null && inquiryIdPrev != null) {
                    if (inquiryIdPrev.equals(inquiryId)) {
                        List<InquiryDetailOcs> target =
                            prepareInquiryDetailOcs(firstCreditPayment, properties, inquiryId);

                        inquiryDetailOcsService.saveInquiryDetailOcs(target);
                    }
                }

                url = String.format("/opcs/sysadm/acadprog/acadprog-data-headerocs2/%s",
                    properties.getEmplidParse());

                acadProgDtoList =
                    httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                        new ParameterizedTypeReference<>() {
                        });

                InquiryHeaderOcs2 target =
                    prepareInquiryHeaderOcs2(acadProgDtoList, properties, "SURUCHI", inquiryId);

                inquiryHeaderOcs2Service.saveHeaderOcs2(target);

                List<ScreenLayoutMasterSummary> resultSummary = new ArrayList<>();

                if (!creditBalancePropertiesList.isEmpty()) {
                    List<CreditBalance> creditBalances =
                        prepareCreditBalances(creditBalancePropertiesList, inquiryId);

                    List<ScreenLayoutMaster> screenLayoutMasterList =
                        screentLayoutMasterService.findLayoutMasterInquiry(screenLayoutId);

                    // Build a lookup map for faster access
                    Map<String, ScreenLayoutMaster> layoutMap = screenLayoutMasterList.stream()
                        .collect(
                            Collectors.toMap(ScreenLayoutMaster::getKdPiut, Function.identity(),
                                (existing, duplicate) -> {
                                    logger.warn(
                                        "Duplicate kdPiut '{}' found in ScreenLayoutMaster. Using first entry.",
                                        existing.getKdPiut());
                                    return existing;
                                }));

                    // Group and sum trx by rowNo
                    Map<Short, ScreenLayoutMasterSummary> groupedByRow = new HashMap<>();

                    for (CreditBalance cb : creditBalances) {
                        if (!cb.getInquiryId().equals(inquiryId) ||
                            cb.getSaldoPiutang().compareTo(BigDecimal.ZERO) <= 0) {
                            continue;
                        }

                        ScreenLayoutMaster layout = layoutMap.get(cb.getKdPiut());
                        if (layout == null) {
                            logger.warn("No ScreenLayoutMaster found for kdPiut '{}'",
                                cb.getKdPiut());
                            continue;
                        }

                        Short rowNo = layout.getRowNo();
                        String descRow = layout.getDescRow();

                        groupedByRow.compute(rowNo, (key, existing) -> {
                            if (existing == null) {
                                ScreenLayoutMasterSummary summary = new ScreenLayoutMasterSummary();
                                summary.setRowNo(rowNo);
                                summary.setDescRow(descRow);
                                summary.setTrx(cb.getSaldoPiutang());
                                return summary;
                            } else {
                                existing.setTrx(existing.getTrx().add(cb.getSaldoPiutang()));
                                return existing;
                            }
                        });
                    }

                    resultSummary = groupedByRow.values().stream()
                        .sorted(Comparator.comparing(ScreenLayoutMasterSummary::getRowNo)).toList();
                }

                List<ScreenLayoutMasterSummary> distinctResults = resultSummary.stream().distinct().toList();

                for (ScreenLayoutMasterSummary summary : distinctResults) {
                    switch (summary.getRowNo()) {
                        case 1:
                            ketItemRow1 = summary.getDescRow();
                            itemRow1 = summary.getTrx();
                            break;
                        case 2:
                            ketItemRow2 = summary.getDescRow();
                            itemRow2 = summary.getTrx();
                            break;
                        case 3:
                            ketItemRow3 = summary.getDescRow();
                            itemRow3 = summary.getTrx();
                            break;
                        case 4:
                            ketItemRow4 = summary.getDescRow();
                            itemRow4 = summary.getTrx();
                            break;
                        case 5:
                            ketItemRow5 = summary.getDescRow();
                            itemRow5 = summary.getTrx();
                            break;
                        default:
                            break;
                    }
                }

            } else {
                if (!rc.isEmpty()) {
                    rc = "99";
                }

            }
        }


        result.setRc(rc);
        result.setNama(name);
        result.setTrxAmountMoney(trxAmount);
        result.setTrxTypeId(trxTypeId);
        result.setKetItemrow1(ketItemRow1);
        result.setKetItemrow2(ketItemRow2);
        result.setKetItemrow3(ketItemRow3);
        result.setKetItemrow4(ketItemRow4);
        result.setKetItemrow5(ketItemRow5);
        result.setItemRow1(itemRow1);
        result.setItemRow2(itemRow2);
        result.setItemRow3(itemRow3);
        result.setItemRow4(itemRow4);
        result.setItemRow5(itemRow5);
        result.setAreaCode(areaCode);
        result.setAreaName(areaName);
        result.setEmplid(emplid);
        logger.info("Finishing credit suruchi sercie");
        logger.info(LOG_LINE_BREAK);
        return result;
    }

    private ValidateExcludeRequest prepareValidateExcludeRequest(
        CreditInquiryProperties properties, String emplid) {
        ValidateExcludeRequest excludeEmplidRequest = new ValidateExcludeRequest();
        excludeEmplidRequest.setStudentId(properties.getStudentId());
        excludeEmplidRequest.setEmplid(emplid);
        excludeEmplidRequest.setCurrentEmplid(properties.getEmplidParse());
        return excludeEmplidRequest;
    }

    private List<CreditBalance> prepareCreditBalances(
        List<CreditBalanceProperties> creditBalanceProperties, String inquiryId) {

        List<CreditBalance> creditBalances = creditBalanceProperties.stream().map(prop -> {
            CreditBalance balance = new CreditBalance();
            balance.setKdPiut(prop.getKdPiut());
            balance.setSaldoPiutang(prop.getSaldoPiutang());
            balance.setInquiryId(inquiryId);
            return balance;
        }).toList();
        return creditBalances;
    }

    private InquiryHeaderOcs2 prepareInquiryHeaderOcs2(
        List<PsAcadProgDto> acadProgDtoList,
        CreditInquiryProperties properties,
        String method,
        String inquiryId
    ) {
        InquiryHeaderOcs2 target = new InquiryHeaderOcs2();

        target.setInquiryId(inquiryId);
        target.setInstitution(properties.getInstitution());
        target.setAcadProg(properties.getAcadProg());
        target.setMethod(method);

        if (acadProgDtoList != null) {
            if (!acadProgDtoList.isEmpty()) {
                PsAcadProgDto source = acadProgDtoList.get(0);

                target.setAcadCareer(source.getAcadCareer());
                target.setStdntCarNbr(source.getStdntCarNbr());
                target.setEffdt(source.getEffdt());
                target.setEffseq(source.getEffseq());
                target.setProgStatus(source.getProgStatus());
                target.setProgAction(source.getProgAction());
                target.setActionDt(source.getActionDt());
            }
        }

        return target;
    }

    private List<InquiryDetailOcs> prepareInquiryDetailOcs(
        List<CreditPaymentProperties> secondCreditPayment, CreditInquiryProperties properties,
        String inquiryId) {
        List<InquiryDetailOcs> target = new ArrayList<>();

        Map<Pair<String, LocalDateTime>, List<CreditPaymentProperties>> groupedData =
            secondCreditPayment.stream().collect(Collectors.groupingBy(
                payment -> new Pair<>(payment.getKdPiut(), payment.getDueDate())));

        for (Map.Entry<Pair<String, LocalDateTime>, List<CreditPaymentProperties>> entry : groupedData.entrySet()) {
            Pair<String, LocalDateTime> groupKey = entry.getKey();
            List<CreditPaymentProperties> payments = entry.getValue();

            BigDecimal totalPiutangAwal = payments.stream().map(CreditPaymentProperties::getItemAmt)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalPiutangAmt = payments.stream().map(CreditPaymentProperties::getItemAmt)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            InquiryDetailOcs entity = new InquiryDetailOcs();
            entity.setInquiryId(inquiryId);
            entity.setStudentId(properties.getStudentId());
            entity.setKdPiut(groupKey.a);
            entity.setDueDate(groupKey.b);
            entity.setPiutangAwalPerItem(totalPiutangAwal);
            entity.setPaymentPerItem(BigDecimal.ZERO);
            entity.setPiutangAmt(totalPiutangAmt);

            logger.info(
                "Saving InquiryDetailOcs - StudentId: " + entity.getStudentId() + ", InquiryId: " +
                    entity.getInquiryId() + ", KdPiut: " + entity.getKdPiut() + ", DueDate: " +
                    entity.getDueDate());

            target.add(entity);
        }
        return target;
    }

    private InquiryHeaderOcs prepareInquiryHeaderOcs(CreditPaymentProperties source,
                                                     CreditInquiryProperties properties, String rc, String campusId, BigDecimal trxAmount, String name, Long thnAkd, Long thnMasuk, String semAkd) {
        InquiryHeaderOcs header = new InquiryHeaderOcs();

        header.setStudentId(properties.getStudentId());
        header.setEmplId(properties.getEmplidParse());
        header.setCampusId(campusId);
        header.setNama(name);
        header.setJenjang(source.getJenjang());
        header.setThnMasuk(String.valueOf(source.getThnMasuk()));
        header.setPiutangSem(source.getPiutangSem());
        header.setPiutangThn(source.getPiutangThn());
        header.setCaId(properties.getCaId());
        header.setTrxAmount(trxAmount);
        header.setInquiryDate(properties.getInquiryDate());
        header.setThnAkd(String.valueOf(String.valueOf(thnAkd).isBlank() ? thnMasuk : thnAkd));
        header.setSemAkd((semAkd != null && !semAkd.trim().isBlank()) ? safeLong(semAkd) : null);
        header.setResponCode(rc);
        header.setFlagUpdateKuota(Integer.valueOf(properties.getFlagUpdateKuota()));
        header.setAcadProg(properties.getAcadProg());
        header.setStrm(properties.getStrm());
        header.setSccRowAddDttm(source.getSccRowAddDttm());
        header.setInquiryId(properties.getInquiryId());

        return header;
    }

    private void fillCreditBalance(List<CreditBalanceProperties> target,
                                   List<CreditPaymentProperties> source, String inquiryId) {

        List<CreditBalanceProperties> calculatedBalances = source.stream().collect(
                Collectors.groupingBy(CreditPaymentProperties::getKdPiut,
                    Collectors.mapping(CreditPaymentProperties::getItemAmt,
                        Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)))).entrySet().stream()
            .map(entry -> new CreditBalanceProperties(inquiryId, entry.getKey(), entry.getValue()))
            .toList();

        target.addAll(calculatedBalances);
    }

    private Long safeLong(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? null : Long.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String mapPiutangCode(InquiryItemDto dto) {
        String descr = dto.getDescr();
        String keyword2 = dto.getKeyword2();

        if (containsKeyword(descr, "Tuition Fee") || containsKeyword(keyword2, "Tuition Fee")) {
            return "TUT";
        } else if (containsKeyword(descr, "Student Service Fee") ||
            containsKeyword(keyword2, "Student Service Fee")) {
            return "SSF";
        } else if (containsKeyword(descr, "FSL") || containsKeyword(keyword2, "FSL")) {
            return "FSL";
        } else if (containsKeyword(descr, "SPP") || containsKeyword(keyword2, "SPP")) {
            return "SPP";
        } else if (containsKeyword(descr, "BPP") || containsKeyword(keyword2, "BPP")) {
            return "BPP";
        } else if (containsKeyword(descr, "SKS") || containsKeyword(keyword2, "SKS")) {
            return "SKS";
        } else if (containsKeyword(descr, "HER") || containsKeyword(keyword2, "HER")) {
            return "HER";
        } else if (containsKeyword(descr, "SERAGAM") || containsKeyword(keyword2, "SERAGAM") ||
            containsKeyword(descr, "SRGM") || containsKeyword(keyword2, "SRGM")) {
            return "G";
        } else if (containsKeyword(descr, "LAB") || containsKeyword(keyword2, "LAB")) {
            return "LAB";
        } else if (containsKeyword(descr, "JAS") || containsKeyword(keyword2, "JAS")) {
            return "JAS";
        } else if (containsKeyword(descr, "EBK") || containsKeyword(keyword2, "EBK")) {
            return "EBK";
        } else if (containsKeyword(keyword2, "FEE_LATE") || containsKeyword(keyword2, "FEE_OTH") ||
            containsKeyword(keyword2, "FEE_RTK")) {
            return "OTHER";
        } else {
            return "OTHER";
        }
    }

    private boolean containsKeyword(String source, String keyword) {
        return source != null && source.contains(keyword);
    }

    private LocalDateTime defaultDate() {
        return LocalDateTime.of(1900, 1, 1, 0, 0, 0, 0);
    }
}