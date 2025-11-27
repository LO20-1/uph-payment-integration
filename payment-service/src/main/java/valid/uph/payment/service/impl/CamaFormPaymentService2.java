package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import valid.uph.payment.entity.CAFee;
import valid.uph.payment.entity.FormUnUsed;
import valid.uph.payment.entity.PaymentDetailTrx;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.entity.SystemParameterEPayment;
import valid.uph.payment.entity.UPHAreaMaster;
import valid.uph.payment.model.dto.PaymentFormDataDto;
import valid.uph.payment.model.properties.CreditBalanceProperties;
import valid.uph.payment.model.properties.FormPaymentProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.model.request.AdmissionPaymentRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.repository.CaFeeRepository;
import valid.uph.payment.repository.FormUnUsedRepository;
import valid.uph.payment.repository.PaymentDetailTrxRepository;
import valid.uph.payment.repository.PaymentTrxRepository;
import valid.uph.payment.repository.ScreenLayoutMasterSummaryRepository;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
import valid.uph.payment.repository.StudentTypeMasterRepository;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;
import valid.uph.payment.repository.UPHAreaMasterRepository;

/**
 * Service implementation for student purchasing form 2 for payment flow.
 */
@Service
@RequiredArgsConstructor
public class CamaFormPaymentService2 {

    private static final Logger logger = LoggerFactory.getLogger(CamaFormPaymentService2.class);
    private static final String OPCS_BASE_URL = "localhost:8080";

    private final RestTemplate restTemplate;
    private final SystemParameterEpaymentRepository systemParameterEPaymentRepository;
    private final UPHAreaMasterRepository uphAreaMasterRepository;
    private final CaFeeRepository caFeeRepository;
    private final StudentTypeMasterRepository studentTypeMasterRepository;
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;
    private final FormUnUsedRepository formUnUsedRepository;
    private final PaymentTrxRepository paymentTrxRepository;
    private final PaymentDetailTrxRepository paymentDetailTrxRepository;
    private final ScreenLayoutMasterSummaryRepository screenLayoutMasterSummaryRepository;
    private final CamaFormPaymentService2Helper camaFormPaymentService2Helper;

    private String studentTypeId;
    private BigDecimal disc;
    private BigDecimal feeBaseTotal;
    private BigDecimal feeTrxToStudent;
    private BigDecimal minTrxAmount;
    private BigDecimal byPassMinAmountTrx;
    private BigDecimal feeMinAmtTrxToStudent;
    private BigDecimal feeNormalAmtTrxToStudent;
    private Short strukLayoutId;
    private BigDecimal totalDenda;
    private BigDecimal trxAmountHasilPerhitungan;
    private BigDecimal providerTrxFee;
    private BigDecimal caTrxFee;
    private BigDecimal minTrxAmountCa;
    private BigDecimal maxTrxAmountCa;
    private Long noFormulir;
    private String noReg;
    private String noRegTbl;
    private String institution;
    private String noForm;
    private Long block;
    private String hargaForm;
    private Long runningNumberForm;
    private Long noFormUnused;
    private String noFormulirDisplay;
    private LocalDateTime trxDate;
    private boolean flagNoFormUnused;
    private LocalDateTime lastDateResetNumberForm;
    private LocalDateTime dateResetNumberForm;
    private boolean resetNoForm;
    private LocalDateTime getDate = LocalDateTime.now();
    private String rc;
    private String nama;
    private String areaCode;
    private String areaName;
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

    public StudentCreditResult process(FormPaymentProperties properties) {
        StudentCreditResult result = new StudentCreditResult();

        initializeFormDates();
        getPaymentForm(new ArrayList<>(), properties);
        resolveAreaCode(institution, properties);

        if (isInvalidNameOrReg()) {
            rc = "33";
        } else if (isBlockedForm()) {
            rc = "55";
        } else {
            calculateFees(properties);

            if (!isTransactionAmountValid(properties)) {
                rc = "59";
            } else if (!isCaAmountRangeValid(properties)) {
                rc = "54";
            } else {
                assignFormNumber();

                try {
                    updateWmAdmissions(properties);
                    handleFormSequenceUpdate();
                    rc = "00";
                    savePaymentTrx(properties);
                } catch (Exception e) {
                    rc = "99";
                    logger.info("error occured: {}", e.getMessage());
                }
            }
        }

        List<ScreenLayoutMasterSummary> resultFinal = prepareFinalResult(
            List.of(new CreditBalanceProperties(null, "CF", properties.getTrxAmount())));

        fillKeyItemProperties(resultFinal);
        fillFinalResult(result);
        return result;
    }

