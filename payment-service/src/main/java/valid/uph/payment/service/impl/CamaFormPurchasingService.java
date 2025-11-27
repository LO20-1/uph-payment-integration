package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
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
import valid.uph.payment.entity.ScreenLayoutMasterSummary;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.model.dto.AdmissionFormDto;
import valid.uph.payment.model.properties.CreditBalanceProperties;
import valid.uph.payment.model.properties.FormPurchasingProperties;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.StudentCreditResult;
import valid.uph.payment.model.request.WmAdmissionNoRegRequest;
import valid.uph.payment.repository.CaFeeRepository;
import valid.uph.payment.repository.CreditBalanceRepository;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;
import valid.uph.payment.repository.ScreenLayoutMasterSummaryRepository;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
import valid.uph.payment.repository.StudentTypeMasterRepository;

/**
 * Service implementation for student purchasing form.
 */
@Service
@RequiredArgsConstructor
public class CamaFormPurchasingService {

    private static final Logger logger = LoggerFactory.getLogger(CamaFormPurchasingService.class);
    private static final String STUDENT_TYPE_NAME = "S1-CAMA-FORMULIR";

    private final OpcServiceProperties opcServiceProperties;
    private final RestTemplate restTemplate;
    private final MatrixCaAreaProgRepository matrixCAAreaProgRepository;
    private final StudentTypeMasterRepository studentTypeMasterRepository;
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;
    private final ScreenLayoutMasterSummaryRepository screenLayoutMasterSummaryRepository;
    private final CaFeeRepository caFeeRepository;
    private final CreditBalanceRepository creditBalanceRepository;

    private String rc = "";
    private String noReg;
    private String name;
    private String institution;
    private String noForm;
    private Long block;
    // private LocalDateTime reversalDate;
    // private BigDecimal hargaForm;
    private BigDecimal trxAmount;
    private String admitTerm;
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
    private String studentTypeId;
    private BigDecimal minTrxAmount;
    // private BigDecimal maxTrxAmount;
    private BigDecimal byPassMinAmount;
    private BigDecimal feeTrxToStudent;
    private BigDecimal feeMinAmtTrxToStudent;
    private BigDecimal feeNormalAmtTrxToStudent;
    // private BigDecimal feeTrxToUph;
    private BigDecimal feeBaseTotal = BigDecimal.ZERO;
    private Short screenLayoutId;
    // private BigDecimal providerTrxFee;
    // private BigDecimal caTrxFee;
    private BigDecimal minTrxAmountCa;
    private BigDecimal maxTrxAmountCa;

    public StudentCreditResult process(FormPurchasingProperties properties) {
        resetVariables();
        StudentCreditResult result = new StudentCreditResult();

        List<AdmissionFormDto> psWmAdmissionsDtoList = fetchAdmissionData(properties);
        processInstitutionArea(properties);

        if (!"00".equals(rc)) {
            fillFinalResult(result);
            return result;
        }

        if (isInvalidStudentData()) {
            rc = "33";
        } else if (isFormBlocked() || isAdmitTermBeforeThreshold()) {
            rc = "55";
        } else {
            processStudentTypeAndLayout(properties);
            calculateStudentFee(properties);
            calculateTransactionAmount();

            if (!isValidTransactionAmount(properties)) {
                rc = "54";
            } else {
                rc = "00";
            }
        }

        if ("00".equals(rc)) {
            UUID inquiryId = UUID.randomUUID();
            List<CreditBalanceProperties> creditBalancePropertiesList = 
                List.of(new CreditBalanceProperties(inquiryId.toString(), "CF", trxAmount));

            List<ScreenLayoutMasterSummary> resultFinal = 
                prepareFinalResult(inquiryId.toString(), creditBalancePropertiesList);

            fillKeyItemProperties(resultFinal);
        }

        fillFinalResult(result);
        return result;
    }

