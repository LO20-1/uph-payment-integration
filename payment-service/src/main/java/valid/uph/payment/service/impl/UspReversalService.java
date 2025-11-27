package valid.uph.payment.service.impl;

import java.io.StringReader;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import valid.uph.payment.entity.CaMaster;
import valid.uph.payment.entity.ChannelMaster;
import valid.uph.payment.entity.FormUnUsed;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.PiutMhs;
import valid.uph.payment.entity.PsPaymentTbl;
import valid.uph.payment.entity.PsPersonalData;
import valid.uph.payment.entity.PsWmFormSequenceFailed;
import valid.uph.payment.entity.ReversalFailTrx;
import valid.uph.payment.entity.ReversalLog;
import valid.uph.payment.entity.ReversalLogByUser;
import valid.uph.payment.entity.ReversalNewEmplid;
import valid.uph.payment.entity.ReversalTrx;
import valid.uph.payment.model.dto.PsNimHistoryDto;
import valid.uph.payment.model.dto.PsWmAdmissionsDto;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentDetailOcsProjection;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentFormProjection;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.PaymentTrxReversalProjection;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversalPaymentRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversalResponse;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPepTransaction;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.PaymentServiceProperties;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.repository.CaMasterRepository;
import valid.uph.payment.repository.ChannelMasterRepository;
import valid.uph.payment.repository.FormUnUsedRepository;
import valid.uph.payment.repository.InquiryHeaderOcsRepository;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;
import valid.uph.payment.repository.OpcsKuotaRepository;
import valid.uph.payment.repository.PaymentDetailOcsRepository;
import valid.uph.payment.repository.PaymentDetailTrxRepository;
import valid.uph.payment.repository.PaymentTrxRepository;
import valid.uph.payment.repository.PiutMhsRepository;
import valid.uph.payment.repository.ResponMasterRepository;
import valid.uph.payment.repository.ReversalFailTrxRepository;
import valid.uph.payment.repository.ReversalLogByUserRepository;
import valid.uph.payment.repository.ReversalLogRepository;
import valid.uph.payment.repository.ReversalNewEmplidRepository;
import valid.uph.payment.repository.ReversalTrxRepository;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;

@Slf4j
@RequiredArgsConstructor
@Service
public class UspReversalService {

    private final ReversalLogRepository reversalLogRepository;
    private final CaMasterRepository caMasterRepository;
    private final ChannelMasterRepository channelMasterRepository;
    private final ReversalTrxRepository reversalTrxRepository;
    private final PaymentTrxRepository paymentTrxRepository;
    private final OpcServiceProperties opcServiceProperties;
    private final PaymentDetailOcsRepository paymentDetailOcsRepository;
    private final MatrixCaAreaProgRepository matrixCaAreaProgRepository;
    private final InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
    private final ReversalNewEmplidRepository reversalNewEmplidRepository;
    private final OpcsKuotaRepository opcsKuotaRepository;
    private final SystemParameterEpaymentRepository systemParameterEpaymentRepository;
    private final FormUnUsedRepository formUnUsedRepository;
    private final PaymentDetailTrxRepository paymentDetailTrxRepository;
    private final PiutMhsRepository piutMhsRepository;
    private final ReversalFailTrxRepository reversalFailTrxRepository;
    private final ResponMasterRepository responMasterRepository;
    private final ReversalLogByUserRepository reversalLogByUserRepository;
    private final PaymentServiceProperties paymentServiceProperties;

    private final RestTemplate restTemplate;
    private static final Logger logger = LoggerFactory.getLogger(UspReversalService.class);

