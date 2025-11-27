package valid.uph.payment.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.StringReader;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import valid.uph.payment.config.RabbitConfig;
import valid.uph.payment.entity.LastPayment;
import valid.uph.payment.entity.PaymentBatchTrx;
import valid.uph.payment.entity.PaymentFailTrx;
import valid.uph.payment.entity.PaymentLog;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.entity.PsPaymentTbl;
import valid.uph.payment.entity.StudentTypeMaster;
import valid.uph.payment.entity.UPHAreaMaster;
import valid.uph.payment.mapper.UspPePmapper;
import valid.uph.payment.model.TempAwal;
import valid.uph.payment.model.VariableMatrixCaAreaProg;
import valid.uph.payment.model.dto.InquiryOcsUspPepOcsModif;
import valid.uph.payment.model.dto.TempAwalTrxType;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.Temp2;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.TempFinal;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifResponse;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPePrequestMessage;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPepTransaction;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.properties.PaymentServiceProperties;
import valid.uph.payment.repository.InquiryHeaderOcsRepository;
import valid.uph.payment.repository.LastPaymentRepository;
import valid.uph.payment.repository.MatrixAllowBatchRepository;
import valid.uph.payment.repository.MatrixCaAreaProgRepository;
import valid.uph.payment.repository.OpcsKuotaRepository;
import valid.uph.payment.repository.PaymentBatchRepository;
import valid.uph.payment.repository.PaymentFailTrxRepository;
import valid.uph.payment.repository.PaymentLogRepository;
import valid.uph.payment.repository.PaymentTrxRepository;
import valid.uph.payment.repository.StudentCAScreenStrukLayoutRepository;
import valid.uph.payment.repository.StudentTypeMasterRepository;
import valid.uph.payment.repository.SysObjectActivityRepository;
import valid.uph.payment.repository.SysjobViewRepository;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;
import valid.uph.payment.repository.UPHAreaMasterRepository;

/**
 * Service implementation for UspPaymentEpaymentOcsModifService.
 */
@RequiredArgsConstructor
@Service
public class UspPaymentEpaymentOcsModifService {
    
    private final PaymentTrxRepository paymentTrxRepository;
    private final InquiryHeaderOcsRepository inquiryHeaderOcsRepository;
    private final MatrixAllowBatchRepository matrixAllowBatchRepository;
    private final OpcsKuotaRepository opcsKuotaRepository;
    private final MatrixCaAreaProgRepository matrixCAAreaProgRepository;
    private final UPHAreaMasterRepository uphAreaMasterRepository;
    private final StudentTypeMasterRepository studentTypeMasterRepository; 
    private final StudentCAScreenStrukLayoutRepository strukLayoutRepository;
    private final LastPaymentRepository lastPaymentRepository;
    private final PaymentLogRepository paymentLogRepository;
    private final PaymentBatchRepository paymentBatchRepository;
    private final SysjobViewRepository sysjobViewRepository;
    private final SysObjectActivityRepository sysObjectActivityRepository;
    private final PaymentFailTrxRepository paymentFailTrxRepository;
    private final RabbitTemplate rabbitTemplate;
    private final UspReversalService uspReversalService;
    private final PaymentTempService paymentTempService;
    private final SystemParameterEpaymentRepository spepRepository;
    private final PaymentServiceProperties paymentServiceProperties;

    @Autowired
    private final UspPePmapper uspPePmapper;
    private static final Logger logger = LoggerFactory.getLogger(UspPaymentEpaymentOcsModifService.class);
    private final OpcServiceProperties opcServiceProperties;

    private static String INITIAL_RESULT_CODE = "";
    private static String JOB_NAME = "usp_job_payment_epayment_batch";
    private static String OPCS_BASE_URL;
    private static String WEB_SERVICE_START_EVENT_NAME = "Start Call WebServices";
    private static String WEB_SERVICE_FINISH_EVENT_NAME = "Finish Call WebServices";

