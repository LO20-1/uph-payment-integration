package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.misc.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.entity.CAFee;
import valid.uph.payment.entity.CreditBalance;
import valid.uph.payment.entity.InquiryDetailOcs;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.entity.InquiryHeaderOcs2;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.model.dto.CsxInquiryDto;
import valid.uph.payment.model.dto.PsAcadProgDto;
import valid.uph.payment.model.properties.CreditBalanceProperties;
import valid.uph.payment.model.properties.CreditInquiryProperties;
import valid.uph.payment.model.properties.CreditItemProperties;
import valid.uph.payment.model.properties.CreditPaymentProperties;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.PartialPaymentProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.repository.CaFeeRepository;
import valid.uph.payment.repository.CreditBalanceRepository;
import valid.uph.payment.repository.InquiryDetailOcsRepository;
import valid.uph.payment.repository.InquiryHeaderOcs2Repository;
import valid.uph.payment.repository.InquiryHeaderOcsRepository;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;
import valid.uph.payment.repository.ScreenLayoutMasterSummaryRepository;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
import valid.uph.payment.repository.StudentTypeMasterRepository;

/**
 * Service implementation for inquiry student credit (techlogix).
 */
@Service
@RequiredArgsConstructor
public class CreditTechlogixService {

    private static final Logger logger = LoggerFactory.getLogger(CreditTechlogixService.class);

    private final OpcServiceProperties opcServiceProperties;
    private final RestTemplate restTemplate;

    private final StudentTypeMasterRepository studentTypeMasterRepository;
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;
    private final CaFeeRepository caFeeRepository;
    private final InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
    private final InquiryHeaderOcs2Repository inquiryHeaderOcs2Repository;
    private final InquiryDetailOcsRepository inquiryDetailOcsRepository;
    private final ScreenLayoutMasterSummaryRepository screenLayoutMasterSummaryRepository;
    private final CreditBalanceRepository creditBalanceRepository;

    private String opcsBaseUrl;
    private String rc = "";
    private String sekarang;
    private String name;
    private Long thnMasuk;
    private Long thnAkd;
    private String semAkd;
    private String areaCode;
    private String areaName;
    private String emplid;
    private String campusId;
    private String accountNbrCursor;
    private BigDecimal appliedAmtCursor;
    private BigDecimal totalPiutang;
    private BigDecimal sumPiutangAmt;
    private BigDecimal saldoPiutang;
    private String trxTypeId;
    private String studentTypeId;
    private BigDecimal trxAmount;
    private BigDecimal minTrxAmount;
    private BigDecimal byPassMinAmountTrx;
    private BigDecimal feeMinAmtTrxToStudent;
    private BigDecimal feeNormalAmtTrxToStudent;
    private Short screenLayoutId;
    private BigDecimal feeBaseTotal;
    private BigDecimal minTrxAmountCa;
    private BigDecimal maxTrxAmountCa;
    private BigDecimal totalDenda;
    private BigDecimal feeTrxToStudent;
    private String inquiryIdPrev;
    private String inquiryId;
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

    private final MatrixCaAreaProgRepository matrixCaAreaProgRepository;