    private static final String EVENT_REVERSAL_INCOMING = "Reversal Incoming";
    private static final String EVENT_REVERSAL_OUTGOING = "Reversal Outgoing";
    private static String OPCS_BASE_URL;

    
    public BaseValueResponse<ReversalResponse> mainProcess(ReversalPaymentRequest request) {
        initilaizeVariables();
        logger.info("Start Reversal Process");
        logger.info("======================================================");
        LocalDateTime now = LocalDateTime.now();
        String rc = null;
        String emplId = null;
        PsPersonalData psPersonalData = null;
        
        if (!request.getTrxSeqNumber().isEmpty() && !request.getTrxSeqNumber().isBlank()) {
            saveReverseLog(request.getTrxSeqNumber(), EVENT_REVERSAL_INCOMING, now);
        }

        LocalDateTime reversalDate = request.getTglReversal().atTime(request.getJamReversal());

        List<CaMaster> caMasterList = caMasterRepository.findByIdentity(request.getCaId());
        List<ChannelMaster> channelMasterList = channelMasterRepository.findByIdentity(request.getChannelCode());

        if (caMasterList.isEmpty() || channelMasterList.isEmpty()) {
            rc = "26";
        }else {
            if (reversalTrxRepository.findById(request.getTrxSeqNumber()).isPresent()) {
                rc = "49";
            }else {
                PaymentTrxReversalProjection payment = paymentTrxRepository.getPaymentTrxReversalBySeqnum(request.getTrxSeqNumber());
                if (payment == null) {
                    log.warn("No payment found for trxSeqNumber: {}", request.getTrxSeqNumber());
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment transaction not found for sequence number " + request.getTrxSeqNumber());
                }

                if (validateReversalData(payment, request)) {
                    psPersonalData = getPersonalDatabyEmplidOrCampusId(request.getStudentId());
                    List<PsPaymentTbl> psPaymentTbls = createAndPopulatePsPaymentTbl(request.getTrxSeqNumber());

                    if (psPersonalData != null || !psPaymentTbls.isEmpty()) {
                        Optional<PsPaymentTbl> ppTransaction = psPaymentTbls.stream()
                            .filter(p -> p.getRef1Descr().equals(request.getTrxSeqNumber()) && p.getPaymentAmt() == request.getTrxAmount())
                            .findFirst();
                        
                        if (ppTransaction.isPresent()) {
                            logger.info("Do Ocs Reversal Process");
                            rc = doOcsProcess(request.getTrxSeqNumber(), reversalDate, emplId, request.getTrxAmount(), request.getCaId());
                        }else {
                            logger.info("Do Ocs Reversal Process");
                            rc = doOcsProcess(request.getTrxSeqNumber(), reversalDate, request.getStudentId(), request.getTrxAmount(), request.getCaId());
                        }
                    }
                    if(payment.getTrxTypeId().equals("900")) {
                        if (payment.getAreaCode().equals("100")) {
                            logger.info("Do 900 Reversal Process");
                            rc = do900Process(payment.getTrxSeqNumber(), reversalDate, request.getStudentId());
                        }else {
                            logger.info("Do 900 Mdn Reversal Process");
                            rc = do900MdnProcess(payment.getTrxSeqNumber(), reversalDate, request.getStudentId());
                        }
                    }else if(payment.getTrxTypeId().equals("800") || payment.getTrxTypeId().equals("700")) { 
                        logger.info("Do Mhs Reversal Process");
                        rc = doMhsProcess(request.getTrxSeqNumber(), reversalDate, request.getStudentId());
                    }
                }else {
                    if (payment.getTrxSeqNumber() == null ) {
                        rc = "49";
                    }

                    if (payment.getTrxAmount().compareTo(request.getTrxAmount()) != 0) {
                        rc = "59";
                        logger.info("Invalid StudentId " + payment.getTrxAmount() + " <> " + request.getTrxAmount());
                    }

                    if (!payment.getStudentId().equals(request.getStudentId())) {
                        rc = "33";
                        logger.info("Invalid StudentId " + payment.getStudentId() + " <> " + request.getStudentId());
                    }

                    if (payment.getRecapLogId() != null) {
                        rc = "50";
                    }

                    if (ChronoUnit.MINUTES.between(reversalDate, payment.getPaymentDate()) <= 10) {
                        rc = "07";
                    }
                }
            }
        }

        if (!rc.equals("00") || rc == null) {
            if (rc == null) {
                rc = "81";
            }
            reversalFailTrxRepository.save(
                ReversalFailTrx.builder()
                .trxSeqNumber(request.getTrxSeqNumber())
                .reversalByProcessRekap(false)
                .responCode(rc)
                .reversalDate(reversalDate)
                .build()
            );
        }

        if (rc == null) {
            rc = "81";
        }

        String description = "Description not found for respond code: " + rc;
        try {
            description = responMasterRepository.findById(rc).get().getResponDescription();
        } catch (Exception e) {
            logger.info(description);
        }
        
        ReversalResponse response = new ReversalResponse();
        response.setResponCode(rc);
        response.setResponDescription(description);
        response.setStudentId(request.getStudentId());
        response.setTrxAmount(request.getTrxAmount());
        response.setAdmin(request.getAdmin());
        response.setMlpoRef(request.getTrxSeqNumber());
        response.setTglReversal(reversalDate.toLocalDate());
        response.setJamReversal(reversalDate.toLocalTime());
        response.setCaId(request.getCaId());
        response.setChannelCode(request.getChannelCode());

        if (!request.getPemanggil().equals("Provider")) {
            reversalLogByUserRepository.save(
                ReversalLogByUser.builder()
                .trxSeqNumber(request.getTrxSeqNumber())
                .reversalDate(reversalDate)
                .reversalBy(request.getPemanggil())
                .reversalRc(rc)
                .build()
            );
        }

        if (request.getTrxSeqNumber() != null && !request.getTrxSeqNumber().equals("")) {
            reversalLogRepository.save(
                ReversalLog.builder()
                .trxSeqNumber(request.getTrxSeqNumber())
                .eventName(EVENT_REVERSAL_OUTGOING)
                .timeEvent(LocalDateTime.now())
                .build()
            );
        }

        BaseValueResponse baseResponse = BaseValueResponse.<ReversalResponse>builder()
            .success(true)
            .value(response)
            .build();

        if (!rc.equals("00")) {
            logger.info("**********************************************");
            logger.info("reversal not proccessed with rc: " + rc);
            logger.info("desciption: " + description);
            logger.info("**********************************************");
        }

        return baseResponse;
    }