    private final RestTemplate restTemplate;
    
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * main logic for processing epayment payment
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public synchronized UspPaymentEpaymentOcsModifResponse mainProcess(
        UspPePrequestMessage message
    ) {
        UspPaymentEpaymentOcsModifRequest request = uspPePmapper.toPaymentRequest(message);
        LocalDateTime startCallingWebService = LocalDateTime.now();
        LocalDateTime finishCallingWebService = null;
        LocalDateTime currenTime = null;
        String originalResponseCode = "";
        int reversalSudahDiJalankan = 0;
        List<TempAwal> tempAwal = new ArrayList<>();
        List<Temp2> temp2 = new ArrayList<>();
        List<TempFinal> tempFinal = new ArrayList<>();
        List<PsPaymentTbl> psPaymentTbls = new ArrayList<>();

        logger.info("================================================");
        logger.info("starting main process");

        OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        UspPaymentEpaymentOcsModifResponse response = 
            UspPaymentEpaymentOcsModifResponse.builder()
                .rc(INITIAL_RESULT_CODE)
                .build();
               
        Long batasTimeOutSyb = spepRepository.getBatasTimeoutSyb();
        LocalDateTime paymentIncomingTime = spepRepository
            .getIncoingPaymentDate(request);
        LocalDateTime trxDatetime = request.getTanggalBayar()
            .atTime(request.getWaktuBayar());

        originalResponseCode = "";
        reversalSudahDiJalankan = 0;

        LocalDateTime timeoutLimit = LocalDateTime.now()
            .minusMinutes(spepRepository.getBatasTimeoutSyb());
        
        logger.info("Getting Inquiry Data");
        InquiryOcsUspPepOcsModif inquiryOcsUspPepOcsModif =
            inquiryHeaderOcsRepository
                .findInquiryTransaction(request.getStudentId(), timeoutLimit);
        logger.info("Getting Inquiry Data: {}", inquiryOcsUspPepOcsModif);
        if (inquiryOcsUspPepOcsModif == null) {
            logger.info("Inquiry Data not found for student {} with timeout limit {}", request.getStudentId(), timeoutLimit);
            response.setRc("404");
            PaymentFailTrx entity = new PaymentFailTrx();

            entity.setTrxSeqNumber(request.getTrxSeqNumber());
            entity.setCaId(request.getCaId());
            entity.setChannelCode(request.getChannelCode());
            entity.setAreaCode(response.getAreaCode());

            LocalDateTime paymentDate = request.getTanggalBayar().atTime(request.getWaktuBayar());

            entity.setPaymentDate(paymentDate);
            entity.setStudentId(request.getStudentId());
            entity.setTrxAmount(request.getTrxAmount());
            entity.setThnAkd(response.getThnAkd());
            entity.setSemAkd(null);
            entity.setStudentTypeId(null);
            entity.setNoSlip(null);
            entity.setNoPeserta(null);
            entity.setIdMstPmb2(null);
            entity.setDisc(null);
            entity.setDenda(null);
            entity.setDueDate(null);
            entity.setFeeTrxProvider(null);
            entity.setFeeTrxCa(null);
            entity.setFeeBaseTotal(null);
            entity.setFeeTrxToStudent(null);
            entity.setIdMstPmb2Next(null);
            entity.setNewNim(null);
            entity.setResponCode(response.getRc());
            entity.setTrxTypeId(response.getTrxTypeId());

            paymentFailTrxRepository.save(entity);
            return response;
        }
        logger.info("Inquiry Id : "+inquiryOcsUspPepOcsModif.getInquiryId());
        if (
            inquiryOcsUspPepOcsModif.getInquiryId() != null
            && inquiryOcsUspPepOcsModif.getTrxAmount() != null
            && inquiryOcsUspPepOcsModif.getTrxAmount().compareTo(BigDecimal.ZERO) > 0
        ) {

            tempAwal = paymentTempService.getTempAwal(
                TempAwal.builder()
                    .studentId(request.getStudentId())
                    .emplid(inquiryOcsUspPepOcsModif.getEmplId())
                    .campusId(inquiryOcsUspPepOcsModif.getCampusId())
                    .nama(inquiryOcsUspPepOcsModif.getNama())
                    .jenjang(inquiryOcsUspPepOcsModif.getJenjang())
                    .thnMasuk(inquiryOcsUspPepOcsModif.getThnMasuk())
                    .piutangSem(inquiryOcsUspPepOcsModif.getPiutangSem())
                    .piutangThn(inquiryOcsUspPepOcsModif.getPiutangThn())
                    .saldoPiutang(inquiryOcsUspPepOcsModif.getTrxAmount())
                    .thnAkd(inquiryOcsUspPepOcsModif.getThnAkd())
                    .semAkd(inquiryOcsUspPepOcsModif.getSemAkd())
                    .institution(inquiryOcsUspPepOcsModif.getInstitution())
                    .build(),
                inquiryOcsUspPepOcsModif.getInquiryId()
            );
                
        } else if  (inquiryOcsUspPepOcsModif.getInquiryId() != null) {
            response.setRc("81");
        } else {
            response.setRc("55");
        } 
        
        Integer allowBatch = matrixAllowBatchRepository
            .getAllowBatch(request.getCaId(), request.getChannelCode());

        if (
            inquiryOcsUspPepOcsModif.getFlagUpdateKuota() == 1
            && !opcsKuotaRepository
                .existsKuotaForAcadProg(inquiryOcsUspPepOcsModif.getAcadProg())
        ) {
            response.setRc("55");                
        }
        
        temp2 = paymentTempService.getTemp2(tempAwal);

        VariableMatrixCaAreaProg variableMatrixCaAreaProg = 
            matrixCAAreaProgRepository.getVariablesFromMatrixCaAreaProg(
                request.getCaId(), 
                inquiryOcsUspPepOcsModif.getAcadProg(), 
                inquiryOcsUspPepOcsModif.getInstitution()
            );

        response.setAreaName(variableMatrixCaAreaProg.getAreaName());

        String url = String
            .format("%s/opcs/sysadm/epayinqry/business-unit?studentId=%s&emplid=%s", 
            OPCS_BASE_URL, 
            request.getStudentId(), 
            inquiryOcsUspPepOcsModif.getEmplId()
        );

        ResponseEntity<String> responseEntity = null;

        try {
            responseEntity =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });
        } catch(Exception e) {
            response.setRc("404");
            PaymentFailTrx entity = new PaymentFailTrx();

            entity.setTrxSeqNumber(request.getTrxSeqNumber());
            entity.setCaId(request.getCaId());
            entity.setChannelCode(request.getChannelCode());
            entity.setAreaCode(response.getAreaCode());

            LocalDateTime paymentDate = request.getTanggalBayar().atTime(request.getWaktuBayar());

            entity.setPaymentDate(paymentDate);
            entity.setStudentId(request.getStudentId());
            entity.setTrxAmount(request.getTrxAmount());
            entity.setThnAkd(response.getThnAkd());
            entity.setSemAkd(null);
            entity.setStudentTypeId(null);
            entity.setNoSlip(null);
            entity.setNoPeserta(null);
            entity.setIdMstPmb2(null);
            entity.setDisc(null);
            entity.setDenda(null);
            entity.setDueDate(null);
            entity.setFeeTrxProvider(null);
            entity.setFeeTrxCa(null);
            entity.setFeeBaseTotal(null);
            entity.setFeeTrxToStudent(null);
            entity.setIdMstPmb2Next(null);
            entity.setNewNim(null);
            entity.setResponCode(response.getRc());
            entity.setTrxTypeId(response.getTrxTypeId());

            paymentFailTrxRepository.save(entity);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inquiry business unit not found for student ID: " + request.getStudentId());
        }
        
        String businessUnit = responseEntity.getBody();

        UPHAreaMaster uphAreaMaster = 
            uphAreaMasterRepository.findByInstitution(businessUnit).get(0);
        
        if (uphAreaMaster.getAreaCode() == null)
            response.setRc("26");

        TempAwalTrxType tempAwalTrxType = paymentTempService.getTempAwalTrxTypeFromList(tempAwal);
        StudentTypeMaster studentTypeMaster = null;
        String studentTypeMasterId = "";
        logger.info("before studentTypeMaster process: {}", LocalDateTime.now());
        if (
            tempAwalTrxType.getTrxTypeId() != null &&
            (
                tempAwalTrxType.getTrxTypeId().equals("700") ||
                tempAwalTrxType.getTrxTypeId().equals("600")
            )
        ) {
            studentTypeMaster = studentTypeMasterRepository
                .findStudentTypeMasterForMahasiswa(
                    inquiryOcsUspPepOcsModif.getThnAkd(),
                    inquiryOcsUspPepOcsModif.getThnMasuk()
                );

            if (studentTypeMaster == null || studentTypeMaster.getStudentTypeId() == null) {
                studentTypeMasterId = "20";
            }
        } else {
            studentTypeMaster = studentTypeMasterRepository
                .findStudentTypeMasterForCama();

            if (studentTypeMaster == null || studentTypeMaster.getStudentTypeId() == null) {
                studentTypeMasterId = "10";
            }
        }

        // KEEP ORIGINAL LOGIC, but replace entity instead of mutating its ID
        if ("200".equals(variableMatrixCaAreaProg.getAreaCode())) {
            int tahunMasuk = Integer.parseInt(inquiryOcsUspPepOcsModif.getThnMasuk());

            if (tahunMasuk > 2017) {
                studentTypeMasterId = "65";
            } else if (tahunMasuk < 2017) {
                studentTypeMasterId = "20";
            }
        }

        if (studentTypeMaster != null) {
            studentTypeMasterId = studentTypeMaster.getStudentTypeId();
        }
        logger.info("after studentTypeMaster process: {}", LocalDateTime.now());
            
        int strukLayoutId = strukLayoutRepository
            .findByCaIdAndAreaCode(
                studentTypeMasterId,
                request.getCaId(), 
                variableMatrixCaAreaProg.getAreaCode()
            );
        
        BigDecimal totalDenda = BigDecimal.ZERO;
        BigDecimal totalPiutang = inquiryOcsUspPepOcsModif.getTrxAmount();
        BigDecimal trxAmountHasilPerhitungan = BigDecimal.ZERO;
        String hasilWeb = "";
        
        if (
            !checkTrxAmountWithCaFee(
                totalPiutang, 
                totalDenda, 
                BigDecimal.ZERO, 
                BigDecimal.ZERO,
                response.getRc(), 
                request.getTrxAmount()
            )
        ) {
            if (
                totalPiutang.add(totalDenda).compareTo(BigDecimal.ZERO) <= 0 
                || totalPiutang.compareTo(BigDecimal.ZERO) <= 0
            ) 
                response.setRc("54");

            if (totalPiutang != request.getTrxAmount())
                response.setRc("59");
            else 
                response.setRc("55");

        } else {
            /*
             * Manipulate
             * Uncomment
            */
            // if (
            //     request.getTrxAmount() != trxAmountHasilPerhitungan 
            //     || request.getTrxAmount() == null
            // ) {
            //     response.setRc("59");
            // } else {
            //     currenTime = LocalDateTime.now();
            //     if (!validateSybTimeout(paymentIncomingTime, currenTime, batasTimeOutSyb)) {
            //         hasilWeb = "81";
            //         response.setRc(hasilWeb);
            //     }
            // }

            String emplidParse = getEmplidParse(
                request.getStudentId(), 
                inquiryOcsUspPepOcsModif.getEmplId(),
                inquiryOcsUspPepOcsModif.getCampusId()
            );
            
            if (response.getRc().equals("")) {
                PsPaymentTbl firstPayment = null;
                UspPepTransaction transactionResponse = null;
                if (
                    request.getPemanggil() == null 
                    || !request.getPemanggil().equals("Test")
                ) {
                    if (emplidParse != null) {
                        
                        if (allowBatch != null && allowBatch !=1) {
                            logger.info("allowbatch is not null");
                            int ctr = 0;
                            
                            while(ctr < 100) {
                                currenTime = LocalDateTime.now();
                                if (!validateSybTimeout(paymentIncomingTime, currenTime, batasTimeOutSyb)) {
                                    response.setRc("77");
                                    hasilWeb = "77";
                                }
                                ctr++;

                                LastPayment lastPayment = lastPaymentRepository.getLatestPayment();
                                int fillterForDelay = getFilterForDelay(paymentIncomingTime);
                                
                                // do transaction
                                if (fillterForDelay == 0) {
                                    logger.info("Do transaction now");
                                    transactionResponse = 
                                        doTransactionNow(
                                            lastPayment, 
                                            startCallingWebService,
                                            paymentIncomingTime,
                                            batasTimeOutSyb,
                                            trxDatetime,
                                            emplidParse,
                                            inquiryOcsUspPepOcsModif,
                                            variableMatrixCaAreaProg,
                                            request,
                                            response,
                                            message
                                        );
                                    
                                    if (transactionResponse.getHasilWeb().equals("continue"))
                                        continue;
                                    
                                    hasilWeb = transactionResponse.getHasilWeb();
                                    finishCallingWebService = transactionResponse.getFinishCallingWebService();
                                } else {
                                    logger.info("do transaction validate");
                                    transactionResponse = 
                                        doTransactionValidate(
                                            lastPayment, 
                                            startCallingWebService,
                                            paymentIncomingTime,
                                            batasTimeOutSyb,
                                            trxDatetime,
                                            emplidParse,
                                            inquiryOcsUspPepOcsModif,
                                            variableMatrixCaAreaProg,
                                            request,
                                            response,
                                            message
                                        );   

                                    if (transactionResponse.getHasilWeb().equals("continue"))
                                        continue;
                                    
                                    hasilWeb = transactionResponse.getHasilWeb();
                                    finishCallingWebService = transactionResponse.getFinishCallingWebService();
                                }
                            }
                        } else {
                            originalResponseCode = "11";

                            paymentBatchRepository.save(
                                PaymentBatchTrx.builder()
                                    .trxSeqNumber(request.getTrxSeqNumber())
                                    .emplId(emplidParse)
                                    .trxAmount(inquiryOcsUspPepOcsModif.getTrxAmount())
                                    .sofiCode(variableMatrixCaAreaProg.getSofiCode())
                                    .paymentDate(trxDatetime)
                                    .originalResponCode(originalResponseCode)
                                    .lastAction(null)
                                    .lastPaymentBatchProcessLogId(null)
                                    .lastResponCode(null)
                                    .numberRetryPosting(0)
                                    .build()
                            );

                            LocalDateTime maxEventTime = null;
                            LocalDateTime lastStartExec = null;
                            
                            LastPayment lastPayment = null;

                            if (sysjobViewRepository.checkExistPaymentBatch(JOB_NAME) == null) {
                                maxEventTime = paymentBatchRepository.getMaxEventTime();
                                lastStartExec = sysObjectActivityRepository.getLatestJobExecutionDate(JOB_NAME);
                                lastPayment = lastPaymentRepository.getLatestPayment();
                                
                                currenTime = LocalDateTime.now();
                                logger.info("before sysobject repo check");
                                logger.info(!validateSybTimeout(lastStartExec, currenTime,  60) + "");
                                logger.info(!validateSybTimeout(maxEventTime, currenTime,  60) + "");
                                logger.info(!validateSybTimeout(lastPayment.getLastPaymentDate(), currenTime,  60) + "");
                                if (
                                    sysObjectActivityRepository.checkExistPaymentBatch(JOB_NAME) == 0
                                    && !validateSybTimeout(lastStartExec, currenTime,  60)
                                    && !validateSybTimeout(maxEventTime, currenTime, 60)
                                    //&& !validateSybTimeout(lastPayment.getLastPaymentDate(), currenTime, 60)
                                ) {
                                    logger.info("doing transaction validate");
                                    transactionResponse = 
                                        doTransactionValidate(
                                            lastPayment, 
                                            startCallingWebService,
                                            paymentIncomingTime,
                                            batasTimeOutSyb,
                                            trxDatetime,
                                            emplidParse,
                                            inquiryOcsUspPepOcsModif,
                                            variableMatrixCaAreaProg,
                                            request,
                                            response,
                                            message
                                        );
                                    
                                    hasilWeb = transactionResponse.getHasilWeb();
                                    finishCallingWebService = transactionResponse.getFinishCallingWebService();
                                }
                            }

                            hasilWeb = "00";
                            psPaymentTbls.clear();
                            psPaymentTbls =  getPaymentTblWithOpcsData(request);

                            firstPayment = paymentTempService.getPaymentByRef(psPaymentTbls, request.getTrxSeqNumber());
                        }
                    }
                } else if (request.getPemanggil().equals("Test")) {
                    emplidParse = getEmplidParse(
                        request.getStudentId(), 
                        inquiryOcsUspPepOcsModif.getEmplId(),
                        inquiryOcsUspPepOcsModif.getCampusId()
                    );

                    hasilWeb = "00";
                }

                currenTime = LocalDateTime.now();
                finishCallingWebService = transactionResponse.getFinishCallingWebService();
                logger.info("start calling web service  : " + startCallingWebService);
                logger.info("finish calling web service : " + finishCallingWebService);
                if (
                    hasilWeb.equals("00") 
                    && !validateSybTimeout(
                        startCallingWebService,
                        finishCallingWebService,
                            batasTimeOutSyb
                    )
                    && allowBatch != null
                    && allowBatch != 1
                    && (
                        request.getPemanggil() == null 
                        || !request.getPemanggil().equals("Test")
                    )
                ) {
                    psPaymentTbls.clear();

                    url = String.format(
                        "%s/opcs/sysadm/payment/%s",
                        OPCS_BASE_URL,
                        request.getTrxSeqNumber()
                    );
                    ResponseEntity<List<PsPaymentTbl>> responseEntityList =
                        restTemplate.exchange(url, HttpMethod.GET, null,
                            new ParameterizedTypeReference<>() {
                        });

                        psPaymentTbls = responseEntityList.getBody();
                        firstPayment = paymentTempService.getPaymentByRef(psPaymentTbls, request.getTrxSeqNumber());

                    if (
                        firstPayment.getPaymentAmt() == inquiryOcsUspPepOcsModif.getTrxAmount()
                        && getDeltaSybTimeout(
                            startCallingWebService,
                            finishCallingWebService
                        ) - batasTimeOutSyb < 3l
                    ) {
                        hasilWeb = "00";
                        response.setRc("00");
                    } else {
                        hasilWeb = "78";
                        response.setRc("78");
                    }
                }

                response.setRc(hasilWeb);
            
                lastProcess(
                    hasilWeb,
                    emplidParse,
                    inquiryOcsUspPepOcsModif.getEmplId(),
                    request,
                    response,
                    inquiryOcsUspPepOcsModif,
                    trxDatetime,
                    variableMatrixCaAreaProg,
                    studentTypeMasterId,
                    totalDenda,
                    tempAwalTrxType,
                    inquiryOcsUspPepOcsModif,
                    psPaymentTbls
                );
            }
        }

        if (
            response.getRc().equals("00") 
            || originalResponseCode.equals("11")
        ) {
            tempFinal = paymentTempService.createTempFinal(temp2, strukLayoutId);

            for (int i=0; i<tempFinal.size(); i++) {
                logger.info(tempFinal.get(i).getDescRow() + " " + tempFinal.get(i).getTrx());

                if(i == 0) {
                    response.setKetItemRow1(tempFinal.get(i).getDescRow());
                    response.setItemRow1(tempFinal.get(i).getTrx());
                }
                
                if(i == 1) {
                    response.setKetItemRow2(tempFinal.get(i).getDescRow());
                    response.setItemRow2(tempFinal.get(i).getTrx());
                }

                if(i == 2) {
                    response.setKetItemRow3(tempFinal.get(i).getDescRow());
                    response.setItemRow3(tempFinal.get(i).getTrx());

                }

                if(i == 3) {
                    response.setKetItemRow4(tempFinal.get(i).getDescRow());
                    response.setItemRow4(tempFinal.get(i).getTrx());
                }

                if(i == 4) {
                    response.setKetItemRow5(tempFinal.get(i).getDescRow());
                    response.setItemRow5(tempFinal.get(i).getTrx());
                }
            }
        }

        if (
            (
                response.getRc().equals("77") 
                || response.getRc().equals("78")
            )
            && reversalSudahDiJalankan == 0 && originalResponseCode.equals("11")    
        ) {
            psPaymentTbls.clear();
            psPaymentTbls = getPaymentTblWithOpcsData(request);
            
            String emplidParse = getEmplidParse(
                request.getStudentId(), 
                inquiryOcsUspPepOcsModif.getEmplId(),
                inquiryOcsUspPepOcsModif.getCampusId()
            );
            doReversal(
                emplidParse,
                inquiryOcsUspPepOcsModif.getTrxAmount(),
                variableMatrixCaAreaProg.getSofiCode(),
                request.getTrxSeqNumber(),
                trxDatetime
            );
            reversalSudahDiJalankan = 1;
        }

        response.setTrxTypeId(tempAwalTrxType.getTrxTypeId());
        response.setThnAkd(tempAwalTrxType.getThnAkd());
        response.setSemAkd(tempAwalTrxType.getSemAkd());
        response.setDueDate(tempAwalTrxType.getDueDate());
        response.setAreaCode(variableMatrixCaAreaProg.getAreaCode());
        response.setAreaName(variableMatrixCaAreaProg.getAreaName());
        response.setEmplId(inquiryOcsUspPepOcsModif.getEmplId());

        logger.info("==============================================");
        logger.info("Temp calcualtion Trx Type Id: {}", tempAwalTrxType.getTrxTypeId());
        logger.info("Response emplid: {}", response.getEmplId());
        logger.info("Finishing Main Process");

        updatePaymemtBatchTrx(response, message);

        if (!response.getRc().equals("00") && !request.getPemanggil().equals("Test")) {
            PaymentFailTrx entity = new PaymentFailTrx();

            entity.setTrxSeqNumber(request.getTrxSeqNumber());
            entity.setCaId(request.getCaId());
            entity.setChannelCode(request.getChannelCode());
            entity.setAreaCode(response.getAreaCode());

            LocalDateTime paymentDate = request.getTanggalBayar().atTime(request.getWaktuBayar());

            entity.setPaymentDate(paymentDate);
            entity.setStudentId(request.getStudentId());
            entity.setTrxAmount(request.getTrxAmount());
            entity.setThnAkd(response.getThnAkd());
            entity.setSemAkd(Long.parseLong(response.getSemAkd()));
            entity.setStudentTypeId(Long.parseLong(studentTypeMasterId));
            entity.setNoSlip("OCS");
            entity.setNoPeserta(null);
            entity.setIdMstPmb2(null);
            entity.setDisc(null);
            entity.setDenda(null);
            entity.setDueDate(response.getDueDate());
            entity.setFeeTrxProvider(null);
            entity.setFeeTrxCa(null);
            entity.setFeeBaseTotal(null);
            entity.setFeeTrxToStudent(null);
            entity.setIdMstPmb2Next(null);
            entity.setNewNim(null);
            entity.setResponCode(response.getRc());
            entity.setTrxTypeId(response.getTrxTypeId());

            paymentFailTrxRepository.save(entity);
            
        }

        return response;
    }

    private boolean checkTrxAmountWithCaFee(
        BigDecimal totalPiutang,
        BigDecimal totalDenda,
        BigDecimal minTrxAmount,
        BigDecimal maxTrxAmount,
        String resultCode,
        BigDecimal trxAmount
    ) {
        BigDecimal total = totalPiutang.add(totalDenda);
        return (total.compareTo(minTrxAmount) < 0) 
            || (total.compareTo(maxTrxAmount) > 0) 
            || (resultCode.equals("55"))
            || (total.compareTo(BigDecimal.ZERO) <= 0) 
            || (totalPiutang.compareTo(trxAmount) != 0);
    }

    private boolean validateSybTimeout(LocalDateTime start, LocalDateTime finish, long timeout) {
        return Duration.between(start, finish).getSeconds() < timeout;
    }

    private long getDeltaSybTimeout(LocalDateTime start, LocalDateTime finish) {
        return Duration.between(start, finish).getSeconds();
    }

    private String getEmplidParse(String studentId, String emplid, String campusId) {
        if (
            emplid == null 
            || (
                !emplid.equals(studentId) 
                && !studentId.equals(campusId)
            )
        ) 
            return null;
        return emplid;
    }

    private int getFilterForDelay(LocalDateTime lastPaymentDateTime) {
        if (
            Duration.between(lastPaymentDateTime, LocalDateTime.now()).getSeconds()/86400 > 1
            || Duration.between(lastPaymentDateTime, LocalDateTime.now()).getSeconds()/3600 > 1
            || Duration.between(lastPaymentDateTime, LocalDateTime.now()).getSeconds()/60 > 1
            || Duration.between(lastPaymentDateTime, LocalDateTime.now()).getSeconds() > 30
        ) return 0;
        return 1;
    }

    private List<PsPaymentTbl> getPaymentTblWithOpcsData(
        UspPaymentEpaymentOcsModifRequest request
    ) {
        String url = String.format("%s/opcs/sysadm/payment/trxSeqNum/%s", OPCS_BASE_URL, request.getTrxSeqNumber());
        logger.info("============================================");
        logger.info("paymentTbl Url : " + url);
        ResponseEntity<List<PsPaymentTbl>> responseEntityList =
            restTemplate.exchange(url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
            });
        return responseEntityList.getBody();
    }
    
    private UspPepTransaction doTransactionNow(
        LastPayment lastPayment, 
        LocalDateTime startCallingWebService, 
        LocalDateTime paymentIncomingTime,
        long batasTimeOutSyb,
        LocalDateTime trxDatetime,
        String emplidParse,
        InquiryOcsUspPepOcsModif inquiryOcsUspPepOcsModif,
        VariableMatrixCaAreaProg variableMatrixCaAreaProg,
        UspPaymentEpaymentOcsModifRequest reqeust,
        UspPaymentEpaymentOcsModifResponse response,
        UspPePrequestMessage message
    ) {
        UspPepTransaction uspPepTransaction = new UspPepTransaction();

        try {
            lastPaymentRepository.updateDateBySeqNum(lastPayment);
        } catch (Exception e) {
            try {
                throw new TimeoutException("SYB Timeout");
            } catch (Exception x) {
                uspPepTransaction.setHasilWeb("continue");
                return uspPepTransaction;
            }
        }

        paymentLogRepository.save(
            PaymentLog.builder()
                .trxSeqNumber(lastPayment.getLastTrxSeqNumber())
                .eventName(WEB_SERVICE_START_EVENT_NAME)
                .timeEvent(startCallingWebService)
                .build()
        );

        // if (!validateSybTimeout(paymentIncomingTime, LocalDateTime.now(), batasTimeOutSyb)) {
        //     response.setRc("77");
        //     logger.info("payent incoming time :" + paymentIncomingTime);
        //     logger.info("current local time :" + LocalDateTime.now());
        //     logger.info("TIME OUT");
        //     try {
        //         throw new TimeoutException("SYB Timeout");
        //     } catch (Exception e) {
        //         uspPepTransaction.setHasilWeb("77");
        //         return uspPepTransaction;
        //     }
        // } 

        try {
            String url = paymentServiceProperties.getPaymentEndpoint();
            logger.info("wsdl url : " + url);
            String soapRequestBody = """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:u="http://xmlns.oracle.com/Enterprise/Tools/schemas/U_PAYMENT_PK.U_PAYMENT_REQ.V1">
                    <soapenv:Header>
                        <wsse:Security soap:mustUnderstand="1" xmlns:soap="http://schemas.xmlsoap.org/wsdl/soap/" xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd">
                        <wsse:UsernameToken wsu:Id="UsernameToken-1" xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
                            <wsse:Username>PS</wsse:Username>
                            <wsse:Password Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">p3nt4c0m</wsse:Password>
                        </wsse:UsernameToken>
                        </wsse:Security>
                    </soapenv:Header>
                    <soapenv:Body>
                        <u:U_PAYMENT_REQ>
                            <u:EMPLID>%s</u:EMPLID>
                            <u:PAYMENT_DATE>%s</u:PAYMENT_DATE>
                            <u:ca_id>%s</u:ca_id>
                            <u:REF1_DESCR>%s</u:REF1_DESCR>
                            <u:AMOUNT>%s</u:AMOUNT>
                        </u:U_PAYMENT_REQ>
                    </soapenv:Body>
                </soapenv:Envelope>""";
            
            soapRequestBody = soapRequestBody.format(soapRequestBody, 
                inquiryOcsUspPepOcsModif.getEmplId(),
                trxDatetime.toLocalDate().format(DateTimeFormatter.ISO_DATE),
                variableMatrixCaAreaProg.getSofiCode(),
                reqeust.getTrxSeqNumber(),
                inquiryOcsUspPepOcsModif.getTrxAmount().toBigInteger()
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("text/xml; charset=UTF-8"));
            headers.set("SOAPAction", "U_EPAYMENT_WS_POST.v1");
            logger.info(soapRequestBody);

            HttpEntity<String> request = new HttpEntity<>(soapRequestBody, headers);
            ResponseEntity<String> wsdlResponse = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

            String hasilWeb = getHasilWebFromXml(wsdlResponse.getBody());
 
            uspPepTransaction.setHasilWeb(hasilWeb);
        } catch (Exception e) {
            logger.info(e.getMessage());
            uspPepTransaction.setHasilWeb("ER");
            message.setRetryCount(message.getRetryCount() + 1);
            addPaymentQueue(message);
        }

        if (uspPepTransaction.getHasilWeb().equals("00")) {
            uspPepTransaction.setFinishCallingWebService(LocalDateTime.now());
            paymentLogRepository.save(
                PaymentLog.builder()
                    .trxSeqNumber(lastPayment.getLastTrxSeqNumber())
                    .eventName(WEB_SERVICE_FINISH_EVENT_NAME)
                    .timeEvent(uspPepTransaction.getFinishCallingWebService())
                    .build()
            );
        } else {
            try {
                throw new TimeoutException("SYB Timeout");
            } catch (Exception e) {
                logger.info(e.getMessage());
                uspPepTransaction.setHasilWeb("continue");
                return uspPepTransaction;
            }
        }
        uspPepTransaction.setFinishCallingWebService(LocalDateTime.now());
        return uspPepTransaction;
    }

    private UspPepTransaction doTransactionValidate(
        LastPayment lastPayment, 
        LocalDateTime startCallingWebService, 
        LocalDateTime paymentIncomingTime,
        long batasTimeOutSyb,
        LocalDateTime trxDatetime,
        String emplidParse,
        InquiryOcsUspPepOcsModif inquiryOcsUspPepOcsModif,
        VariableMatrixCaAreaProg variableMatrixCaAreaProg,
        UspPaymentEpaymentOcsModifRequest request,
        UspPaymentEpaymentOcsModifResponse response,
        UspPePrequestMessage message
    ) {
        UspPepTransaction uspPepTransaction = new UspPepTransaction();
        logger.info("Reached & Processing do transaction validate");
        logger.info("Last payment date : " + lastPayment.getLastPaymentDate());
        // if (validateSybTimeout(lastPayment.getLastPaymentDate(), LocalDateTime.now(), 1000)) {
        //     try {
        //         throw new TimeoutException("Almost SYB Timeout");
        //     } catch (Exception e) {
        //         logger.info(e);
        //         uspPepTransaction.setHasilWeb("continue");
        //         return uspPepTransaction;
        //     }
        // }

        try {
            logger.info("doing transaction from validate");
            uspPepTransaction =  doTransactionNow(
                lastPayment, 
                startCallingWebService, 
                paymentIncomingTime, 
                batasTimeOutSyb, 
                trxDatetime, 
                emplidParse, 
                inquiryOcsUspPepOcsModif, 
                variableMatrixCaAreaProg, 
                request,
                response,
                message
            );
        } catch (Exception e) {
            logger.info(e.getMessage());
            uspPepTransaction.setHasilWeb("continue");
            return uspPepTransaction;
        }
        // if (lastPaymentRepository.getLatestPayment().getLastTrxSeqNumber().equals(lastPayment.getLastTrxSeqNumber())) {
        //     logger.info("doing transaction from validate");
        //     uspPepTransaction =  doTransactionNow(
        //         lastPayment, 
        //         startCallingWebService, 
        //         paymentIncomingTime, 
        //         batasTimeOutSyb, 
        //         trxDatetime, 
        //         emplidParse, 
        //         inquiryOcsUspPepOcsModif, 
        //         variableMatrixCaAreaProg, 
        //         request,
        //         response,
        //         message
        //     );
        // }else {
        //     try {
        //         throw new TimeoutException("Rollback");
        //     } catch (Exception e) {
        //         logger.info(e);
        //         uspPepTransaction.setHasilWeb("continue");
        //         return uspPepTransaction;
        //     }
        // }
        return uspPepTransaction;
    }

    private void lastProcess(
        String hasilWeb,
        String emplidParse,
        String emplid,
        UspPaymentEpaymentOcsModifRequest request,
        UspPaymentEpaymentOcsModifResponse response,
        InquiryOcsUspPepOcsModif inquiry,
        LocalDateTime trxDatetime,
        VariableMatrixCaAreaProg variableMatrixCaAreaProg,
        String studentTypeMasterId,
        BigDecimal totalDenda,
        TempAwalTrxType tempAwalTrxType,
        InquiryOcsUspPepOcsModif inquiryOcsUspPepOcsModif,
        List<PsPaymentTbl> psPaymentTbls
    ) {
        int reversalSudahDiJalankan;

        String emplids = request.getStudentId();

        if (emplidParse != null)
            emplids = emplidParse;

        if (inquiry.getEmplId() != null)
            emplids = inquiry.getEmplId();

        try {
            if (hasilWeb.equals("00")) {
                response.setRc("00");
            
                paymentTrxRepository.save(
                    PaymentTrx.builder()
                        .trxSeqNumber(request.getTrxSeqNumber())
                        .caId(request.getCaId())
                        .channelCode(request.getChannelCode())
                        .areaCode(variableMatrixCaAreaProg.getAreaCode())
                        .paymentDate(trxDatetime)
                        .thnAkd(inquiry.getThnAkd())
                        .semAkd(inquiry.getSemAkd())
                        .studentId(request.getStudentId())
                        .trxAmount(inquiry.getTrxAmount())
                        .studentTypeId(Long.parseLong(studentTypeMasterId))
                        .noSlip("OCS")
                        .noPeserta(null)
                        .idMstPmb2(null)
                        .disc(null)
                        .denda(totalDenda)
                        .dueDate(tempAwalTrxType.getDueDate())
                        .feeTrxProvider(null)
                        .feeTrxCA(null)
                        .feeBaseTotal(null)
                        .feeTrxToStudent(null)
                        .idMstPmb2(null)
                        .newNim(null)
                        .responCode(response.getRc())
                        .trxTypeId("OCS")
                        .emplid(emplids)
                        .inquiryId(inquiry.getInquiryId())
                        .build()
                );

                if (
                    inquiry.getFlagUpdateKuota() == 1
                    && opcsKuotaRepository.existsKuotaForAcadProg(inquiry.getAcadProg())
                ) 
                    opcsKuotaRepository.updateKuotaByAcadProg(inquiry.getAcadProg());
            } else {
                PaymentFailTrx paymentFailTrx = paymentFailTrxRepository
                    .checkFailedPayment(request.getTrxSeqNumber());
                if (paymentFailTrx == null)
                    paymentFailTrxRepository.save(
                        PaymentFailTrx.builder()
                        .trxSeqNumber(request.getTrxSeqNumber())
                        .caId(request.getCaId())
                        .channelCode(request.getChannelCode())
                        .areaCode(variableMatrixCaAreaProg.getAreaCode())
                        .paymentDate(trxDatetime)
                        .thnAkd(inquiry.getThnAkd())
                        .semAkd(inquiry.getSemAkd())
                        .studentId(request.getStudentId())
                        .trxAmount(inquiry.getTrxAmount())
                        .studentTypeId(Long.parseLong(studentTypeMasterId))
                        .noSlip("OCS")
                        .noPeserta(null)
                        .idMstPmb2(null)
                        .disc(null)
                        .denda(totalDenda)
                        .dueDate(tempAwalTrxType.getDueDate())
                        .feeTrxProvider(null)
                        .feeTrxCa(null)
                        .feeBaseTotal(null)
                        .feeTrxToStudent(null)
                        .idMstPmb2(null)
                        .newNim(null)
                        .responCode(response.getRc())
                        .trxTypeId("OCS")
                        .emplid(emplids)
                        .inquiryId(inquiry.getInquiryId())
                        .build()
                    );

                psPaymentTbls.clear();
                psPaymentTbls = getPaymentTblWithOpcsData(request);

                PsPaymentTbl payment =  paymentTempService.getPaymentByRef(psPaymentTbls,request.getTrxSeqNumber());

                if (payment != null) {
                    reversalSudahDiJalankan = 0;
                    doReversal(
                        emplidParse,
                        inquiryOcsUspPepOcsModif.getTrxAmount(),
                        variableMatrixCaAreaProg.getSofiCode(),
                        request.getTrxSeqNumber(),
                        trxDatetime
                    );

                    reversalSudahDiJalankan = 1;
                }
            }
        } catch (Exception e) {
            if (!hasilWeb.equals(""))
            try {
                throw new IllegalArgumentException();
            } catch (Exception y) {
            }

            response.setRc("99");

            paymentFailTrxRepository.save(
                PaymentFailTrx.builder()
                .trxSeqNumber(request.getTrxSeqNumber())
                .caId(request.getCaId())
                .channelCode(request.getChannelCode())
                .areaCode(variableMatrixCaAreaProg.getAreaCode())
                .paymentDate(trxDatetime)
                .thnAkd(inquiry.getThnAkd())
                .semAkd(inquiry.getSemAkd())
                .studentId(request.getStudentId())
                .trxAmount(inquiry.getTrxAmount())
                .studentTypeId(Long.parseLong(studentTypeMasterId))
                .noSlip("OCS")
                .noPeserta(null)
                .idMstPmb2(null)
                .disc(null)
                .denda(totalDenda)
                .dueDate(tempAwalTrxType.getDueDate())
                .feeTrxProvider(null)
                .feeTrxCa(null)
                .feeBaseTotal(null)
                .feeTrxToStudent(null)
                .idMstPmb2(null)
                .newNim(null)
                .responCode(response.getRc())
                .trxTypeId("OCS")
                .emplid(emplids)
                .inquiryId(inquiry.getInquiryId())
                .build()
            );

            if (hasilWeb.equals("00") && request.getPemanggil().equals("Test")) {
                doReversal(
                    emplidParse,
                    inquiryOcsUspPepOcsModif.getTrxAmount(),
                    variableMatrixCaAreaProg.getSofiCode(),
                    request.getTrxSeqNumber(),
                    trxDatetime
                );
                reversalSudahDiJalankan = 1;
            }
        }
        
    }

    public UspPepTransaction doReversal(
        String emplidParse,
        BigDecimal trxAmount,
        String sofiCode,
        String seqNum,
        LocalDateTime trxDateTime
    ) {
        return uspReversalService.doReversal(emplidParse, trxAmount, sofiCode, seqNum, trxDateTime);
    }

    private String getHasilWebFromXml(String xml) {
        try {
            // disables unsecure xml parsing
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

            NodeList nodeList = doc.getElementsByTagName("RESPONSE_CD");
            if  (nodeList.getLength() > 0) {
                return nodeList.item(0).getTextContent();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public UspPaymentEpaymentOcsModifResponse addPaymentQueue(UspPaymentEpaymentOcsModifRequest request, String action){
        try {
            logger.info("Sending message to RabbitMQ...");
            UspPePrequestMessage messgae =  uspPePmapper.toPePrequestMessage(request);
            messgae.setAction(action);
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, messgae);
            logger.info("Message sent successfully: {}", request);
        } catch (Exception e) {
            logger.info("Failed to send message: {}", e);
            e.printStackTrace();

            return new UspPaymentEpaymentOcsModifResponse().builder()
                .emplId(request.getStudentId())
                .rc("33")
                .areaCode("")
                .build();
        }
        logger.info("Adding Payment To Queue");
        return new UspPaymentEpaymentOcsModifResponse().builder()
            .emplId(request.getStudentId())
            .rc("00")
            .areaCode("100")
            .build();
    }

    public void addPaymentQueue(UspPePrequestMessage message){
        try {
            logger.info("Re-Sending message to RabbitMQ...");
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, message);
            logger.info("Message sent successfully: " + message);
        } catch (Exception e) {
            System.err.println("Failed to send message: " + e.getMessage());
            e.printStackTrace();
        }
        logger.info("Adding Payment To Queue");
    }

    public void updatePaymemtBatchTrx(
        UspPaymentEpaymentOcsModifResponse response,
        UspPePrequestMessage messgae
    ) {
        paymentBatchRepository.updateLogBySeqnum(
            messgae.getTrxSeqNumber(), 
            messgae.getAction(), 
            response.getRc(), 
            messgae.getRetryCount()    
        );
    }

    public void insertFailedPayment(List<UspPePrequestMessage> requestMessages){
        String rc = "500";

        for(UspPePrequestMessage request: requestMessages) {
            PaymentFailTrx entity = new PaymentFailTrx();

            entity.setTrxSeqNumber(request.getTrxSeqNumber());
            entity.setCaId(request.getCaId());
            entity.setChannelCode(request.getChannelCode());
            entity.setAreaCode(null);

            LocalDateTime paymentDate = request.getTanggalBayar().atTime(request.getWaktuBayar());

            entity.setPaymentDate(paymentDate);
            entity.setStudentId(request.getStudentId());
            entity.setTrxAmount(request.getTrxAmount());
            entity.setThnAkd(null);
            entity.setSemAkd(null);
            entity.setStudentTypeId(null);
            entity.setNoSlip(null);
            entity.setNoPeserta(null);
            entity.setIdMstPmb2(null);
            entity.setDisc(null);
            entity.setDenda(null);
            entity.setDueDate(null);
            entity.setFeeTrxProvider(null);
            entity.setFeeTrxCa(null);
            entity.setFeeBaseTotal(null);
            entity.setFeeTrxToStudent(null);
            entity.setIdMstPmb2Next(null);
            entity.setNewNim(null);
            entity.setResponCode(rc);
            entity.setTrxTypeId(null);

            paymentFailTrxRepository.save(entity);
        }
        
    }
}