    public StudentCreditResult process(CreditInquiryProperties properties) {
        logger.info("Starting Student Credit Techlogix Process");
        resetVariables();
        opcsBaseUrl = opcServiceProperties.getOpcsUrl();
        StudentCreditResult result = new StudentCreditResult();

        sekarang = setTimeNow();

        // Area details
        List<AreaProjection> areaDetails = matrixCaAreaProgRepository.findAreaDetails(
            properties.getCaId(), properties.getAcadProg(), properties.getInstitution());
        fillAreaProperties(areaDetails);

        if (areaCode.isEmpty() || areaDetails.isEmpty()) {
            rc = "26";
            fillFinalResult(result);
            return result;
        }

        // Fetch inquiry data
        List<CsxInquiryDto> psCsxEpayInqryDtoList = fetchCsxInquiryDtos(properties);

        // Prepare payment & balance data
        List<CreditPaymentProperties> firstCreditPayment = prepareInitialCreditPayments(psCsxEpayInqryDtoList);
        List<CreditItemProperties> creditItemList = prepareCreditItemList(firstCreditPayment);
        List<PartialPaymentProperties> partialPaymentList = preparePartialPaymentData(creditItemList, firstCreditPayment);

        List<CreditPaymentProperties> secondCreditPayment = processPartialPaymentsAndFillFinalPayment(
            partialPaymentList, firstCreditPayment);

        List<CreditBalanceProperties> creditBalancePropertiesList = fillAndValidateCreditBalance(firstCreditPayment, secondCreditPayment);
        if (rc.equals("55")) {
            fillFinalResult(result);
            return result;
        }

        fillStudentCreditProperties(secondCreditPayment);
        resolveStudentType(properties);
        setScreenLayoutAndFees(properties);
        calculateFee();
        addFeeAndTrxAmountToSyb(creditBalancePropertiesList);

        rc = "00";

        if (!creditBalancePropertiesList.isEmpty()) {
            saveInquiryData(properties, secondCreditPayment);
            handleAcadProgData(properties);
            List<ScreenLayoutMasterSummary> resultFinal = prepareFinalResult(creditBalancePropertiesList);
            fillKeyItemProperties(resultFinal);
        } else if (!rc.isEmpty()) {
            rc = "99";
        }

        fillFinalResult(result);
        logger.info("Ending Student Credit Techlogix Process");
        return result;
    }

