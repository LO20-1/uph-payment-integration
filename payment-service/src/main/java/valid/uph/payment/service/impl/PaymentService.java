package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import valid.uph.payment.entity.CaMaster;
import valid.uph.payment.entity.ChannelMaster;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.entity.PaymentFailTrx;
import valid.uph.payment.entity.PaymentLog;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.TrxTypeMaster;
import valid.uph.payment.model.dto.PsSfEpayInqryDto;
import valid.uph.payment.model.dto.PsWmAdmissionsDto;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversePaymentRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifResponse;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPepTransaction;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.model.response.PaymentResponse;
import valid.uph.payment.repository.CaMasterRepository;
import valid.uph.payment.repository.ChannelMasterRepository;
import valid.uph.payment.repository.InquiryHeaderOcsRepository;
import valid.uph.payment.repository.PaymentFailTrxRepository;
import valid.uph.payment.repository.PaymentLogRepository;
import valid.uph.payment.repository.PaymentRequestRepository;
import valid.uph.payment.repository.PaymentTrxRepository;
import valid.uph.payment.repository.TrxTypeMasterRepository;

/**
 * Payment Service Implementation.
 */
@Service
@RequiredArgsConstructor
public class PaymentService {
    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
    private String OPCS_BASE_URL;
    private static final String PAYMENT_INCOMING = "PAYMENT_INCOMING";
    private static final String PAYMENT_OUTGOING = "PAYMENT_OUTGOING";
    private LocalDateTime NOW;
    private final RestTemplate restTemplate;

    private final OpcServiceProperties opcServiceProperties;

    private final UspPaymentEpaymentOcsModifService uspPaymentEpaymentOcsModifService;
    private final RespondDescriptionService respondDescriptionService;

    private final PaymentLogRepository paymentLogRepository;
    private final InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
    private final CaMasterRepository caMasterRepository;
    private final ChannelMasterRepository channelMasterRepository;
    private final PaymentTrxRepository paymentTrxRepository;
    private final TrxTypeMasterRepository trxTypeMasterRepository;
    private final PaymentFailTrxRepository paymentFailTrxRepository;
    private final PaymentRequestRepository paymentRequestRepository;

    private UspPaymentEpaymentOcsModifResponse ocsModifResponse;

