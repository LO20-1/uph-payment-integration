package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import valid.uph.payment.entity.AreaProjection;
import valid.uph.payment.entity.CAFee;
import valid.uph.payment.entity.PaymentDetailTrx;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.model.dto.PaymentFormDataDto;
import valid.uph.payment.model.properties.CreditBalanceProperties;
import valid.uph.payment.model.properties.FormPaymentProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.model.request.AdmissionPaymentRequest;
import valid.uph.payment.model.request.PaymentFormRequest;
import valid.uph.payment.model.request.UnusedFormRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.repository.CaFeeRepository;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;
import valid.uph.payment.repository.PaymentDetailTrxRepository;
import valid.uph.payment.repository.PaymentTrxRepository;
import valid.uph.payment.repository.ScreenLayoutMasterSummaryRepository;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
import valid.uph.payment.repository.StudentTypeMasterRepository;

/**
 * Service implementation for student purchasing form for payment flow.
 */
@Service
@RequiredArgsConstructor
public class CamaFormPaymentService {
    private static final Logger logger = LoggerFactory.getLogger(CamaFormPaymentService.class);
    private static final String OPCS_BASE_URL = "localhost:8080";

    private final RestTemplate restTemplate;
    private final MatrixCaAreaProgRepository matrixCaAreaProgRepository;
    private final CaFeeRepository caFeeRepository;
    private final StudentTypeMasterRepository studentTypeMasterRepository;
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;
    private final PaymentTrxRepository paymentTrxRepository;
    private final PaymentDetailTrxRepository paymentDetailTrxRepository;
    private final ScreenLayoutMasterSummaryRepository screenLayoutMasterSummaryRepository;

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
    private String noReg;
    private String noRegTbl;
    private String institution;
    private String noForm;
    private Long block;
    private String hargaForm;
    private String prefixForm;
    private String noFormulirDisplay;
    private LocalDateTime trxDate;
    private LocalDateTime getDate = LocalDateTime.now();
    private Boolean resetNoForm;
    private Long lastCtrNumber;
    private Long formUnused;
    private Long formUnusedId;
    private Long id;
    private LocalDateTime lastCtrRstDt;
    private LocalDateTime beginEffDt;
    private String thnAkademik;
    private String rc = "";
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
        List<PaymentFormDataDto> paymentFormDataList = new ArrayList<>();

        trxDate = setTrxDate(properties.getTglBayar(), properties.getJamBayar());
        noReg = setNoreg(properties.getStudentId());

        getPaymentForm(paymentFormDataList);
        getAreaProperties(properties);
        if (areaCode.isEmpty()) return returnResult(result, properties, "26");

        getCaFeeProperties(properties);
        if (!rc.isBlank()) return returnResult(result, properties, rc);

        if (isInvalidNameOrReg()) return returnResult(result, properties, "33");
        if (isFormBlocked()) return returnResult(result, properties, "55");

        getStudentTypeMasterProperties();
        getStrukLayoutProperties(properties.getCaId());
        calculateFees(properties);

        if (!isTrxAmountValid(properties)) return returnResult(result, properties, "59");

        getCaFeeProperties(properties);
        if (!isCaAmountRangeValid(properties)) return returnResult(result, properties, "54");

        // getCaMasterProperties(properties.getCaId());
        if (!isPrefixFormValid()) return returnResult(result, properties, "55");

        handleFormNumbering();

        if (rc.isEmpty() || rc.isBlank()) {
            try {
                updateWmAdmissions(properties);
                updateFormSequenceOrDeleteUnused();
                rc = "00";
                savePaymentTrx(properties);
            } catch (Exception e) {
                rc = "99";
                logger.info("error occured: {}", e.getMessage());
            }
        }