    private List<CsxInquiryDto> fetchCsxInquiryDtos(CreditInquiryProperties properties) {
        List<CsxInquiryDto> dtoList = new ArrayList<>();
        try {
            String url = String.format("%s/opcs/sysadm/csxepayinquiry/student-credit?emplid=%s", opcsBaseUrl, properties.getEmplidParse());
            logger.info("Requesting csxepayinquiry with URL: " + url);
            ResponseEntity<List<CsxInquiryDto>> responseEntity = restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {});
            if (responseEntity.getBody() != null) {
                dtoList = responseEntity.getBody();
            }
        } catch (Exception ex) {
            logger.info("Error occurred while fetching csxepayinquiry: " + ex.getMessage());
        }
        return dtoList;
    }

    private List<CreditPaymentProperties> prepareInitialCreditPayments(List<CsxInquiryDto> dtoList) {
        List<CreditPaymentProperties> creditPayments = new ArrayList<>();
        fillAndFilterStartingEpayInquiry(creditPayments, dtoList);
        fillStudentProperties(creditPayments);
        return creditPayments;
    }

    private List<CreditItemProperties> prepareCreditItemList(List<CreditPaymentProperties> creditPayments) {
        List<CreditItemProperties> creditItemList = new ArrayList<>();
        calculateTempJmlItem(creditItemList, creditPayments);
        updateCreditPaymentItems(creditItemList, creditPayments);
        return creditItemList;
    }

    private List<CreditPaymentProperties> processPartialPaymentsAndFillFinalPayment(
        List<PartialPaymentProperties> partialPaymentList,
        List<CreditPaymentProperties> firstCreditPayment) {

        processPartialPayment(partialPaymentList, firstCreditPayment);
        List<CreditPaymentProperties> secondCreditPayment = new ArrayList<>();
        fillProcessedPartialPayment(secondCreditPayment, firstCreditPayment);
        return secondCreditPayment;
    }

    private List<CreditBalanceProperties> fillAndValidateCreditBalance(
        List<CreditPaymentProperties> firstCreditPayment,
        List<CreditPaymentProperties> secondCreditPayment) {

        calculateTotalPiutang(firstCreditPayment);
        List<CreditBalanceProperties> creditBalanceList = new ArrayList<>();
        fillCreditBalance(creditBalanceList, secondCreditPayment);
        calculateSumPiutangAmt(creditBalanceList);

        if (totalPiutang.compareTo(sumPiutangAmt) != 0) {
            rc = "55";
        }
        return creditBalanceList;
    }

    private void resolveStudentType(CreditInquiryProperties properties) {
        String studentTypeName;
        Boolean checkLifeYear = true;

        if ("700".equals(trxTypeId) || "600".equals(trxTypeId)) {
            studentTypeName = "MAHASISWA%";
        } else {
            studentTypeName = "CAMA";
            checkLifeYear = null;
        }

        StudentTypeMaster studentTypeMaster = studentTypeMasterRepository.findByTypeNameAndLifeYear(
            studentTypeName, checkLifeYear, thnAkd, thnMasuk);
        fillStudentTypeMasterProperties(studentTypeMaster, studentTypeName);
    }

    private void setScreenLayoutAndFees(CreditInquiryProperties properties) {
        StudentCAScreenStrukLayout strukLayout = strukLayoutRepository
            .findByTypeAndCaId(String.valueOf(studentTypeId), properties.getCaId(), areaCode).get(0);
        screenLayoutId = strukLayout.getScreenLayoutId();

        CAFee caFee = caFeeRepository.findByCaId(properties.getCaId()).get(0);
        fillCaFeeProperties(caFee);
    }

    private void handleAcadProgData(CreditInquiryProperties properties) {
        String url = String.format("%s/opcs/sysadm/acadprog/acadprog-data-headerocs2/%s",
            opcServiceProperties.getOpcsUrl(), properties.getEmplidParse());

        logger.info("Requesting acad prog with URL: " + url);

        try {
            ResponseEntity<List<PsAcadProgDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});
            List<PsAcadProgDto> acadProgDtoList = responseEntity.getBody();
            if (acadProgDtoList != null && !acadProgDtoList.isEmpty()) {
                saveHeaderOcs2(acadProgDtoList, properties, "TECHOLOGIX");
            } else {
                saveHeaderOcs2(new ArrayList<>(), properties, "SURUCHI");
            }
            saveHeaderOcs2(new ArrayList<>(), properties, "SURUCHI");
        } catch (Exception ex) {
            logger.info("Error occurred while fetching acad prog: " + ex.getMessage());
        }
    }

    private void saveInquiryData(CreditInquiryProperties properties, List<CreditPaymentProperties> secondCreditPayment) {
        inquiryIdPrev = getLatestInquiryId();
        saveInquiryHeaderOcs(secondCreditPayment.get(0), properties);

        if (inquiryId != null && !inquiryIdPrev.equals(inquiryId)) {
            saveInquiryDetailOcs(secondCreditPayment, properties, inquiryId);
        }
    }

    private List<ScreenLayoutMasterSummary> prepareFinalResult(
        List<CreditBalanceProperties> creditBalanceProperties) {

        List<CreditBalance> creditBalances = creditBalanceProperties.stream()
            .map(prop -> {
                CreditBalance balance = new CreditBalance();
                balance.setKdPiut(prop.getKdPiut());
                balance.setSaldoPiutang(prop.getSaldoPiutang());
                balance.setInquiryId(String.valueOf(inquiryId));
                return balance;
            })
            .toList();

        creditBalanceRepository.saveAll(creditBalances);

        List<ScreenLayoutMasterSummary> result = screenLayoutMasterSummaryRepository.findInquiryFinalResult(screenLayoutId);

        creditBalanceRepository.deleteAll(creditBalances);

        return result;
    }

    private void fillFinalResult(StudentCreditResult result) {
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
    }

    private void fillKeyItemProperties(List<ScreenLayoutMasterSummary> resultFinal) {

        for (ScreenLayoutMasterSummary summary : resultFinal) {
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
    }

    private void saveHeaderOcs2(List<PsAcadProgDto> acadProgDtoList,
                                CreditInquiryProperties properties, String method) {
        PsAcadProgDto source = acadProgDtoList.get(0);

        InquiryHeaderOcs2 target = new InquiryHeaderOcs2();

        if (method.equals("TECHOLOGIX")) {
            target.setAcadCareer(source.getAcadCareer());
            target.setStdntCarNbr(source.getStdntCarNbr());
            target.setEffdt(source.getEffdt());
            target.setEffseq(source.getEffseq());
            target.setProgStatus(source.getProgStatus());
            target.setProgAction(source.getProgAction());
            target.setActionDt(source.getActionDt());
        }

        target.setInquiryId(inquiryId);
        target.setInstitution(properties.getInstitution());
        target.setAcadProg(properties.getAcadProg());
        target.setMethod(method);

        inquiryHeaderOcs2Repository.save(target);
    }

    private void saveInquiryDetailOcs(List<CreditPaymentProperties> secondCreditPayment,
                                      CreditInquiryProperties properties, String inquiryId) {

        Map<Pair<String, LocalDateTime>, List<CreditPaymentProperties>> groupedData =
            secondCreditPayment.stream().collect(Collectors.groupingBy(
                payment -> new Pair<>(payment.getKdPiut(), payment.getDueDate())));

        for (Map.Entry<Pair<String, LocalDateTime>, List<CreditPaymentProperties>> entry : groupedData.entrySet()) {
            Pair<String, LocalDateTime> groupKey = entry.getKey();
            List<CreditPaymentProperties> payments = entry.getValue();

            BigDecimal totalPiutangAwal =
                payments.stream().map(CreditPaymentProperties::getPiutangAwalPerItem)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalPayment =
                payments.stream().map(CreditPaymentProperties::getPaymentPerItem)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalPiutangAmt =
                payments.stream().map(CreditPaymentProperties::getPiutangAmt)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            InquiryDetailOcs entity = new InquiryDetailOcs();
            entity.setInquiryId(inquiryId);
            entity.setStudentId(properties.getStudentId());
            entity.setKdPiut(groupKey.a);
            entity.setDueDate(groupKey.b);
            entity.setPiutangAwalPerItem(totalPiutangAwal);
            entity.setPaymentPerItem(totalPayment);
            entity.setPiutangAmt(totalPiutangAmt);

            inquiryDetailOcsRepository.save(entity);
        }
    }

    private void saveInquiryHeaderOcs(CreditPaymentProperties source,
                                      CreditInquiryProperties properties) {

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
        header.setThnAkd(String.valueOf(thnAkd));
        header.setSemAkd(Long.valueOf(semAkd));
        header.setResponCode(rc);

        inquiryHeaderOcsRepository.save(header);
    }

    private void addFeeAndTrxAmountToSyb(
        List<CreditBalanceProperties> creditBalancePropertiesList) {
        BigDecimal studentFee = feeTrxToStudent != null ? feeTrxToStudent : BigDecimal.ZERO;

        creditBalancePropertiesList.add(new CreditBalanceProperties(null, "F", studentFee));

        totalPiutang = (totalPiutang != null) ? totalPiutang : BigDecimal.ZERO;
        totalDenda = (totalDenda != null) ? totalDenda : BigDecimal.ZERO;

        trxAmount = studentFee.add(totalPiutang).add(totalDenda);
    }

    private void calculateFee() {
        totalDenda = BigDecimal.ZERO;
        BigDecimal totalAmount = totalPiutang.add(totalDenda);
        saldoPiutang = saldoPiutang != null ? saldoPiutang : BigDecimal.ZERO;

        boolean isInvalidRange = totalAmount.compareTo(minTrxAmountCa) < 0 || totalAmount.compareTo(maxTrxAmountCa) > 0;
        boolean isZeroAmount = totalAmount.compareTo(BigDecimal.ZERO) <= 0;
        boolean isZeroSaldo = saldoPiutang.compareTo(BigDecimal.ZERO) <= 0;
        boolean isRC55 = "55".equals(rc);

        if (isInvalidRange || isZeroAmount || isRC55) {
            rc = (isZeroAmount || isZeroSaldo) ? "54" : "55";
        } else {
            boolean bypassDisabled = BigDecimal.ZERO.equals(byPassMinAmountTrx);
            boolean isBelowMin = totalAmount.compareTo(minTrxAmount) < 0;

            if (bypassDisabled && isBelowMin) {
                feeTrxToStudent = feeMinAmtTrxToStudent.multiply(feeBaseTotal);
            } else {
                feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
            }
        }
    }

    private void fillCaFeeProperties(CAFee caFee) {
        // providerTrxFee = caFee.getProviderTrxFee();
        // caTrxFee = caFee.getCaTrxFee();
        feeBaseTotal = caFee.getFeeBaseTotal();
        minTrxAmountCa = caFee.getMinTrxAmmount();
        maxTrxAmountCa = caFee.getMaxTrxAmmount();
    }

    private void fillStudentTypeMasterProperties(StudentTypeMaster source, String studentTypeName) {
        if (studentTypeName.equals("MAHASISWA%")) {
            studentTypeId = source.getStudentTypeId() != null ? source.getStudentTypeId() : "20";
        } else {
            studentTypeId = source.getStudentTypeId() != null ? source.getStudentTypeId() : "10";
        }

        minTrxAmount = source.getMinTrxAmount();
        // maxTrxAmount = source.getMaxTrxAmount();
        byPassMinAmountTrx = source.getByPassMinAmountTrx();
        feeMinAmtTrxToStudent = source.getFeeMinAmtTrxToStudent();
        feeNormalAmtTrxToStudent = source.getFeeNormalAmtTrxToStudent();
    }

    private void fillStudentCreditProperties(List<CreditPaymentProperties> secondCreditPayment) {
        CreditPaymentProperties source = secondCreditPayment.get(0);

        if (source.getThnMasuk().equals(source.getThnAkd()) && source.getJenjang().equals("S1")) {
            trxTypeId = "800";
        } else if (source.getThnMasuk() < source.getThnAkd() && source.getJenjang().equals("S1")) {
            trxTypeId = "700";
        } else if (source.getThnMasuk() < source.getThnAkd() && source.getJenjang().equals("S2")) {
            trxTypeId = "600";
        } else {
            trxTypeId = "OCS";
        }

        name = source.getName().replace(",", " ");
        thnMasuk = source.getThnMasuk();
        thnAkd = source.getThnAkd();
        semAkd = source.getSemAkd();
        // dueDate = source.getDueDate();
    }

    private void calculateSumPiutangAmt(List<CreditBalanceProperties> creditBalancePropertiesList) {
        BigDecimal sum = BigDecimal.ZERO;

        for (CreditBalanceProperties source : creditBalancePropertiesList) {
            sum = sum.add(source.getSaldoPiutang());
        }

        sumPiutangAmt = sum;
        saldoPiutang = sumPiutangAmt;
    }

    private void fillCreditBalance(List<CreditBalanceProperties> target,
                                   List<CreditPaymentProperties> source) {
        source = source.stream().distinct().collect(Collectors.toList());

        List<CreditBalanceProperties> calculatedBalances = source.stream().collect(
                Collectors.groupingBy(CreditPaymentProperties::getKdPiut,
                    Collectors.mapping(CreditPaymentProperties::getPiutangAmt,
                        Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)))).entrySet().stream()
            .map(entry -> new CreditBalanceProperties(null, entry.getKey(), entry.getValue()))
            .collect(Collectors.toList());

        calculatedBalances = calculatedBalances.stream()
            .filter(balance -> balance.getSaldoPiutang().compareTo(BigDecimal.ZERO) > 0)
            .toList();

        target.addAll(calculatedBalances);
    }


    private void calculateTotalPiutang(List<CreditPaymentProperties> firstCreditPayment) {
        BigDecimal total = BigDecimal.ZERO;
        Set<BigDecimal> uniqueAmounts = new HashSet<>();

        for (CreditPaymentProperties credit : firstCreditPayment) {
            uniqueAmounts.add(credit.getDueAmt());
        }

        for (BigDecimal amount : uniqueAmounts) {
            total = total.add(amount);
        }

        totalPiutang = total;
    }

    private void fillProcessedPartialPayment(List<CreditPaymentProperties> target,
                                             List<CreditPaymentProperties> source) {
        for (CreditPaymentProperties s : source) {
            target.add(newCreditPayment(null, s));
        }
    }

    private void processPartialPayment(List<PartialPaymentProperties> partialPaymentList,
                                       List<CreditPaymentProperties> firstCreditPayment) {
        for (PartialPaymentProperties source : partialPaymentList) {
            if (accountNbrCursor == null) {
                accountNbrCursor = source.getAcountNbr();
                appliedAmtCursor = source.getAppliedAmt();
            }

            if (accountNbrCursor.equals(source.getAcountNbr()) &&
                appliedAmtCursor.compareTo(BigDecimal.ZERO) > 0) {

                BigDecimal balanceToApply = calculateBalanceToApply(source);

                List<CreditPaymentProperties> matchingItems = firstCreditPayment.stream().filter(
                        item -> item.getAccountNbr().equals(source.getAcountNbr()) &&
                            item.getAccountNbr1().equals(source.getAccountNbr1()))
                    .collect(Collectors.toList());

                for (CreditPaymentProperties matchingItem : matchingItems) {
                    matchingItem.setBalancePerItem(balanceToApply);
                }
            }
        }
    }

    private BigDecimal calculateBalanceToApply(PartialPaymentProperties source) {
        BigDecimal balanceToApply = BigDecimal.ZERO;

        if (source.getSubItemCount() == 1) {
            if (source.getItemAmt().compareTo(appliedAmtCursor) >= 0) {
                balanceToApply = source.getItemAmt().subtract(appliedAmtCursor);
                appliedAmtCursor = BigDecimal.ZERO;
            } else {
                appliedAmtCursor = appliedAmtCursor.subtract(source.getItemAmt());
            }
        } else {
            if (source.getItemAmt1().compareTo(appliedAmtCursor) >= 0) {
                balanceToApply = source.getItemAmt1().subtract(appliedAmtCursor);
                appliedAmtCursor = BigDecimal.ZERO;
            } else {
                appliedAmtCursor = appliedAmtCursor.subtract(source.getItemAmt1());
            }
        }

        return balanceToApply;
    }

    private List<PartialPaymentProperties> preparePartialPaymentData(
        List<CreditItemProperties> creditItemList,
        List<CreditPaymentProperties> firstCreditPayment) {

        List<PartialPaymentProperties> partialPayments = new ArrayList<>();

        for (CreditPaymentProperties payment : firstCreditPayment) {
            String accountNbr = payment.getAccountNbr();

            CreditItemProperties matchingItem =
                creditItemList.stream().filter(item -> item.getAccountNbr().equals(accountNbr))
                    .findFirst().orElse(null);

            if (matchingItem != null) {
                PartialPaymentProperties partialPayment = new PartialPaymentProperties();
                partialPayment.setAcountNbr(payment.getAccountNbr());
                partialPayment.setAccountNbr1(payment.getAccountNbr1());
                partialPayment.setAppliedAmt(payment.getAppliedAmt());
                partialPayment.setItemAmt1(payment.getItemAmt1());
                partialPayment.setItemAmt(payment.getItemAmt());
                partialPayment.setSubItemCount(matchingItem.getSubItemCount());
                partialPayment.setUrutan(Integer.parseInt(String.valueOf(payment.getUrutan())));

                partialPayments.add(partialPayment);
            }
        }

        partialPayments.sort(Comparator.comparing(PartialPaymentProperties::getAcountNbr)
            .thenComparing(PartialPaymentProperties::getUrutan));

        return partialPayments;
    }

    public void updateCreditPaymentItems(
        List<CreditItemProperties> creditItemList,
        List<CreditPaymentProperties> firstCreditPayment
    ) {
        for (CreditPaymentProperties payment : firstCreditPayment) {
            String accountNbr = payment.getAccountNbr();

            CreditItemProperties matchingItem = creditItemList.stream()
                .filter(item -> item.getAccountNbr().equals(accountNbr))
                .findFirst()
                .orElse(null);

            if (matchingItem == null) continue;

            boolean hasMultipleSubItems = matchingItem.getSubItemCount() > 1;
            BigDecimal sourceAmount = hasMultipleSubItems
                ? defaultIfNull(payment.getItemAmt1())
                : defaultIfNull(payment.getDueAmt());

            payment.setBalancePerItem(sourceAmount);
            payment.setPiutangAwalPerItem(sourceAmount);
        }
    }

    private BigDecimal defaultIfNull(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }

    public void calculateTempJmlItem(List<CreditItemProperties> target,
                                     List<CreditPaymentProperties> source) {
        Map<String, CreditItemProperties> aggregationMap = new HashMap<>();

        for (CreditPaymentProperties payment : source) {
            String accountNbr = payment.getAccountNbr();
            String appliedAmt = String.valueOf(payment.getAppliedAmt());

            String key = accountNbr + "_" + appliedAmt;

            CreditItemProperties creditItem =
                aggregationMap.getOrDefault(key, new CreditItemProperties());

            creditItem.setAccountNbr(accountNbr);
            creditItem.setAppliedAmt(appliedAmt);
            creditItem.setSubItemCount(creditItem.getSubItemCount() + 1);

            aggregationMap.put(key, creditItem);
        }

        target.addAll(aggregationMap.values());
    }

    private void fillStudentProperties(List<CreditPaymentProperties> source) {
        CreditPaymentProperties properties = source.stream()
            .filter(payment -> payment.getEmplid() != null && payment.getCampusId() != null)
            .findFirst().orElse(null);

        if (properties != null) {
            emplid = properties.getEmplid();
            campusId = properties.getCampusId();
        }
    }

    private void fillAndFilterStartingEpayInquiry(List<CreditPaymentProperties> target,
                                                  List<CsxInquiryDto> source) {
        for (CsxInquiryDto dto : source) {
            target.add(newCreditPayment(dto, null));
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        LocalDate sekarangDate = LocalDate.parse(sekarang, formatter);

        boolean existsDueDateBeforeOrEqualNow = target.stream().anyMatch(
            payment -> payment.getDueDate() != null &&
                !payment.getDueDate().toLocalDate().isAfter(sekarangDate));

        if (existsDueDateBeforeOrEqualNow) {
            target.removeIf(payment -> payment.getDueDate() != null &&
                payment.getDueDate().toLocalDate().isAfter(sekarangDate));
        } else {
            LocalDateTime earliestDueDate =
                target.stream().map(CreditPaymentProperties::getDueDate).filter(Objects::nonNull)
                    .min(Comparator.naturalOrder()).orElse(null);

            if (earliestDueDate != null) {
                target.removeIf(payment -> payment.getDueDate() != null &&
                    !payment.getDueDate().equals(earliestDueDate));
            }
        }
    }


    private CreditPaymentProperties newCreditPayment(
        CsxInquiryDto source,
        CreditPaymentProperties credit
    ) {
        CreditPaymentProperties target = new CreditPaymentProperties();

        BigDecimal piutangAwalPerItem = BigDecimal.ZERO;
        String kdPiut = "";

        if (source != null) {
            logger.info("New Credit Payment source is not null");
            thnMasuk = Long.parseLong(extractYearSafe(source.getIntakeYear()));
            thnAkd = Long.parseLong(extractYearSafe(source.getCurrentYear()));
            kdPiut = source.getAccountNbr().substring(0, 3) + source.getAccountNbr1().substring(0, 3);
            Long urutan = determineUrutan(source.getAccountNbr1());

            target.setEmplid(source.getEmplid());
            target.setCampusId(source.getCampusId());
            target.setName(source.getName());
            target.setJenjang(source.getAcadCareer());
            target.setPiutangSem(String.valueOf(source.getItemTerm()));
            target.setPiutangThn(source.getItemTerm());
            target.setDueDate(source.getDueDt());
            target.setSemAkd(source.getCurrentTerm());
            target.setAccountNbr(source.getAccountNbr());
            target.setAccountNbr1(source.getAccountNbr1());
            target.setUrutan(urutan);
            target.setItemAmt(source.getItemAmt());
            target.setAppliedAmt(source.getAppliedAmt());
            target.setAccountBalance(source.getAccountBalance());
            target.setDueAmt(source.getDueAmt());
            target.setItemAmt1(source.getItemAmt1());
            target.setBalancePerItem(BigDecimal.ZERO);

        } else {
            logger.info("New Credit Payment source is null");
            BigDecimal paymentPerItem = credit.getAppliedAmt() != null ? credit.getAppliedAmt() : BigDecimal.ZERO;
            piutangAwalPerItem = credit.getPiutangAwalPerItem();

            thnMasuk = credit.getThnMasuk();
            kdPiut = credit.getKdPiut();
            thnAkd = credit.getThnAkd();

            target.setEmplid(credit.getEmplid());
            target.setCampusId(credit.getCampusId());
            target.setName(credit.getName());
            target.setJenjang(credit.getJenjang());
            target.setPiutangSem(credit.getPiutangSem());
            target.setPiutangThn(credit.getPiutangThn());
            target.setPaymentPerItem(paymentPerItem);
            target.setPiutangAmt(credit.getBalancePerItem());
            target.setDueDate(credit.getDueDate());
            target.setSaldoPiutang(credit.getDueAmt());
            target.setSemAkd(credit.getSemAkd());
        }

        target.setThnMasuk(thnMasuk);
        target.setKdPiut(kdPiut);
        target.setThnAkd(thnAkd);
        target.setPiutangAwalPerItem(piutangAwalPerItem);

        return target;
    }

    private String extractYearSafe(String year) {
        if (year != null && year.length() >= 4 && year.matches(".*\\d{4}$")) {
            return year.substring(year.length() - 4);
        }
        return "0";
    }

    private Long determineUrutan(String accountNbr1) {
        if (accountNbr1.startsWith("HER")) return 1L;
        if (accountNbr1.startsWith("BPP")) return 2L;
        if (accountNbr1.startsWith("SKS")) return 3L;
        if (!accountNbr1.startsWith("SPP")) return 4L;
        return 5L;
    }


    private void fillAreaProperties(List<AreaProjection> matrixCAAreaProgList) {
        AreaProjection matrixCAAreaProg = matrixCAAreaProgList.get(0);

        areaCode = matrixCAAreaProg.getAreaCode();
        areaName = matrixCAAreaProg.getAreaName();
    }

    private String setTimeNow() {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");

        return now.format(formatter);
    }

    private String getLatestInquiryId() {
        Long latestInquiryId = inquiryHeaderOcsRepository.getLatestInquiryId();
        return String.valueOf(latestInquiryId + 1);
    }

    private void resetVariables() {
        rc = "";
        sekarang = null;
        name = null;
        thnMasuk = null;
        thnAkd = null;
        semAkd = null;
        areaCode = null;
        areaName = null;
        // dueDate = null;
        emplid = null;
        campusId = null;
        accountNbrCursor = null;
        appliedAmtCursor = null;
        totalPiutang = null;
        sumPiutangAmt = null;
        saldoPiutang = null;
        trxTypeId = null;
        studentTypeId = null;
        trxAmount = null;
        minTrxAmount = null;
        // maxTrxAmount = null;
        byPassMinAmountTrx = null;
        feeMinAmtTrxToStudent = null;
        feeNormalAmtTrxToStudent = null;
        screenLayoutId = null;
        // providerTrxFee = null;
        // caTrxFee = null;
        feeBaseTotal = null;
        minTrxAmountCa = null;
        maxTrxAmountCa = null;
        totalDenda = null;
        feeTrxToStudent = null;
        // feeTrxToUph = null;
        inquiryIdPrev = null;
        inquiryId = null;
        ketItemRow1 = null;
        ketItemRow2 = null;
        ketItemRow3 = null;
        ketItemRow4 = null;
        ketItemRow5 = null;
        itemRow1 = null;
        itemRow2 = null;
        itemRow3 = null;
        itemRow4 = null;
        itemRow5 = null;
    }
}