    public BaseValueResponse process(PaymentRequest request, String action) {
        BaseValueResponse result = new BaseValueResponse();
        List<CaMaster> caMasterList = new ArrayList<>();
        List<ChannelMaster> channelMasterList = new ArrayList<>();

        OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();
        NOW = LocalDateTime.now();

        try {
            paymentRequestRepository.save(
                valid.uph.payment.model.PaymentRequest.builder()
                    .admin(request.getAdmin())
                    .caId(request.getCaId())
                    .channelCode(request.getChannelCode())
                    .createdAt(NOW)
                    .jamBayar(request.getJamBayar())
                    .nama(request.getNama())
                    .pemanggil(request.getPemanggil())
                    .studentId(request.getStudentId())
                    .tglBayar(request.getTglBayar())
                    .trxAmount(request.getTrxAmount())
                    .trxSeqNumber(request.getTrxSeqNumber())
                    .build()
            );
        } catch (Exception e) {
            logger.info("Failed to insert to payment request: {} {}", request, e.getMessage());
            result.setSuccess(false);
            result.setMessage("Failed to insert payment reqeust: " +  e.getMessage());
            return result;
        }
        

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
        Long studentTypeId = null;
        String noSlip = null;
        String noPeserta = null;
        Integer idMstPmb2 = null;
        Integer idMstPmb2Next = null;
        BigDecimal disc = null;
        BigDecimal denda = null;
        BigDecimal feeTrxProvider = null;
        BigDecimal feeTrxCa = null;
        BigDecimal feeBaseTotal = null;
        BigDecimal feeTrxToStudent = null;
        String newNim = null;
        String trxTypeId = null;
        LocalDateTime batasInquiry = null;
        String noReg = null;
        String institution = null;
        LocalDateTime dueDate = null;
        String rc = null;
        String thnAkd = null;
        Long semAkd = null;

        if (!request.getTrxSeqNumber().isEmpty() && !request.getTrxSeqNumber().isBlank()) {
            savePaymentLog(request.getTrxSeqNumber(), PAYMENT_INCOMING, NOW);
        }

        batasInquiry = NOW.minus(1, ChronoUnit.MINUTES);
        request.setNama(request.getNama().replace(",", ""));

        if (checkStudentId(request.getStudentId())) {
            rc = "33";
            logger.info(String.format("Student id bukan berupa emplid"));

        }

        if (rc == null) {
            caMasterList = caMasterRepository.findByIdentity(request.getCaId());
            channelMasterList = channelMasterRepository.findByIdentity(request.getChannelCode());
            logger.info("Rc is still null, indicates proses continues normally");
            if (caMasterList.isEmpty() || channelMasterList.isEmpty()) {
                rc = "07";
                logger.info(String.format("Area code is null"));
            } else {
                if (request.getTrxAmount().compareTo(BigDecimal.ZERO) == 0) {
                    rc = "71";
                } else {

                    List<PaymentTrx> paymentTrxList =
                        paymentTrxRepository.findByIdentity(request.getTrxSeqNumber());

                    if (!paymentTrxList.isEmpty()) {
                        rc = "70";

                    } else {
                        if (request.getStudentId().length() > 11) {
                            TrxTypeMaster trxTypeMaster =
                                trxTypeMasterRepository.getTrxTypeId(request.getStudentId());

                            trxTypeId = trxTypeMaster.getTrxTypeId();

                            if (trxTypeId.equals("900")) {
                                noReg = request.getStudentId()
                                    .substring(3, Math.min(23, request.getStudentId().length()));
                                List<PsWmAdmissionsDto> psWmAdmissionsDtoList = new ArrayList<>();

                                String url = String.format("%s/opcs/sysadm/wmadmissions/%s", OPCS_BASE_URL, noReg);
                                logger.info(String.format("Requesting ps wm admission with URL: %s", url));

                                try {
                                    ResponseEntity<List<PsWmAdmissionsDto>> responseEntity =
                                        restTemplate.exchange(url, HttpMethod.GET, null,
                                            new ParameterizedTypeReference<>() {
                                            });

                                    psWmAdmissionsDtoList = responseEntity.getBody();

                                    institution = psWmAdmissionsDtoList.get(0).getInstitution();

                                } catch (Exception ex) {
                                    logger.info(String.format("Error occurred while fetching ps wm admission : %s",
                                        ex.getMessage()));
                                }

                                if (institution.equals("UPHMN")) {
                                    // TODO: usp_Payment_ePayment_900_MDN
                                } else {
                                    if (institution.equals("UPH")) {
                                        // TODO : usp_Payment_ePayment_900
                                    }
                                }
                            } else {
                                rc = "33";
                            }
                        } else {
                            System.out.println("Making data of ocs");
                            UspPaymentEpaymentOcsModifRequest ocsModifRequest =
                                UspPaymentEpaymentOcsModifRequest.builder()
                                    .studentId(request.getStudentId())
                                    .nama(request.getNama())
                                    .caId(request.getCaId())
                                    .channelCode(request.getChannelCode())
                                    .trxAmount(request.getTrxAmount())
                                    .admin(request.getAdmin())
                                    .trxSeqNumber(request.getTrxSeqNumber())
                                    .tanggalBayar(request.getTglBayar())
                                    .waktuBayar(request.getJamBayar())
                                    .transactionDateTime(
                                        request.getTglBayar().atTime(request.getJamBayar()))
                                    .pemanggil(request.getPemanggil())
                                    .build();
                            if (!checkPaymentData(request.getStudentId(), batasInquiry)) {
                                logger.info(
                                    String.format("MENGAMBIL DATA DARI INQUIRY_HEADER_OCS"));

                                if (!request.getPemanggil().equals("Test")) {
                                    ocsModifResponse =
                                        uspPaymentEpaymentOcsModifService.addPaymentQueue(
                                            ocsModifRequest, action);
                                } else {
                                    ocsModifResponse =
                                        uspPaymentEpaymentOcsModifService.addPaymentQueue(
                                            ocsModifRequest, action);
                                }
                            } else {
                                logger.info(String.format("TIDAK ADA DATA DI INQUIRY_HEADER_OCS"));

                                if (!checkInquiryData(request.getStudentId())) {

                                    if (!request.getPemanggil().equals("Test")) {
                                        ocsModifResponse =
                                            uspPaymentEpaymentOcsModifService.addPaymentQueue(
                                                ocsModifRequest, action);
                                    } else {
                                        ocsModifResponse =
                                            uspPaymentEpaymentOcsModifService.addPaymentQueue(
                                                ocsModifRequest, action);
                                    }
                                } else {
                                    rc = "33";
                                }
                            }
                            if (ocsModifResponse != null) {
                                rc = ocsModifResponse.getRc();
                                areaCode = ocsModifResponse.getAreaCode();
                                itemRow1 = ocsModifResponse.getItemRow1();
                                itemRow2 = ocsModifResponse.getItemRow2();
                                itemRow3 = ocsModifResponse.getItemRow3();
                                itemRow4 = ocsModifResponse.getItemRow4();
                                itemRow5 = ocsModifResponse.getItemRow5();
                                ketItemRow1 = ocsModifResponse.getKetItemRow1();
                                ketItemRow2 = ocsModifResponse.getKetItemRow2();
                                ketItemRow3 = ocsModifResponse.getKetItemRow3();
                                ketItemRow4 = ocsModifResponse.getKetItemRow4();
                                ketItemRow5 = ocsModifResponse.getKetItemRow5();
                            }
                        }
                    }

                    if (areaCode == null || areaCode.equals("")) {
                        rc = "26";
                    }

                    if (rc.trim().length() < 2 && !rc.equals("00")) {
                        rc = "07";
                    }

                    if (rc == null || rc.isEmpty()) {
                        rc = "07";
                    }
                }
            }
        }

        logger.info(String.format("Filling up final result"));
        if (request.getPemanggil().equals("Provider") || request.getPemanggil().equals("Test")) {
            PaymentResponse payment = new PaymentResponse();

            payment.setResponCode(rc);
            payment.setResponDescription(respondDescriptionService.process(rc));
            payment.setStudentId(request.getStudentId());
            payment.setNama(request.getNama());
            payment.setTrxAmount(String.valueOf(request.getTrxAmount()));
            payment.setAdmin(String.valueOf(request.getAdmin()));
            payment.setKetItemRow1(ketItemRow1);
            payment.setItemRow1(itemRow1);
            payment.setKetItemRow2(ketItemRow2);
            payment.setItemRow2(itemRow2);
            payment.setKetItemRow3(ketItemRow3);
            payment.setItemRow3(itemRow3);
            payment.setKetItemRow4(ketItemRow4);
            payment.setItemRow4(itemRow4);
            payment.setKetItemRow5(ketItemRow5);
            payment.setItemRow5(itemRow5);
            payment.setMlpoRef(request.getTrxSeqNumber());
            payment.setTglBayar(request.getTglBayar().toString());
            payment.setJamBayar(request.getJamBayar().toString());
            payment.setCaId(request.getCaId());
            payment.setChannelCode(request.getChannelCode());
            payment.setDueDate(null);
            payment.setAreaCode(areaCode);
            payment.setAreaName(areaName);

            result.setValue(payment);
        } else {
            if (request.getPemanggil().equals("Rekap")) {
                PaymentResponse payment = new PaymentResponse();

                payment.setResponCode(rc);
            }
        }

        if (!request.getTrxSeqNumber().isEmpty() && !request.getTrxSeqNumber().isEmpty()) {
            insertPaymentLog(request.getTrxSeqNumber(), PAYMENT_OUTGOING, NOW);
        }

        if(ocsModifResponse == null || !rc.equals("00")) {
            logger.info("***************************");
            logger.info("Payment Process failed from validation for student: " + request.getStudentId() + " " + request.getTrxSeqNumber());
            logger.info("rc: " + rc);
            logger.info("***************************");

            logger.info(String.format("INSERT INTO ePayment.dbo.Payment_Fail_Trx"));

            PaymentFailTrx entity = new PaymentFailTrx();

            entity.setTrxSeqNumber(request.getTrxSeqNumber());
            entity.setCaId(request.getCaId());
            entity.setChannelCode(request.getChannelCode());
            entity.setAreaCode(areaCode);

            LocalDateTime paymentDate = request.getTglBayar().atTime(request.getJamBayar());

            entity.setPaymentDate(paymentDate);
            entity.setThnAkd(thnAkd);
            entity.setSemAkd(semAkd);
            entity.setStudentId(request.getStudentId());
            entity.setTrxAmount(request.getTrxAmount());
            entity.setStudentTypeId(studentTypeId);
            entity.setNoSlip(noSlip);
            entity.setNoPeserta(noPeserta);
            entity.setIdMstPmb2(idMstPmb2);
            entity.setDisc(disc);
            entity.setDenda(denda);
            entity.setDueDate(dueDate);
            entity.setFeeTrxProvider(feeTrxProvider);
            entity.setFeeTrxCa(feeTrxCa);
            entity.setFeeBaseTotal(feeBaseTotal);
            entity.setFeeTrxToStudent(feeTrxToStudent);
            entity.setIdMstPmb2Next(idMstPmb2Next);
            entity.setNewNim(newNim);
            entity.setResponCode(rc);
            entity.setTrxTypeId(trxTypeId);

            paymentFailTrxRepository.save(entity);
        }

        return result;
    }