    private List<AdmissionFormDto> fetchAdmissionData(FormPurchasingProperties properties) {
        String noReg = extractNoReg(properties.getStudentId());
        String url = String.format("%s/opcs/sysadm/wmadmissions/wm-admission-noreg",
            opcServiceProperties.getOpcsUrl(), noReg);

        try {
            ResponseEntity<List<AdmissionFormDto>> response = restTemplate.exchange(
                url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});

            List<AdmissionFormDto> list = response.getBody();
            if (list != null) {
                fillWmAdmissionProperties(list);
            }
            return list != null ? list : new ArrayList<>();
        } catch (Exception ex) {
            logger.info("Error occurred while fetching wm admissions: {}", ex.getMessage());
            return new ArrayList<>();
        }
    }

    private void processInstitutionArea(FormPurchasingProperties properties) {
        if (!institution.isEmpty()) {
            List<AreaProjection> areaList = matrixCAAreaProgRepository.findAreaDetails(
                properties.getCaId(), null, institution);

            if (!areaList.isEmpty()) {
                AreaProjection area = areaList.get(0);
                areaCode = area.getAreaCode();
                areaName = area.getAreaName();
            }
        }

        if (areaCode == null || areaName == null) {
            rc = "26";
        }
    }

    private boolean isInvalidStudentData() {
        return name == null || name.trim().isEmpty() ||
            noReg == null || noReg.trim().isEmpty();
    }

    private boolean isFormBlocked() {
        return !" ".equals(noForm) || block != 2;
    }

    private boolean isAdmitTermBeforeThreshold() {
        try {
            return Integer.parseInt(admitTerm) <= 1161;
        } catch (NumberFormatException e) {
            return true;
        }
    }

    private void processStudentTypeAndLayout(FormPurchasingProperties properties) {
        StudentTypeMaster studentTypeMaster =
            studentTypeMasterRepository.findByTypeName(STUDENT_TYPE_NAME).get(0);
        fillStudentTypeMasterProperties(studentTypeMaster);

        StudentCAScreenStrukLayout strukLayout =
            strukLayoutRepository.findByTypeAndCaId(String.valueOf(studentTypeId),
                properties.getCaId(), null).get(0);
        screenLayoutId = strukLayout.getScreenLayoutId();
    }

    private void calculateStudentFee(FormPurchasingProperties properties) {
        if (byPassMinAmount.equals(BigDecimal.ZERO)) {
            if (trxAmount.compareTo(minTrxAmount) < 0) {
                feeTrxToStudent = feeMinAmtTrxToStudent.multiply(feeBaseTotal);
            } else {
                feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
            }
        } else {
            feeTrxToStudent = feeNormalAmtTrxToStudent.multiply(feeBaseTotal);
        }
    }

    private void calculateTransactionAmount() {
        trxAmount = calculateTrxAmount(trxAmount, feeTrxToStudent);
    }

    private boolean isValidTransactionAmount(FormPurchasingProperties properties) {
        CAFee caFee = caFeeRepository.findByCaId(properties.getCaId()).get(0);
        fillCaFeeProperties(caFee);

        return trxAmount.compareTo(minTrxAmountCa) >= 0 &&
            trxAmount.compareTo(maxTrxAmountCa) <= 0 &&
            trxAmount.compareTo(BigDecimal.ZERO) > 0;
    }

    private String extractNoReg(String studentId) {
        return studentId.substring(3, Math.min(studentId.length(), 23)).trim();
    }


    private void fillFinalResult(StudentCreditResult result) {
        result.setRc(rc);
        result.setNama(name);
        result.setTrxAmountMoney(trxAmount);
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
        List<ScreenLayoutMasterSummary> distinctResults = resultFinal.stream()
            .distinct()
            .toList();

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

    private List<ScreenLayoutMasterSummary> prepareFinalResult(String inquiryId,
                                                               List<CreditBalanceProperties> creditBalanceProperties) {

        List<ScreenLayoutMasterSummary> result = new ArrayList<>();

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

        result =
            screenLayoutMasterSummaryRepository.findInquiryFinalResult2(screenLayoutId, inquiryId);

        creditBalanceRepository.deleteAll(creditBalances);

        return result;
    }

    private void fillCaFeeProperties(CAFee caFee) {
        // providerTrxFee = caFee.getProviderTrxFee();
        // caTrxFee = caFee.getCaTrxFee();
        feeBaseTotal = caFee.getFeeBaseTotal();
        minTrxAmountCa = caFee.getMinTrxAmmount();
        maxTrxAmountCa = caFee.getMaxTrxAmmount();
    }

    private BigDecimal calculateTrxAmount(BigDecimal trxAmount, BigDecimal fee) {
        BigDecimal feeTrxAmount = fee != null ? fee : BigDecimal.ZERO;

        return trxAmount.add(feeTrxAmount);
    }

    private void fillStudentTypeMasterProperties(StudentTypeMaster studentTypeMaster) {
        studentTypeId = studentTypeMaster.getStudentTypeId();
        minTrxAmount = studentTypeMaster.getMinTrxAmount();
        // maxTrxAmount = studentTypeMaster.getMaxTrxAmount();
        byPassMinAmount = studentTypeMaster.getByPassMinAmountTrx();
        feeMinAmtTrxToStudent = studentTypeMaster.getFeeMinAmtTrxToStudent();
        feeNormalAmtTrxToStudent = studentTypeMaster.getFeeNormalAmtTrxToStudent();
    }

    private void fillWmAdmissionProperties(List<AdmissionFormDto> psWmAdmissionsDtoList) {
        AdmissionFormDto wmAdmissions = psWmAdmissionsDtoList.get(0);

        noReg = wmAdmissions.getNoReg();
        name = ((wmAdmissions.getFirstName() != null ? wmAdmissions.getFirstName() : "") + " " +
            (wmAdmissions.getMiddleName() != null ? wmAdmissions.getMiddleName() : "") + " " +
            (wmAdmissions.getLastName() != null ? wmAdmissions.getLastName() : "")).trim();
        institution = wmAdmissions.getInstitution();
        // acadCareer = wmAdmissions.getAcadCareer();
        noForm = wmAdmissions.getNoForm();
        // payment = wmAdmissions.getPayment();
        // paymentBy = wmAdmissions.getPaymentBy();
        // paymentDate = wmAdmissions.getPaymentDate();
        // amount = wmAdmissions.getAmount();
        block = wmAdmissions.getBlock();
        // reversalDate = wmAdmissions.getReversalDate();
        // hargaForm = wmAdmissions.getHargaForm();
        admitTerm = wmAdmissions.getAdmitTerm();
        trxAmount = wmAdmissions.getHargaForm();
    }

    private void resetVariables() {
        rc = "";
        noReg = null;
        name = null;
        institution = null;
        // acadCareer = null;
        noForm = null;
        // payment = null;
        // paymentBy = null;
        // paymentDate = null;
        // amount = null;
        block = null;
        // reversalDate = null;
        // hargaForm = null;
        trxAmount = null;
        admitTerm = null;
        areaCode = null;
        areaName = null;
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
        studentTypeId = null;
        minTrxAmount = null;
        // maxTrxAmount = null;
        byPassMinAmount = null;
        feeTrxToStudent = null;
        feeMinAmtTrxToStudent = null;
        feeNormalAmtTrxToStudent = null;
        // feeTrxToUph = null;
        feeBaseTotal = BigDecimal.ZERO;
        screenLayoutId = null;
        // providerTrxFee = null;
        // caTrxFee = null;
        minTrxAmountCa = null;
        maxTrxAmountCa = null;
    }
}