    private void initializeFormDates() {
        getLastDateResetNumberForm();
        getDateResetNumberForm();
        getPrefixForm();
        lastDateResetNumberForm = lastDateResetNumberForm.truncatedTo(ChronoUnit.DAYS);
        dateResetNumberForm = dateResetNumberForm.truncatedTo(ChronoUnit.DAYS);
        resetNoForm = false;
    }

    private void resolveAreaCode(String institution, FormPaymentProperties properties) {
        getAreaProperties(institution);
        if (areaCode.isEmpty()) getAreaProperties("UPH");
        getCaFeeProperties(properties);
    }

    private boolean isInvalidNameOrReg() {
        return nama.isBlank() || noRegTbl.isBlank();
    }

    private boolean isBlockedForm() {
        return !noForm.isBlank() || block != 2;
    }

    private void calculateFees(FormPaymentProperties properties) {
        getStudentTypeMasterProperties();
        getStrukLayoutProperties(properties.getCaId());

        BigDecimal multiplier = (byPassMinAmountTrx.equals(BigDecimal.ZERO) &&
            properties.getTrxAmount().compareTo(minTrxAmount) < 0) ?
            feeMinAmtTrxToStudent : feeNormalAmtTrxToStudent;

        feeTrxToStudent = multiplier.multiply(feeBaseTotal != null ? feeBaseTotal : BigDecimal.ZERO);
        BigDecimal hargaFormDecimal = new BigDecimal(hargaForm);
        trxAmountHasilPerhitungan = hargaFormDecimal.add(feeTrxToStudent);
    }

    private boolean isTransactionAmountValid(FormPaymentProperties properties) {
        return properties.getTrxAmount().compareTo(trxAmountHasilPerhitungan) == 0;
    }

    private boolean isCaAmountRangeValid(FormPaymentProperties properties) {
        BigDecimal amount = properties.getTrxAmount();
        return amount.compareTo(minTrxAmountCa) >= 0 &&
            amount.compareTo(maxTrxAmountCa) <= 0 &&
            amount.compareTo(BigDecimal.ZERO) > 0;
    }

    private void assignFormNumber() {
        getRunningNumberForm();
        if (getDate.isBefore(lastDateResetNumberForm) || getDate.isAfter(dateResetNumberForm)) {
            resetNoForm = true;
            noFormulir = 1L;
        } else {
            getNoFormUnusedProperties();
            noFormulir = (noFormUnused != null) ? noFormUnused : runningNumberForm + 1;
            flagNoFormUnused = noFormUnused != null;
        }
        // generateFormDisplayNumber();
    }

    private void handleFormSequenceUpdate() {
        if (resetNoForm) {
            camaFormPaymentService2Helper.updateNoForm(noFormulir);
            camaFormPaymentService2Helper.deleteAllFormUnused();
            updateResetDate();
        } else if (flagNoFormUnused) {
            camaFormPaymentService2Helper.deleteFormUnused(noFormulir);
            camaFormPaymentService2Helper.updateNoForm(noFormulir >= runningNumberForm ? noFormulir + 1 : noFormulir);
        }
    }

    private void fillFinalResult(StudentCreditResult result) {
        result.setRc(rc);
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
    }