    private void insertPaymentLog(String trxSeqNumber, String eventName, LocalDateTime timeEvent) {
        PaymentLog paymentLog = new PaymentLog();

        paymentLog.setTrxSeqNumber(trxSeqNumber);
        paymentLog.setEventName(eventName);
        paymentLog.setTimeEvent(timeEvent);

        paymentLogRepository.save(paymentLog);
    }

    private Boolean checkInquiryData(String studentId) {
        List<PsSfEpayInqryDto> psSfEpayInqryDtoList = new ArrayList<>();

        //modified 
        String url =
            String.format("%s/opcs/sysadm/epayinqry/inqry-studentid/%s", OPCS_BASE_URL, studentId);
        logger.info(String.format("Requesting e-pay inquiry with URL: %s", url));

        try {
            ResponseEntity<List<PsSfEpayInqryDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            psSfEpayInqryDtoList = responseEntity.getBody();

            Map<String, PsSfEpayInqryDto> aggregationMap = new HashMap<>();

            for (PsSfEpayInqryDto inquiry : psSfEpayInqryDtoList) {
                String emplid = inquiry.getEmplid();
                String campusId = inquiry.getCampusId();
                String key = emplid + "_" + campusId;

                PsSfEpayInqryDto aggregatedData =
                    aggregationMap.getOrDefault(key, new PsSfEpayInqryDto());

                aggregatedData.setEmplid(emplid);
                aggregatedData.setCampusId(campusId);

                BigDecimal aggValue = aggregatedData.getUSffmaamt();
                BigDecimal inquiryValue = inquiry.getUSffmaamt();

                BigDecimal result = (aggValue != null ? aggValue : BigDecimal.ZERO)
                    .add(inquiryValue != null ? inquiryValue : BigDecimal.ZERO);

                aggregatedData.setUSffmaamt(result);
                aggregationMap.put(key, aggregatedData);
            }

            boolean existsValidData = aggregationMap.values().stream()
                .anyMatch(data -> data.getUSffmaamt().compareTo(BigDecimal.ZERO) > 0);

            psSfEpayInqryDtoList.clear();

            if (existsValidData) {
                psSfEpayInqryDtoList.addAll(aggregationMap.values());
            } else {
                logger.info("No valid data to be processed");
            }

            logger.info("Aggregated e-pay inquiry data: " + psSfEpayInqryDtoList);

        } catch (Exception ex) {
            logger.info(
                String.format("Error occurred while fetching e-pay inquiry : %s", ex.getMessage()));
        }

        return psSfEpayInqryDtoList.isEmpty();
    }