    private void initilaizeVariables() {
        OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();
    }

    @Transactional
    public UspPepTransaction doReversal(
        String emplidParse,
        BigDecimal trxAmount,
        String sofiCode,
        String seqNum,
        LocalDateTime trxDateTime
    ) {
        logger.info("=====================================");
        logger.info("Do Reverse Transaction");
        UspPepTransaction uspPepTransaction = new UspPepTransaction();
        try {
            String url = paymentServiceProperties.getReversalEndpoint();

            String soapRequest = """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:csx="http://xmlns.oracle.com/Enterprise/Tools/schemas/CSX_EPAYMENT_REQ.v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <csx:CSX_EPAYMENT_REQ>
                        <csx:STDNT_ID>%s</csx:STDNT_ID>
                        <csx:TRX_AMOUNT>%s</csx:TRX_AMOUNT>
                        <csx:CA_ID>%s</csx:CA_ID>
                        <csx:TRX_SEQ_NBR>%s</csx:TRX_SEQ_NBR>
                        <csx:TRANS_DT>%s</csx:TRANS_DT>
                    </csx:CSX_EPAYMENT_REQ>
                </soapenv:Body>
                </soapenv:Envelope>    
            """;

            soapRequest = soapRequest.format(
                soapRequest,
                emplidParse,
                trxAmount,
                sofiCode,
                seqNum,
                trxDateTime.toLocalDate().format(DateTimeFormatter.ISO_DATE)
            ); 

            logger.info(soapRequest);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("text/xml; charset=UTF-8"));
            headers.add("SOAPAction", "CSX_EPAYMENT_WS_REVERSAL.v1"); 

            HttpEntity<String> request = new HttpEntity<>(soapRequest, headers);
            ResponseEntity<String> wsdlResponse = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

            logger.info("=====================================");
            logger.info(wsdlResponse.getBody());
            String hasilWeb = getHasilWebFromReverseXml(wsdlResponse.getBody());
            uspPepTransaction.setHasilWeb(hasilWeb);
        } catch (Exception e) {
            logger.info(e.getMessage());
            uspPepTransaction.setHasilWeb("ER");
        }