        return returnResult(result, properties, rc);
    }

    private boolean isInvalidNameOrReg() {
        return nama.trim().isBlank() || nama.isEmpty() || noRegTbl.isBlank() || noRegTbl.isEmpty();
    }

    private boolean isFormBlocked() {
        return !noForm.isEmpty() || block != 2 || !noForm.isBlank();
    }

    private void calculateFees(FormPaymentProperties properties) {
        if (byPassMinAmountTrx.equals(BigDecimal.ZERO)) {
            if (properties.getTrxAmount().compareTo(minTrxAmount) < 0) {
                feeTrxToStudent = feeMinAmtTrxToStudent.multiply(
                    feeBaseTotal != null ? feeBaseTotal : BigDecimal.ZERO);
            } else {
                feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(
                    feeBaseTotal != null ? feeBaseTotal : BigDecimal.ZERO);
            }
        } else {
            feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
        }
        // feeTrxToUph = feeBaseTotal.subtract(feeTrxToStudent);
        trxAmountHasilPerhitungan = new BigDecimal(hargaForm).add(
            feeTrxToStudent != null ? feeTrxToStudent : BigDecimal.ZERO);
    }

    private boolean isTrxAmountValid(FormPaymentProperties properties) {
        return properties.getTrxAmount().compareTo(trxAmountHasilPerhitungan) == 0;
    }

    private boolean isCaAmountRangeValid(FormPaymentProperties properties) {
        return !(properties.getTrxAmount().compareTo(minTrxAmountCa) < 0
            || properties.getTrxAmount().compareTo(maxTrxAmountCa) > 0
            || properties.getTrxAmount().compareTo(BigDecimal.ZERO) <= 0);
    }

    private boolean isPrefixFormValid() {
        return !prefixForm.isEmpty() && !prefixForm.isBlank() && prefixForm.trim().length() > 1;
    }

    private void handleFormNumbering() {
        if (lastCtrRstDt == null || lastCtrRstDt.isBefore(beginEffDt)) {
            lastCtrRstDt = getDate;
            // runningNumberForm = 1L;
            lastCtrNumber = 1L;
            resetNoForm = true;
        } else {
            if (formUnused == null) {
                // runningNumberForm = lastCtrNumber;
                lastCtrNumber++;
            } else {
                // runningNumberForm = formUnused;
            }
        }
        // generateFormDisplayNumber();
    }

    private void updateFormSequenceOrDeleteUnused() {
        if (formUnused == null) {
            if (resetNoForm.equals(true)) {
                updateWmFormSequence(lastCtrNumber, getDate);
            } else {
                updateWmFormSequence(lastCtrNumber, null);
            }
        } else {
            deleteWmFormSequence(formUnusedId, formUnused);
        }
    }

    private StudentCreditResult returnResult(StudentCreditResult result, FormPaymentProperties properties, String rcValue) {
        rc = rcValue;
        List<CreditBalanceProperties> creditBalanceProperties = new ArrayList<>();
        creditBalanceProperties.add(new CreditBalanceProperties(null, "FORM", properties.getTrxAmount()));
        List<ScreenLayoutMasterSummary> resultFinal = prepareFinalResult(creditBalanceProperties);
        fillKeyItemProperties(resultFinal);
        fillFinalResult(result, properties);
        return result;
    }


    private void fillFinalResult(StudentCreditResult result, FormPaymentProperties properties) {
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
        List<ScreenLayoutMasterSummary> distinctResults = resultFinal.stream().distinct().toList();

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
        entity.setThnAkd(thnAkademik.trim());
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
        entity.setEmplid(String.valueOf(id));

        paymentTrxRepository.save(entity);

        PaymentDetailTrx detail = new PaymentDetailTrx();

        detail.setTrxSeqNumber(properties.getTrxSeqNumber());
        detail.setPiutangId(Long.valueOf(noReg));

        paymentDetailTrxRepository.save(detail);
    }

    private void deleteWmFormSequence(Long formUnusedId, Long formUnused) {
        String url =
            String.format("%s/opcs/sysadm/wmformsequencefailed/delete-unused", OPCS_BASE_URL);
        logger.info("Requesting payment form wmformsequencefailed data with URL: {}", url);

        UnusedFormRequest request = new UnusedFormRequest();
        request.setFormUnusedId(formUnusedId);
        request.setFormUnused(formUnused);

        try {
            HttpEntity<UnusedFormRequest> entity = new HttpEntity<>(request, createHeaders());

            ResponseEntity<BaseValueResponse> responseEntity =
                restTemplate.exchange(url, HttpMethod.DELETE, entity, BaseValueResponse.class,
                    noReg);

            if (responseEntity.getStatusCode().is2xxSuccessful()) {
                logger.info("Payment form sequence failed data deleted successfully.");
            } else {
                logger.info("Failed to deleted payment form sequence data failed. Status Code: {}",
                    responseEntity.getStatusCode());
            }

        } catch (Exception ex) {
            logger.info("Error occurred while fetching payment form sequence failed data: {} {}",
                ex.getMessage(), ex.toString());
        }
    }

    private void updateWmFormSequence(Long lastCtrNumber, LocalDateTime lastCtrRstDt) {
        String url =
            String.format("%s/opcs/sysadm/wmformsequence/payment-form/%s", OPCS_BASE_URL, id);
        logger.info("Requesting payment form data with URL: {}", url);

        PaymentFormRequest request = new PaymentFormRequest();
        request.setLastCtrNumber(lastCtrNumber);
        request.setLastCtrRstDt(lastCtrRstDt);

        try {
            HttpEntity<PaymentFormRequest> entity = new HttpEntity<>(request, createHeaders());

            ResponseEntity<BaseValueResponse> responseEntity =
                restTemplate.exchange(url, HttpMethod.PUT, entity, BaseValueResponse.class, noReg);

            if (responseEntity.getStatusCode().is2xxSuccessful()) {
                logger.info("Payment form sequence data updated successfully.");
            } else {
                logger.info("Failed to update payment form sequence data. Status Code: {}",
                    responseEntity.getStatusCode());
            }

        } catch (Exception ex) {
            logger.info(
                "Error occurred while fetching payment form sequence data: {} {}", ex.getMessage() ,ex.toString());
        }
    }

    private void updateWmAdmissions(FormPaymentProperties properties) {
        String url =
            String.format("%s/opcs/sysadm/wmadmissions/payment-admission/%s", OPCS_BASE_URL, noReg);
        logger.info("Requesting payment admission form with URL: {}", url);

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
            logger.info("Error occurred while fetching payment form data: {} {}", ex.getMessage(), ex.toString());
        }
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    // private void generateFormDisplayNumber() {
        // String runningNumberFormStr = String.valueOf(runningNumberForm);
        // int length = runningNumberFormStr.length();
        // String noFormulirDisplay =
        //     prefixForm + "0".repeat(Math.max(0, 5 - length)) + runningNumberFormStr;
    // }

    // private void getCaMasterProperties(String caId) {
        // List<CaMaster> caMasters = caMasterRepository.findByIdentity(caId);

        // CaMaster source = caMasters.get(0);
        // urutCicil = source.getUrutCicil();
    // }

    private void getCaFeeProperties(FormPaymentProperties properties) {
        CAFee caFee = caFeeRepository.findByCaId(properties.getCaId()).get(0);
        fillCaFeeProperties(caFee);
    }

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

    private void getAreaProperties(FormPaymentProperties properties) {
        AreaProjection matrixCAAreaProg =
            matrixCaAreaProgRepository.findAreaDetails(properties.getCaId(), null, institution)
                .get(0);

        areaCode = matrixCAAreaProg.getAreaCode();
        areaName = matrixCAAreaProg.getAreaName();
    }

    private void getPaymentForm(List<PaymentFormDataDto> paymentFormDataList) {
        String url = String.format("%s/opcs/sysadm/paymentform/getform/%s", OPCS_BASE_URL, noReg);
        logger.info("Requesting payment form data with URL: {}", url);

        try {

            ResponseEntity<List<PaymentFormDataDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            paymentFormDataList = responseEntity.getBody();
            fillPaymentFormProperties(paymentFormDataList);

        } catch (Exception ex) {
            logger.info("Error occurred while fetching payment form data: {}",
                ex.getMessage());
        }
    }

    private void fillPaymentFormProperties(List<PaymentFormDataDto> paymentFormDataList) {
        PaymentFormDataDto source = paymentFormDataList.get(0);

        noRegTbl = source.getNoReg();
        nama = String.format("%s %s %s",
            source.getFirstName() != null ? source.getFirstName().trim() : "",
            source.getMiddleName() != null ? source.getMiddleName().trim() : "",
            source.getLastName() != null ? source.getLastName().trim() : "").trim();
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
        prefixForm = source.getPrefixForm();
        // resetCtrFlag = source.getResetCtrFlag();
        lastCtrNumber = source.getLastCtrNumber();
        lastCtrRstDt = source.getLastCtrRstDt();
        beginEffDt = source.getBeginEffDt();
        // endEffDt = source.getEndEffDt();
        formUnused = source.getFormUnused();
        formUnusedId = source.getFormUnusedId();
        id = source.getId();
        // admitTerm = source.getAdmitTerm();
        thnAkademik = source.getThnAkademik();
    }

    private String setNoreg(String studentId) {
        String noReg = studentId.substring(3).trim();

        if (noReg.length() > 20) {
            noReg = noReg.substring(0, 20);
        }

        return noReg;
    }

    private LocalDateTime setTrxDate(String tglBayar, String jamBayar) {
        String dateTimeString =
            tglBayar + " " + jamBayar.substring(0, 2) + ":" + jamBayar.substring(2, 4) + ":" +
                jamBayar.substring(4, 6);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return LocalDateTime.parse(dateTimeString, formatter);
    }
}