    private Boolean checkPaymentData(String studentId, LocalDateTime batasInquiry) {
        List<InquiryHeaderOcs> inquiryHeaderOcsList = new ArrayList<>();

        try {
            inquiryHeaderOcsList = inquiryHeaderOcsRepository.findPayment(studentId, batasInquiry);
        } catch (Exception e) {
            logger.info("ASDASDASD : ", e.getMessage());
        }

        return inquiryHeaderOcsList.isEmpty();
    }

    private Boolean checkStudentId(String studentId) {
        List<PsSfEpayInqryDto> psSfEpayInqryDtoList = new ArrayList<>();

        //modified
        String url = String.format("%s/opcs/sysadm/epayinqry/%s", OPCS_BASE_URL, studentId);
        logger.info(String.format("Requesting e-pay inquiry with URL: %s", url));

        try {
            ResponseEntity<List<PsSfEpayInqryDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            psSfEpayInqryDtoList = responseEntity.getBody();
            System.out.println(psSfEpayInqryDtoList);

        } catch (Exception ex) {
            logger.info(
                String.format("Error occurred while fetching e-pay inquiry : %s", ex.getMessage()));
        }

        return psSfEpayInqryDtoList.isEmpty();
    }

    private void savePaymentLog(String trxSeqNumber, String eventName, LocalDateTime timeEvent) {
        PaymentLog paymentLog = new PaymentLog();

        paymentLog.setTrxSeqNumber(trxSeqNumber);
        paymentLog.setEventName(eventName);
        paymentLog.setTimeEvent(timeEvent);

        paymentLogRepository.save(paymentLog);
    }

    public BaseValueResponse reversePayment(ReversePaymentRequest request) {
        BaseValueResponse<UspPepTransaction> response =
            BaseValueResponse.<UspPepTransaction>builder()
                .value(
                    uspPaymentEpaymentOcsModifService.doReversal(
                        request.getEmplidParse(),
                        request.getTrxAmount(),
                        request.getSofiCode(),
                        request.getSeqNum(),
                        request.getTrxDateTime()
                    ))
                .message("Payment Reversed")
                .build();

        if (response.getValue().getHasilWeb() == null ||
            !response.getValue().getHasilWeb().equals("00")) {
            response.setMessage("Payment Failed To Processed");
        }

        return response;
    }
}