        return uspPepTransaction;
    }

    private String getHasilWebFromReverseXml(String xml) {
        try {
            // disabled unsafe xml
            // DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            // DocumentBuilder builder = factory.newDocumentBuilder();
            // Document doc = builder.parse(new InputSource(new StringReader(xml)));

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            // 💥 Disable XXE-related features
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);

            // Create and use the secure builder
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new InputSource(new StringReader(xml)));

            NodeList nodeList = doc.getElementsByTagName("RESP_CD");
            if  (nodeList.getLength() > 0) {
                return nodeList.item(0).getTextContent();
            }
        } catch (Exception e) {
            logger.info("**************************************");
            logger.info(xml);
            logger.info(e.getMessage());
            logger.info("**************************************");
        }
        return null;
    }

    private void saveReverseLog(String trxSeqNumber, String eventName, LocalDateTime timeEvent) {
        reversalLogRepository.save(
            ReversalLog.builder()
            .trxSeqNumber(trxSeqNumber)
            .eventName(eventName)
            .timeEvent(timeEvent)
            .build()
        );
    }

    private boolean validateReversalData(
        PaymentTrxReversalProjection payment,
        ReversalPaymentRequest request
    ) {
        LocalDateTime reversalDate = request.getTglReversal().atTime(request.getJamReversal());
        return payment.getTrxSeqNumber() != null 
            && payment.getTrxAmount().compareTo(request.getTrxAmount()) == 0
            && payment.getStudentId().equals(request.getStudentId())
            && payment.getRecapLogId() == null
            && (reversalDate.isAfter(payment.getPaymentDate()) || ChronoUnit.MINUTES.between(reversalDate, payment.getPaymentDate()) >= 10);
    }

    private PsPersonalData getPersonalDatabyEmplidOrCampusId(String studentId) {
        String url = String.format(
            "%s/opcs/sysadm/personaldata/search?emplid=%s&campusId=%s",
            OPCS_BASE_URL,
            studentId,
            studentId
        );

        ResponseEntity<PsPersonalData> response =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            }
        );

        return response.getBody();
    }

    private List<PsPaymentTbl> createAndPopulatePsPaymentTbl(String trxSeqNum) { 
        String url = String.format("%s/opcs/sysadm/payment/trxSeqNum/%s", OPCS_BASE_URL, trxSeqNum);
        ResponseEntity<List<PsPaymentTbl>> responseEntityList =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            }
        );
        
        return responseEntityList.getBody();
    }

    @Transactional
    private String doOcsProcess(
        String trxSeqNumber,
        LocalDateTime reversalDate,
        String accountId,
        BigDecimal trxAmountRecorded,
        String caId
    ) {
        String rc = null;
        Integer newEmplid = 0;
        List<PaymentDetailOcsProjection> paymentDetailOcsList =
            paymentDetailOcsRepository.findByTrxSeqNumber(trxSeqNumber);

        int totalPaymentCount = paymentDetailOcsList.size();

        PaymentTrx payment = paymentTrxRepository.geSuccesstPaymentTrx(trxSeqNumber, trxAmountRecorded, caId);
        String sofiCode = matrixCaAreaProgRepository.getSofiCodeByCaAndAreaCode(caId, payment.getAreaCode());

        InquiryHeaderOcs inquiryHeader =
            inquiryHeaderOcsRepository.findById(payment.getInquiryId()).get();

        
        String url = String.format("%s/opcs/sysadm/nimhistory/nim-nbrid/%s", OPCS_BASE_URL, inquiryHeader.getCampusId());
        ResponseEntity<List<PsNimHistoryDto>> nimHistoryListResponse =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            }
        );

        List<PsNimHistoryDto> nimHistoryList = nimHistoryListResponse.getBody();
        List<PsPaymentTbl> psPaymentTbls = createAndPopulatePsPaymentTbl(trxSeqNumber);
        
        String emplid = "";
        if (!psPaymentTbls.isEmpty()) {
            try {
                emplid = nimHistoryList.get(0).getCurrentEmplid();
            } catch (Exception e) {
            }
            try {
                emplid = psPaymentTbls.get(0).getEmplid();
            } catch (Exception e) {
            }
        }
        logger.info("Finish Emplid");
        InquiryHeaderOcs inquiryHeaderFlag =
            inquiryHeaderOcsRepository.findInquiryFlagWithId(accountId, payment.getInquiryId());
        UspPepTransaction reversalResponse = null;
        if (payment.getPaymentDate() == null) {
            rc = "59";
            return rc;
        }else {
            try {
                if((emplid != null || !emplid.equals("")) && !emplid.equals(payment.getEmplid())) {
                    reversalResponse = doReversal(emplid, trxAmountRecorded, sofiCode, trxSeqNumber, reversalDate);
                    newEmplid = 1;
                }else {
                    reversalResponse = doReversal(payment.getEmplid(), trxAmountRecorded, sofiCode, trxSeqNumber, reversalDate);
                }
                rc = reversalResponse.getHasilWeb();

                if (rc.equals("00")) {
                    reversalTrxRepository.save(ReversalTrx.builder()
                        .trxSeqNumber(trxSeqNumber)
                        .reversalByProcessRekap(false)
                        .responCode(rc)
                        .reversalDate(reversalDate)
                        .build()
                    );

                    if (newEmplid == 1) {
                        reversalNewEmplidRepository.save(ReversalNewEmplid.builder()
                            .trxSeqNumber(trxSeqNumber)
                            .newEmplid(emplid)
                            .build()                        
                        );
                    }

                    if (
                        inquiryHeaderFlag.getFlagUpdateKuota() == 1 
                        && opcsKuotaRepository.existsByAcadProgAndStrm(inquiryHeaderFlag.getAcadProg(), inquiryHeaderFlag.getStrm())
                    ) {
                        opcsKuotaRepository.incrementKuotaIfPositive(inquiryHeaderFlag.getAcadProg(), inquiryHeaderFlag.getStrm());
                    }
                }
            } catch (Exception e) {
                rc = "81";
                logger.info("error while processing reversal ocs");
                logger.info(e.getMessage());
            }
        }

        return rc;
    }

    private String do900Process(
        String trxSeqNumber,
        LocalDateTime reversalDate,
        String accountId
    ) {
        String rc = null;
        String noReg = accountId.substring(3).trim();

        PaymentFormProjection paymentForm = paymentTrxRepository.findPaymentFormDetails(trxSeqNumber, noReg);
        List<PsWmAdmissionsDto> psWmAdmissionsDtos = null;

        String url = String.format("%s/opcs/sysadm/wmadmissions/noreg/%s", OPCS_BASE_URL, noReg);
        ResponseEntity<List<PsWmAdmissionsDto>> response =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            }
        );

        psWmAdmissionsDtos = response.getBody();
        PsWmAdmissionsDto psWmAdmission = psWmAdmissionsDtos.get(0);

        if (
            paymentForm.getStatusValid() != 1 
            || psWmAdmission.getPayment() != 6 
            || psWmAdmission.getPaymentDate() == null 
            || psWmAdmission.getBlock() != 3
        ) {
            rc = "59";
        }else {
            String runningNum = systemParameterEpaymentRepository.findRunningNumberForm();

            boolean updateRunning = false;
            if (psWmAdmission.getNoForm().substring(3, Math.min(psWmAdmission.getNoForm().length(), 18)).equals(runningNum)) {
                updateRunning = true;
            }

            try {
                url = String.format("%s/opcs/sysadm/wmadmissions/payment-admission-reversal/%s/?date=%s", OPCS_BASE_URL, noReg, reversalDate);
                ResponseEntity<BaseValueResponse> reversalUdapteResponse =
                    restTemplate.exchange(url, HttpMethod.PUT, null,
                        new ParameterizedTypeReference<>() {
                    }
                );
            } catch (Exception e) {
                logger.info("Error while trying to update wsadmission reversal");
                logger.info(e.getMessage());
                rc = "99";

                return rc;
            }
            
            
            try {
                if (updateRunning) {
                    systemParameterEpaymentRepository.decrementRunningNumber();
                }else {
                    formUnUsedRepository.save(FormUnUsed.builder()
                        .noformUnused(
                            Long.parseLong(
                                psWmAdmission.getNoForm().substring(
                                    3, 
                                    Math.min(psWmAdmission.getNoForm().length(),
                                     18
                                    )
                                )
                            )
                        )
                        .build()
                    );
                }
                
                rc = "00";

                reversalTrxRepository.save(
                    ReversalTrx.builder()
                    .trxSeqNumber(trxSeqNumber)
                    .reversalByProcessRekap(false)
                    .responCode(rc)
                    .reversalDate(reversalDate)
                    .build()
                );
            } catch (Exception e) {
                logger.info("Error while finishing Reversal 900");
                logger.info(e.getMessage());
                rc = "81";
            }
        }

        return rc;
    } 

    private String do900MdnProcess( 
        String trxSeqNumber,
        LocalDateTime reversalDate,
        String accountId
    ) {
        String rc = null;
        String noReg = accountId.substring(3).trim();

        PaymentFormProjection paymentForm = paymentTrxRepository.findPaymentFormDetails(trxSeqNumber, noReg);
        List<PsWmAdmissionsDto> psWmAdmissionsDtos = null;

        String url = String.format("%s/opcs/sysadm/wmadmissions/noreg/%s", OPCS_BASE_URL, noReg);
        ResponseEntity<List<PsWmAdmissionsDto>> response =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            }
        );

        psWmAdmissionsDtos = response.getBody();
        PsWmAdmissionsDto psWmAdmission = psWmAdmissionsDtos.get(0);

        if (
            paymentForm.getStatusValid() != 1 
            || psWmAdmission.getPayment() != 6 
            || psWmAdmission.getBlock() != 3
        ) {
            rc = "59";
        }else {
            url = String.format("%s/opcs/sysadm/wmadmissions/payment-admission/%s/?date=%s", OPCS_BASE_URL, noReg, reversalDate);
            ResponseEntity<BaseValueResponse> reversalUdapteResponse =
                restTemplate.exchange(url, HttpMethod.PUT, null,
                    new ParameterizedTypeReference<>() {
                }
            );

            PsWmFormSequenceFailed body = PsWmFormSequenceFailed.builder()
                .id(null)
                .lastVal(null)
                .created(reversalDate)
                .build();
            
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<PsWmFormSequenceFailed> request = new HttpEntity<>(body, headers);
            
            url = String.format("%s/opcs/sysadm/wmformsequencefailed", OPCS_BASE_URL);
            ResponseEntity<PsWmFormSequenceFailed> insertResponse =
                restTemplate.exchange(url, HttpMethod.POST, request,
                    new ParameterizedTypeReference<>() {
                }
            );

            rc = "00";

            reversalTrxRepository.save(
                ReversalTrx.builder()
                .trxSeqNumber(trxSeqNumber)
                .reversalByProcessRekap(false)
                .responCode(rc)
                .reversalDate(reversalDate)
                .build()
            );
        }

        return rc;
    }

    private String doMhsProcess(
        String trxSeqNumber,
        LocalDateTime reversalDate,
        String accountId
    ) {
        String rc = null;
        List<PaymentDetailOcsProjection> paymentDetailTrxList =
            paymentDetailTrxRepository.findByTrxSeqNumber(trxSeqNumber);

        int jumlahRecordPayment = paymentDetailTrxList.size();
        List<PiutMhs> piutmhsList = piutMhsRepository.getListByStudentId(accountId);

        long piuntCount = piutmhsList.stream()
            .filter(p -> paymentDetailTrxList.contains(p.getId()))
            .count();

        if (jumlahRecordPayment != piuntCount) {
            rc = "59";
        }else {
            try {
                List<PiutMhs> recordsToUpdate = piutmhsList.stream()
                .filter(p -> paymentDetailTrxList.contains(p.getId()))
                .peek(p -> p.setDeleted(true))
                .collect(Collectors.toList());

                piutMhsRepository.saveAll(recordsToUpdate);

                rc = "00";

                reversalTrxRepository.save(
                    ReversalTrx.builder()
                    .trxSeqNumber(trxSeqNumber)
                    .reversalByProcessRekap(false)
                    .responCode(rc)
                    .reversalDate(reversalDate)
                    .build()
                );
            } catch (Exception e) {
                logger.info("Error While Processing Mhs Process");
                logger.info(e.getMessage());
                rc = "81";
            }
        }

        return rc;
    }
}