    private void fillKeyItemProperties(List<ScreenLayoutMasterSummary> resultFinal) {
        // List<ScreenLayoutMasterSummary> distinctResults = resultFinal.stream().distinct().toList();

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

    private List<ScreenLayoutMasterSummary> prepareFinalResult(
        List<CreditBalanceProperties> creditBalanceProperties) {

        screenLayoutMasterSummaryRepository.createTemporaryTable();

        for (CreditBalanceProperties source : creditBalanceProperties) {
            screenLayoutMasterSummaryRepository.insertTemporaryTable(source.getKdPiut(),
                source.getSaldoPiutang());
        }

        return screenLayoutMasterSummaryRepository.findPaymentFinalResult(strukLayoutId);
    }

    private void savePaymentTrx(FormPaymentProperties properties) {
        PaymentTrx entity = new PaymentTrx();

        entity.setTrxSeqNumber(properties.getTrxSeqNumber());
        entity.setCaId(properties.getCaId());
        entity.setChannelCode(properties.getChannelCode());
        entity.setAreaCode(areaCode);
        entity.setPaymentDate(trxDate);
        entity.setThnAkd(properties.getThnAkd());
        entity.setSemAkd(Long.valueOf(properties.getSemAkd()));
        entity.setStudentId(properties.getStudentId());
        entity.setTrxAmount(properties.getTrxAmount());
        entity.setStudentTypeId(Long.valueOf(studentTypeId));
        entity.setNoSlip(noFormulirDisplay);
        entity.setNoPeserta(noReg);
        entity.setDisc(disc);
        entity.setDenda(totalDenda);
        entity.setDueDate(null);
        entity.setFeeTrxProvider(providerTrxFee);
        entity.setFeeTrxCA(caTrxFee);
        entity.setFeeBaseTotal(feeBaseTotal);
        entity.setFeeTrxToStudent(feeTrxToStudent);
        entity.setResponCode(rc);
        entity.setTrxTypeId(properties.getTrxTypeId());

        paymentTrxRepository.save(entity);

        PaymentDetailTrx detail = new PaymentDetailTrx();

        detail.setTrxSeqNumber(properties.getTrxSeqNumber());
        detail.setPiutangId(Long.valueOf(noReg));

        paymentDetailTrxRepository.save(detail);
    }

    private void updateResetDate() {
        List<SystemParameterEPayment> lastDateResetList =
            systemParameterEPaymentRepository.findByIdentity("LAST_DATE_RESET_NUMBER_FORM");

        if (lastDateResetList.isEmpty()) {
            throw new IllegalStateException(
                "No system parameters found for identity 'LAST_DATE_RESET_NUMBER_FORM'");
        }

        String currentDate = LocalDateTime.now().toString();

        for (SystemParameterEPayment entity : lastDateResetList) {
            entity.setParameterValue(currentDate);
        }

        systemParameterEPaymentRepository.saveAll(lastDateResetList);
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    private void updateWmAdmissions(FormPaymentProperties properties) {
        String url =
            String.format("%s/opcs/sysadm/wmadmissions/payment-admission/%s", OPCS_BASE_URL, noReg);
        logger.info("Requesting payment form data with URL: {}", url);

        AdmissionPaymentRequest request = new AdmissionPaymentRequest();
        request.setNoForm(noFormulirDisplay);
        request.setAmount(properties.getTrxAmount());
        request.setBlock(3L);
        request.setPayment(6L);
        request.setPaymentDate(trxDate);
        request.setTransactionNo(properties.getTrxSeqNumber());

        try {
            HttpEntity<AdmissionPaymentRequest> entity = new HttpEntity<>(request, createHeaders());

            ResponseEntity<BaseValueResponse> responseEntity =
                restTemplate.exchange(url, HttpMethod.PUT, entity, BaseValueResponse.class, noReg);

            if (responseEntity.getStatusCode().is2xxSuccessful()) {
                logger.info("Payment form data updated successfully.");
            } else {
                logger.info("Failed to update payment form data. Status Code: {}", responseEntity.getStatusCode());
            }

        } catch (Exception ex) {
            logger.info("Error occurred while fetching payment form data: {} {}", ex.getMessage(),
                ex.toString());
        }
    }

    // private void generateFormDisplayNumber() {
        // String runningNumberFormStr = String.valueOf(runningNumberForm);
        // int length = runningNumberFormStr.length();
        // String noFormulirDisplay =
        //     prefixForm + "0".repeat(Math.max(0, 7 - length)) + runningNumberFormStr;
    // }

    private void getNoFormUnusedProperties() {
        List<FormUnUsed> formUnUsedList = formUnUsedRepository.findAll();

        formUnUsedList.sort(Comparator.comparing(FormUnUsed::getNoformUnused));

        Optional<FormUnUsed> firstFormUnUsed = formUnUsedList.stream().findFirst();

        firstFormUnUsed.ifPresent(formUnUsed -> {
            noFormUnused = formUnUsed.getNoformUnused();
        });

        flagNoFormUnused = false;
    }

    // private void getCaMasterProperties(String caId) {
        // List<CaMaster> caMasters = caMasterRepository.findByIdentity(caId);

        // CaMaster source = caMasters.get(0);

        // urutCicil = source.getUrutCicil();
    // }


    private void getStrukLayoutProperties(String caId) {
        List<StudentCAScreenStrukLayout> strukLayout =
            strukLayoutRepository.findByTypeAndCaId(String.valueOf(studentTypeId), caId, null);

        StudentCAScreenStrukLayout source = strukLayout.get(0);

        strukLayoutId = source.getStrukLayoutId();
    }

    private void getStudentTypeMasterProperties() {
        List<StudentTypeMaster> studentTypeMasterList =
            studentTypeMasterRepository.findByTypeName("S1-CAMA-FORMULIR");
        StudentTypeMaster source = studentTypeMasterList.get(0);

        studentTypeId = source.getStudentTypeId();
        minTrxAmount = source.getMinTrxAmount();
        // maxTrxAmount = source.getMaxTrxAmount();
        byPassMinAmountTrx = source.getByPassMinAmountTrx();
        feeMinAmtTrxToStudent = source.getFeeMinAmtTrxToStudent();
        feeNormalAmtTrxToStudent = source.getFeeNormalAmtTrxToStudent();
    }

    private void fillCaFeeProperties(CAFee caFee) {
        providerTrxFee = caFee.getProviderTrxFee();
        caTrxFee = caFee.getCaTrxFee();
        feeBaseTotal = caFee.getFeeBaseTotal();
        minTrxAmountCa = caFee.getMinTrxAmmount();
        maxTrxAmountCa = caFee.getMaxTrxAmmount();
    }

    private void getCaFeeProperties(FormPaymentProperties properties) {
        CAFee caFee = caFeeRepository.findByCaId(properties.getCaId()).get(0);
        fillCaFeeProperties(caFee);
    }

    private void getAreaProperties(String param) {
        UPHAreaMaster uphAreaMaster = uphAreaMasterRepository.findByInstitution(param).get(0);

        areaCode = uphAreaMaster.getAreaCode();
        areaName = uphAreaMaster.getAreaName();
    }

    private void getPaymentForm(List<PaymentFormDataDto> paymentFormDataList,
                                FormPaymentProperties properties) {
        String url = String.format("%s/opcs/sysadm/paymentform/getform2/%s", OPCS_BASE_URL, noReg);
        logger.info("Requesting payment form data with URL: {}", url);

        try {

            ResponseEntity<List<PaymentFormDataDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            paymentFormDataList = responseEntity.getBody();
            fillPaymentFormProperties(paymentFormDataList, properties);

        } catch (Exception ex) {
            logger.info("Error occurred while fetching payment form data: {}",
                ex.getMessage());
        }
    }

    private void fillPaymentFormProperties(List<PaymentFormDataDto> paymentFormDataList,
                                           FormPaymentProperties properties) {
        paymentFormDataList = paymentFormDataList.stream()
            .filter(p -> p.getStudentId().equals(properties.getStudentId())).toList();

        PaymentFormDataDto source = paymentFormDataList.get(0);

        String firstName = (source.getFirstName() != null ? source.getFirstName() : "").trim();
        String middleName = (source.getMiddleName() != null ? source.getMiddleName() : "").trim();
        String lastName = (source.getLastName() != null ? source.getLastName() : "").trim();

        noRegTbl = source.getNoReg();
        nama = (firstName + " " + middleName + " " + lastName).replaceAll("\\s+", " ").trim();
        institution = source.getInstitution();
        // acadCareer = source.getAcadCareer();
        noForm = source.getNoForm();
        // payment = source.getPayment();
        // paymentBy = source.getPaymentBy();
        // paymentDate = source.getPaymentDate();
        // amount = source.getAmount();
        block = source.getBlock();
        // reversalDate = source.getReversalDate();
        hargaForm = source.getHargaForm();
    }

    private void getPrefixForm() {
        List<SystemParameterEPayment> systemParameterEpaymentList =
            systemParameterEPaymentRepository.findByIdentity("PREFIX FORM");

        if (systemParameterEpaymentList.isEmpty()) {
            throw new IllegalStateException("System parameter for PREFIX FORM not found");
        }

        // SystemParameterEPayment source = systemParameterEpaymentList.get(0);

        // prefixForm = source.getParameterValue();
    }

    private void getRunningNumberForm() {
        List<SystemParameterEPayment> systemParameterEpaymentList =
            systemParameterEPaymentRepository.findByIdentity("RUNNING_NUMBER_FORM");

        if (systemParameterEpaymentList.isEmpty()) {
            throw new IllegalStateException("System parameter for RUNNING_NUMBER_FORM not found");
        }

        SystemParameterEPayment source = systemParameterEpaymentList.get(0);

        runningNumberForm = Long.valueOf(source.getParameterValue());
    }

    private void getDateResetNumberForm() {
        List<SystemParameterEPayment> systemParameterEpaymentList =
            systemParameterEPaymentRepository.findByIdentity("DATE_RESET_NUMBER_FORM");

        if (systemParameterEpaymentList.isEmpty()) {
            throw new IllegalStateException(
                "System parameter for DATE_RESET_NUMBER_FORM not found");
        }

        SystemParameterEPayment source = systemParameterEpaymentList.get(0);

        String parameterValue = source.getParameterValue();

        int nextYear = lastDateResetNumberForm.getYear() + 1;

        String dateResetNumberFormStr = nextYear + "-" + parameterValue;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        dateResetNumberForm = LocalDateTime.parse(dateResetNumberFormStr, formatter);
    }

    private void getLastDateResetNumberForm() {
        List<SystemParameterEPayment> systemParameterEpaymentList =
            systemParameterEPaymentRepository.findByIdentity("LAST_DATE_RESET_NUMBER_FORM");

        if (systemParameterEpaymentList.isEmpty()) {
            throw new IllegalStateException(
                "System parameter for LAST_DATE_RESET_NUMBER_FORM not found");
        }

        SystemParameterEPayment source = systemParameterEpaymentList.get(0);

        lastDateResetNumberForm = LocalDateTime.parse(source.getParameterValue());
    }

}
