package valid.uph.webapp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.microsoft.sqlserver.jdbc.SQLServerCallableStatement;
import com.microsoft.sqlserver.jdbc.SQLServerConnection;
import com.microsoft.sqlserver.jdbc.SQLServerDataTable;
import com.microsoft.sqlserver.jdbc.SQLServerException;
import valid.uph.webapp.model.BatchReconcileResult;
import valid.uph.webapp.model.ReconsileResult;
import valid.uph.webapp.model.dto.RecapSummaryBank;
import valid.uph.webapp.model.dto.ReconsileResultDto;
import valid.uph.webapp.model.dto.projection.BatchReconcileResultProjection;
import valid.uph.webapp.model.dto.projection.ReconcileFileDetail;
import valid.uph.webapp.model.dto.projection.ReconsileProjection;
import valid.uph.webapp.model.dto.projection.ReconsileResultProjection;
import valid.uph.webapp.model.record.RecapBankRecord;
import valid.uph.webapp.model.record.RecapSybRecord;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.ReconsileRequestDto;
import valid.uph.webapp.model.request.ReconsileResultsRequest;
import valid.uph.webapp.repository.BatchReconcileResultRepository;
import valid.uph.webapp.repository.ReconsileResultRepository;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.sql.DataSource;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReconciledService {

    private final DataSource dataSource;
    private final ReconsileResultRepository reconsileResultRepository;
    private final BatchReconcileResultRepository batchReconcileResultRepository;

    private static final String CAID_BCA = "000014";
    private static final String CAID_BCAVA = "0140012";
    private static final String CAID_MANDIRI = "0080059";
    private static final String CAID_NOBU = "000503";

    public List<ReconsileResultDto> uploadBankBcaRecap(MultipartFile[] sybFiles, MultipartFile[] bcaFiles, String method, LocalDate start, LocalDate end) {
        List<ReconsileProjection> validatedPayment = reconsileResultRepository.findValidatedPaymentByDateRange(start,end);
        List<RecapBankRecord> records = new ArrayList<>();
        
        for (MultipartFile file : bcaFiles) {
            String content = "";
            try {
                content = new String(file.getBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
            if(content.trim().equals("")) continue;

            RecapSummaryBank summary = parseBankBca(content);

            if(summary.getRecords().isEmpty()) continue;
            uploadBankBcaRecap(summary, file.getOriginalFilename(), method, start, end);

            records.addAll(summary.getRecords());
        }
        
        List<ReconsileResultDto> results = uploadSybRecap(sybFiles, start, end);
        results.addAll(getReconsileBankResults(records, validatedPayment));
        return removeBcaDuplicateRecord(new ArrayList<>(new LinkedHashSet<>(results)));
    }

    public List<ReconsileResultDto> uploadBankMadiriRecap(MultipartFile[] sybFiles, MultipartFile[] mandiriFiles, String method, LocalDate start, LocalDate end) {
        List<ReconsileProjection> validatedPayment = reconsileResultRepository.findValidatedPaymentByDateRange(start,end);
        List<RecapBankRecord> records = new ArrayList<>();
        
        for (MultipartFile file : mandiriFiles) {
            String content = "";
            try {
                content = new String(file.getBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
            if(content.trim().equals("")) continue;

            RecapSummaryBank summary = parseBankMandiri(content);

            if(summary.getRecords().isEmpty()) continue;
            uploadBankMandiriRecap(summary, file.getOriginalFilename(), method, start, end);
            
            records.addAll(summary.getRecords());
        }
        

        List<ReconsileResultDto> results = uploadSybRecap(sybFiles, start, end);
        results.addAll(getReconsileBankResults(records, validatedPayment));
        return removeBcaDuplicateRecord(new ArrayList<>(new LinkedHashSet<>(results)));
    }

    public List<ReconsileResultDto> uploadBankBcavaRecap(MultipartFile[] sybFiles, MultipartFile[] bcavaFiles, String method, LocalDate start, LocalDate end) {
        List<ReconsileProjection> validatedPayment = reconsileResultRepository.findValidatedPaymentByDateRange(start,end);
        List<RecapBankRecord> records = new ArrayList<>();

        for (MultipartFile file : bcavaFiles) {
            String content = "";
            try {
                content = new String(file.getBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
            if(content.trim().equals("")) continue;

            RecapSummaryBank summary = parseBankBcava(content);

            if(summary.getRecords().isEmpty()) continue;
            uploadBankBcavaRecap(summary, file.getOriginalFilename(), method, start, end);
            
            records.addAll(summary.getRecords());
        }

        List<ReconsileResultDto> results = uploadSybRecap(sybFiles, start, end);
        results.addAll(getReconsileBankResults(records, validatedPayment));
        return removeBcaDuplicateRecord(new ArrayList<>(new LinkedHashSet<>(results)));
    }

    public List<ReconsileResultDto> uploadBankNobuRecap(MultipartFile[] nobuFiles, String method, LocalDate start, LocalDate end) {
        List<ReconsileProjection> validatedPayment = reconsileResultRepository.findValidatedPaymentByDateRange(start,end);
        List<RecapBankRecord> records = new ArrayList<>();
        
        for (MultipartFile file : nobuFiles) {
            String content = "";
            try {
                content = new String(file.getBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
            if(content.trim().equals("")) continue;

            RecapSummaryBank summary = parseBankNobu(content);

            if(summary.getRecords().isEmpty()) continue;
            uploadBankNobuRecap(summary, file.getOriginalFilename(), method, start, end);
            
            records.addAll(summary.getRecords());
        }

        return new ArrayList<>(new LinkedHashSet<>(getReconsileBankResults(records, validatedPayment)));
    }

    public List<ReconsileResultDto> uploadSybRecap(MultipartFile[] files, LocalDate start, LocalDate end) {
        List<ReconsileProjection> validatedPayment = reconsileResultRepository.findValidatedPaymentByDateRange(start,end);
        List<RecapSybRecord> records = new ArrayList<>();
        for (MultipartFile file : files) {
            List<RecapSybRecord> fileRecords =  parseSybFile(file);

            if(fileRecords.isEmpty()) continue;
            uploadSybRecap(fileRecords, file.getOriginalFilename(), start, end);
            records.addAll(fileRecords);
        }
        
        return getReconsileSybResults(records, validatedPayment);
    }

    public BatchReconcileResult reconsileSybRecap(ReconsileRequestDto request, String provider) {
        List<ReconsileResultDto> markedRecap = request.getMarkedRecap();
        String start = request.getStartDate();
        String end = request.getEndDate();

        List<ReconsileResultProjection> reconsliedData = reconsileResultRepository.findAndReconsileSybData(start, end);
        List<ReconsileResultProjection> reconsiledToProcess = new ArrayList<>();
        int batchId = (batchReconcileResultRepository.getCurrentIdentityValue() == null) ? 1 : batchReconcileResultRepository.getCurrentIdentityValue() + 1;

        int countMatch = 0;
        for (ReconsileResultProjection result : reconsliedData) {

            boolean foundMatch = false;
            for (ReconsileResultDto flag : markedRecap) {

                BigDecimal trxAmount = null;
                if (result.getEpaymentAmount() != null)
                    trxAmount = result.getEpaymentAmount();
                else if (result.getSybAmount() != null)
                    trxAmount = result.getSybAmount();
                else 
                    trxAmount = result.getBankAmount();

                
                if (
                    result.getStudentId().equals(flag.getStudentId()) &&
                    safeBigdecimalCompareTo(trxAmount,flag.getTrxAmount()) &&
                    isWithinDays(result.getTransactionDate(), flag.getTrxDate(), 7)
                ) {
                    foundMatch = true;
                    if(flag.getDoReconsile().booleanValue()) {
                        reconsiledToProcess.add(result);      
                        reconsileResultRepository.upsertReconsileRecord(result, batchId);
                    }
                    
                }
            }

            if(!foundMatch) {
                reconsiledToProcess.add(result);      
                reconsileResultRepository.upsertReconsileRecord(result, batchId);
            }

            if (result.getStatus().equals("Validated")) {
                countMatch++;
            }
        }

        BatchReconcileResult batchReconcileResult = new BatchReconcileResult();
        batchReconcileResult.setStartDate(parseDate(request.getStartDate()));
        batchReconcileResult.setEndDate(parseDate(request.getEndDate()));
        batchReconcileResult.setBankProvider(provider);
        batchReconcileResult.setLastUpdated(LocalDate.now());
        batchReconcileResult.setTrxEpayment(reconsiledToProcess.size());
        batchReconcileResult.setTrxMatch(countMatch);
        batchReconcileResult.setBatchGroupId(batchReconcileResultRepository.findBatchGroupId(start, end, provider));
        batchReconcileResultRepository.save(batchReconcileResult);


        reconsileResultRepository.updateProccedData(start, end);
        return batchReconcileResult;
    }

    public BatchReconcileResult reconsileBankRecap(ReconsileRequestDto request, String provider) {
        List<ReconsileResultDto> markedRecap = request.getMarkedRecap();
        String start = request.getStartDate();
        String end = request.getEndDate();

        List<ReconsileResultProjection> reconsliedData = reconsileResultRepository.findAndReconsileBankData(start, end);
        List<ReconsileResultProjection> reconsiledToProcess = new ArrayList<>();
        int batchId = (batchReconcileResultRepository.getCurrentIdentityValue() == null) ? 1 : batchReconcileResultRepository.getCurrentIdentityValue() + 1;

        int countMatch = 0;
        for (ReconsileResultProjection result : reconsliedData) {

            boolean foundMatch = false;
            for (ReconsileResultDto flag : markedRecap) {

                BigDecimal trxAmount = null;
                if (result.getEpaymentAmount() != null)
                    trxAmount = result.getEpaymentAmount();
                else 
                    trxAmount = result.getBankAmount();
                
                if (
                    result.getStudentId().equals(flag.getStudentId()) &&
                    safeBigdecimalCompareTo(trxAmount,flag.getTrxAmount()) &&
                    isWithinDays(result.getTransactionDate(), flag.getTrxDate(), 7)
                ) {
                    foundMatch = true;
                    if(flag.getDoReconsile().booleanValue()) {
                        reconsiledToProcess.add(result);      
                        reconsileResultRepository.upsertReconsileRecord(result, batchId);
                    }
                }
            }

            if(!foundMatch) {
                reconsiledToProcess.add(result);      
                reconsileResultRepository.upsertReconsileRecord(result, batchId);
            }

            if (result.getStatus().equals("Validated")) {
                countMatch++;
            }
        }

        BatchReconcileResult batchReconcileResult = new BatchReconcileResult();
        batchReconcileResult.setStartDate(parseDate(request.getStartDate()));
        batchReconcileResult.setEndDate(parseDate(request.getEndDate()));
        batchReconcileResult.setBankProvider(provider);
        batchReconcileResult.setLastUpdated(LocalDate.now());
        batchReconcileResult.setTrxEpayment(reconsiledToProcess.size());
        batchReconcileResult.setTrxMatch(countMatch);
        batchReconcileResult.setBatchGroupId(batchReconcileResultRepository.findBatchGroupId(start, end, provider));
        batchReconcileResultRepository.save(batchReconcileResult);

        reconsileResultRepository.updateProccedData(start, end);
        return batchReconcileResult;
    }

    public List<ReconsileResultDto> getReconsileSybResults(List<RecapSybRecord> records, List<ReconsileProjection> validatedPayments) {
        List<ReconsileResultDto> resultList = new ArrayList<>();

        for (ReconsileProjection validated : validatedPayments) {
            RecapSybRecord existing = new RecapSybRecord(
                validated.getPaymentDate().toLocalTime(),
                validated.getPaymentDate().toLocalDate(),
                "",
                "",
                validated.getStudentId(),
                "",
                validated.getTrxAmount(),
                BigDecimal.ZERO,
                "", null
            );
            records.add(existing);
        }

        for (RecapSybRecord record : records) {
            Boolean doReconcile = true;
            for (ReconsileProjection validated : validatedPayments) {
                 if (
                    record.studentId().equals(validated.getStudentId()) &&
                    safeBigdecimalCompareTo(validated.getTrxAmount(),record.trxAmount()) &&
                    isWithinDays(validated.getPaymentDate().toLocalDate(), record.trxDate(), 7) &&
                    validated.getStatus() != null && validated.getStatus().equals("Validated")
                ) {
                    doReconcile = false;
                }
            }

            ReconsileResultDto dto = new ReconsileResultDto();
            dto.setTrxDate(record.trxDate());
            dto.setTrxTime(record.trxTime());
            dto.setCaId(record.caId());
            dto.setProductCode(record.productCode());
            dto.setStudentId(record.studentId());
            dto.setNama(record.nama());
            dto.setTrxAmount(record.trxAmount());
            dto.setAdminAmount(record.adminAmount());
            dto.setTrxSeqNumber(record.trxSeqNumber());
            dto.setChannelCode(record.channelCode());
            dto.setDoReconsile(doReconcile);

            resultList.add(dto);
        }

        return removeBcaDuplicateRecord(resultList);
    }

    public List<ReconsileResultDto> getReconsileBankResults(List<RecapBankRecord> records, List<ReconsileProjection> validatedPayments) {
        List<ReconsileResultDto> resultList = new ArrayList<>();

        for (ReconsileProjection validated : validatedPayments) {
            RecapBankRecord existing = new RecapBankRecord(
                0l,
                validated.getStudentId(),
                validated.getTrxAmount(),
                validated.getPaymentDate(),
                validated.getTrxSeqNum()
            );
            records.add(existing);
        }

        for (RecapBankRecord record : records) {
            Boolean doReconcile = true;
            for (ReconsileProjection validated : validatedPayments) {
                 if (
                    record.studentId().equals(validated.getStudentId()) &&
                    safeBigdecimalCompareTo(validated.getTrxAmount(),record.trxAmount()) &&
                    isWithinDays(validated.getPaymentDate().toLocalDate(), record.trxDatetime().toLocalDate(), 7) &&
                    validated.getStatus() != null && validated.getStatus().equals("Validated")
                ) {
                    doReconcile = false;
                }
            }

            ReconsileResultDto dto = new ReconsileResultDto();
            dto.setTrxDate(record.trxDatetime().toLocalDate());
            dto.setTrxTime(record.trxDatetime().toLocalTime());
            dto.setStudentId(record.studentId());
            dto.setTrxAmount(record.trxAmount());
            dto.setDoReconsile(doReconcile);

            resultList.add(dto);
        }

        for (ReconsileProjection validated : validatedPayments) {
            
            ReconsileResultDto existing = ReconsileResultDto.builder()
                .trxTime(validated.getPaymentDate().toLocalTime())
                .trxDate(validated.getPaymentDate().toLocalDate())
                .trxAmount(validated.getTrxAmount())
                .adminAmount(validated.getTrxAmount())
                .trxSeqNumber(validated.getTrxSeqNum())
                .studentId(validated.getStudentId())
                .doReconsile(true)
                .build();

            resultList.add(existing);
            
        }

        return removeBcaDuplicateRecord(resultList);
    }

    private List<RecapSybRecord> parseSybFile(MultipartFile file) {
        List<RecapSybRecord> records = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            List<String> lines = reader.lines()
                .filter(line -> !line.isBlank())
                .toList();

            if(lines.isEmpty()) return records;

            for (int i = 0; i < lines.size() - 1; i++) { // ignore the last line
                String line = lines.get(i);
                String[] parts = line.split("#");
                if (parts.length >= 10) {
                    RecapSybRecord record = new RecapSybRecord(
                        LocalTime.parse(parts[0].trim(), timeFormatter),
                        LocalDate.parse(parts[1].trim(), dateFormatter),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim(),
                        parts[5].trim(),
                        new BigDecimal(parts[6].trim()),
                        new BigDecimal(parts[7].trim()),
                        parts[8].trim(),
                        parts[9].trim()
                    );
                    records.add(record);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse RPT file: " + e.getMessage(), e);
        }

        return records;
    }

    private RecapSummaryBank parseBankBca(String text) {
        RecapSummaryBank result = new RecapSummaryBank();
        List<String> lines = Arrays.asList(text.split("\\r?\\n"));

        for (String line : lines) {
            line = line.trim();
            // Extract date
            if (line.contains("TANGGAL")) {
                Matcher m = Pattern.compile("TANGGAL\\s*:\\s*(\\d{2})/(\\d{2})/(\\d{2})").matcher(line);
                if (m.find()) {
                    int year = 2000 + Integer.parseInt(m.group(1));
                    int month = Integer.parseInt(m.group(2));
                    int day = Integer.parseInt(m.group(3));
                    result.setTanggal(LocalDate.of(year, month, day));
                }
            }

            // Transaction lines
            if (line.matches("^\\d+\\s+\\d{11}.*")) {
                String[] parts = line.split("\\s{2,}");
                if (parts.length >= 6) {
                    Long noUrut = Long.parseLong(parts[0]);
                    String studentId = parts[1];
                    BigDecimal trxAmount = parseMoneyBca(parts[3]);
                    LocalDateTime trxDatetime = parseDateTime(parts[4], parts[5]);
                    if (trxDatetime.getSecond() == 0) {
                        trxDatetime = trxDatetime.plusSeconds(1);
                    }
                    result.getRecords().add(new RecapBankRecord(noUrut, studentId, trxAmount, trxDatetime, null));
                }
            }

            // Summary line
            if (line.contains("TOTAL - TRANSAKSI")) {
                Matcher m = Pattern.compile(
                    "TOTAL - TRANSAKSI\\s*:\\s*(\\d+)\\s+JUMLAH\\s*:\\s*([\\d.,]+)\\s+KOMISI\\s*:\\s*([\\d.,]+)"
                ).matcher(line);
                if (m.find()) {
                    result.setTotalTransaksi(Long.parseLong(m.group(1)));
                    result.setJumlah(parseMoneyBca(m.group(2)));
                    result.setKomisi(parseMoneyBca(m.group(3)));
                    
                }
            }
        }

        return result;
    }

    private RecapSummaryBank parseBankNobu(String text) {
        RecapSummaryBank result = new RecapSummaryBank();
        List<String> lines = Arrays.asList(text.split("\\r?\\n"));

        for (String line : lines) {
            line = line.replace("\u0000", "").trim();
            System.out.println(line);
            // Extract date
            if (line.startsWith("TANGGAL")) {
                Matcher m = Pattern.compile("TANGGAL\\s*:\\s*(\\d{2})/(\\d{2})/(\\d{4})").matcher(line);
                if (m.find()) {
                    int day = Integer.parseInt(m.group(1));
                    int month = Integer.parseInt(m.group(2));
                    int year = Integer.parseInt(m.group(3));
                    result.setTanggal(LocalDate.of(year, month, day));
                }
            }

            // Transaction lines
            if (line.matches("^\\d+\\s+\\d{8,11}\\s+.*")) {
                String[] parts = line.trim().split("\\s{2,}"); // split by 2+ spaces
                if (parts.length >= 10) {
                    try {
                        Long noUrut = Long.parseLong(parts[0]);
                        String studentId = parts[1];
                        LocalDate trxDate = LocalDate.parse(parts[3].replace("/", "-"));
                        LocalTime trxTime = LocalTime.parse(parts[4]);
                        LocalDateTime trxDateTime = LocalDateTime.of(trxDate, trxTime);
                        String sequenceNumber = parts[7];
                        BigDecimal amount = parseMoneyNobu(parts[9]);

                        // Add record
                        result.getRecords().add(new RecapBankRecord(noUrut, studentId, amount, trxDateTime, sequenceNumber));
                    } catch (Exception e) {
                        e.printStackTrace(); // or log properly
                    }
                }
            }

            // Summary line
            if (line.toLowerCase().contains("jumlah transaksi")) {
                Matcher m = Pattern.compile("Jumlah Transaksi\\s*:\\s*([\\d.,]+)").matcher(line);
                if (m.find()) {
                    result.setJumlah(parseMoneyNobu(m.group(1)));
                }
            }

            // Optional: Total line for number of transactions
            if (line.toLowerCase().contains("total transaksi")) {
                Matcher m = Pattern.compile("Total Transaksi\\s*:\\s*(\\d+)").matcher(line);
                if (m.find()) {
                    result.setTotalTransaksi(Long.parseLong(m.group(1)));
                }
            }
        }

        return result;
    }

    private RecapSummaryBank parseBankMandiri(String text) {
        RecapSummaryBank result = new RecapSummaryBank();

        List<String> lines = Arrays.asList(text.split("\\r?\\n"));
        List<RecapBankRecord> results = new ArrayList<>();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyMMdd");
        long counter = 1;
        BigDecimal totalAmount = BigDecimal.ZERO;
        LocalDate openingDate = null;

        for (int i = 0; i < lines.size() - 1; i++) {
            String line = lines.get(i).trim();
             if (line.startsWith(":60F:")) {

                String content = line.substring(6); // Skip ":60F:"
                String dateStr = content.substring(0, 6); // YYMMDD after C/D
                openingDate = LocalDate.parse(dateStr, dateFormatter);
                log.info("opening date: {}", openingDate);
            }
            if (line.startsWith(":61:")) {

                String trxLine = line.substring(4).trim();
                String nextLine = lines.get(i + 1).trim();

                // Extract Date & Amount
                String dateStr = trxLine.substring(0, 6);
                char type = trxLine.charAt(6); // 'C' for credit, 'D' for debit

                // 🔒 Skip if it's a debit or amountEnd is -1
                int amountEnd = trxLine.indexOf('N');
                if (type == 'D' || amountEnd == -1) continue;

                String rawAmount = trxLine.substring(7, amountEnd);

                BigDecimal amount = new BigDecimal(rawAmount);
                totalAmount = totalAmount.add(amount);
                // LocalDate date = LocalDate.parse(dateStr, dateFormatter);
                LocalDateTime trxDatetime = parseDateTimeMandiri(dateStr);

                // Extract Student ID from :86:
                if (nextLine.startsWith(":86:")) {
                    String ref = nextLine.substring(4).trim();
                    String studentId = extractStudentId(ref);

                    String referenceNumber = ref.split("\\s+")[0]; 
                    if (studentId != null) {
                        results.add(new RecapBankRecord(
                            counter++,
                            studentId,
                            amount,
                            trxDatetime,
                            referenceNumber
                        ));
                    }
                }
            }
        }
        
        result.setJumlah(totalAmount);
        result.setRecords(results); 
        result.setKomisi(BigDecimal.ZERO);
        result.setTanggal(openingDate);
        result.setTotalTransaksi((long)results.size());

        if(result.getRecords() == null || result.getRecords().isEmpty()) {
            return result;
        }

        return result;
    }

    private RecapSummaryBank parseBankBcava(String text) {
        RecapSummaryBank result = new RecapSummaryBank();
        List<RecapBankRecord> records = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        // Extract TANGGAL from the header
        Matcher tanggalMatcher = Pattern.compile("TANGGAL\\s+:\\s+(\\d{2}/\\d{2}/\\d{2})").matcher(text);
        if (tanggalMatcher.find()) {
            String dateStr = tanggalMatcher.group(1);
            LocalDate tanggal = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yy"));
            result.setTanggal(tanggal);
        }

        // Pattern to extract each transaction line
        Pattern linePattern = Pattern.compile(
            "(\\d{1,3})\\s+" +              // No urut
            "(\\d{11})\\s+" +               // No pelanggan
            "(.{20})IDR\\s+" +              // Nama pelanggan (fixed width 20)
            "([\\d,\\.]+)\\s+" +            // Nilai transaksi
            "(\\d{2}/\\d{2}/\\d{2})\\s+" +  // Tanggal
            "(\\d{2}:\\d{2}:\\d{2})\\s+" +  // Waktu
            "(\\S+)\\s+" +                  // Lokasi
            "(\\S+)\\s+" +                  // Keterangan1
            "(\\S+)"                        // Keterangan2
        );

        Matcher matcher = linePattern.matcher(text);
        while (matcher.find()) {
            Long noUrut = Long.parseLong(matcher.group(1));
            String studentId = matcher.group(2).trim();
            BigDecimal amount = parseMoneyBCAVA(matcher.group(4));
            LocalDate date = LocalDate.parse(matcher.group(5), DateTimeFormatter.ofPattern("dd/MM/yy"));
            LocalTime time = LocalTime.parse(matcher.group(6), DateTimeFormatter.ofPattern("HH:mm:ss"));
            String trxseqnum = matcher.group(8);
            LocalDateTime trxDateTime = LocalDateTime.of(date, time);
            if (trxDateTime.getSecond() == 0) {
                trxDateTime = trxDateTime.plusSeconds(1);
            }

            RecapBankRecord record = new RecapBankRecord(noUrut, studentId, amount, trxDateTime, trxseqnum);
            records.add(record);
            totalAmount = totalAmount.add(amount);
        }

        result.setRecords(records);
        result.setJumlah(totalAmount);
        result.setKomisi(BigDecimal.ZERO);
        result.setTotalTransaksi((long) records.size());

        return result;
    }

    private void uploadSybRecap(List<RecapSybRecord> records, String fileName, LocalDate start, LocalDate end) {
        try {
            SQLServerDataTable table = new SQLServerDataTable();

            // Define columns in the same order as your SQL TYPE
            table.addColumnMetadata("Trx_Time", Types.VARCHAR);
            table.addColumnMetadata("Trx_Date", Types.VARCHAR);
            table.addColumnMetadata("CA_ID", Types.VARCHAR);
            table.addColumnMetadata("Product_Code", Types.VARCHAR);
            table.addColumnMetadata("Student_ID", Types.VARCHAR);
            table.addColumnMetadata("Nama", Types.VARCHAR);
            table.addColumnMetadata("Trx_Amount", Types.NUMERIC);
            table.addColumnMetadata("Admin_Amount", Types.NUMERIC);
            table.addColumnMetadata("Trx_Seq_Number", Types.VARCHAR);
            table.addColumnMetadata("Channel_Code", Types.VARCHAR);

            // Fill rows
            for (RecapSybRecord r : records) {
                table.addRow(
                    r.trxTime().format(DateTimeFormatter.ofPattern("HHmmss")),
                    r.trxDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")),
                    r.caId(),
                    r.productCode(),
                    r.studentId(),
                    r.nama(),
                    r.trxAmount(),
                    r.adminAmount(),
                    r.trxSeqNumber(),
                    r.channelCode()
                );
            }

            try (Connection conn = dataSource.getConnection()) {
                SQLServerConnection sqlConn = conn.unwrap(SQLServerConnection.class);

                try (CallableStatement cs = sqlConn.prepareCall("{call dbo.usp_Upload_Recap(?, ?, ?, ?)}")) {
                    // 👇 cast to SQLServerCallableStatement
                    SQLServerCallableStatement sqlCs = (SQLServerCallableStatement) cs;

                    sqlCs.setStructured(1, "dbo.RecapRowType", table);
                    sqlCs.setString(2, fileName);
                    sqlCs.setDate(3, Date.valueOf(start));
                    sqlCs.setDate(4, Date.valueOf(end));
                    sqlCs.execute();
                    sqlCs.close();
                } 

            } catch (Exception e) {
                log.info("Failed to execute procedure syb recap with error message: {} {}", e.getMessage(), e.getStackTrace());
                throw new RuntimeException("Failed to upload bca recap", e);
            }
            
        } catch (SQLException e) {
            log.info("Failed to upload syb recap with error message: {} {}", e.getMessage(), e.getStackTrace());
            throw new RuntimeException("Failed to upload bca recap", e);
        }
    }

    private void uploadBankBcaRecap(RecapSummaryBank summary, String filename, String method, LocalDate start, LocalDate end) {

        String caId = CAID_BCA;
        SQLServerDataTable table;
        try {
            table = new SQLServerDataTable();
            table.addColumnMetadata("noUrut", java.sql.Types.BIGINT);
            table.addColumnMetadata("studentId", java.sql.Types.VARCHAR);
            table.addColumnMetadata("trxAmount", java.sql.Types.NUMERIC);
            table.addColumnMetadata("trxDatetime", java.sql.Types.TIMESTAMP);
            table.addColumnMetadata("trxSeqNum", java.sql.Types.VARCHAR);

            for (RecapBankRecord r : summary.getRecords()) {
                table.addRow(r.noUrut(), r.studentId(), r.trxAmount(), r.trxDatetime(), r.trxSeqNum());
            }

            try (Connection conn = dataSource.getConnection()) {
                SQLServerConnection sqlConn = conn.unwrap(SQLServerConnection.class);
                try (CallableStatement cs = sqlConn.prepareCall("{call dbo.usp_Upload_Bank_Recap(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
                    SQLServerCallableStatement sqlCs = (SQLServerCallableStatement) cs;

                    sqlCs.setString(1, caId);
                    sqlCs.setTimestamp(2, Timestamp.valueOf(summary.getTanggal().atStartOfDay()));
                    sqlCs.setLong(3, summary.getTotalTransaksi());
                    sqlCs.setBigDecimal(4, summary.getJumlah());
                    sqlCs.setBigDecimal(5, summary.getKomisi());
                    sqlCs.setStructured(6, "dbo.RecapBankType", table);
                    sqlCs.setString(7, filename);
                    sqlCs.setString(8, method);
                    sqlCs.setDate(9, Date.valueOf(start));
                    sqlCs.setDate(10, Date.valueOf(end));
                    sqlCs.execute();
                    sqlCs.close();
                }
            }catch (Exception e) {
                log.info("Failed to execute procedure bca bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
                throw new RuntimeException("Failed to upload bank recap", e);
            }
        } catch (SQLServerException e) {
            log.info("Failed to upload bca bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
            e.printStackTrace();
        }
    }

    private void uploadBankBcavaRecap(RecapSummaryBank summary, String filename, String method, LocalDate start, LocalDate end) {

        String caId = CAID_BCAVA;
        SQLServerDataTable table;
        try {
            table = new SQLServerDataTable();
            table.addColumnMetadata("noUrut", java.sql.Types.BIGINT);
            table.addColumnMetadata("studentId", java.sql.Types.VARCHAR);
            table.addColumnMetadata("trxAmount", java.sql.Types.NUMERIC);
            table.addColumnMetadata("trxDatetime", java.sql.Types.TIMESTAMP);
            table.addColumnMetadata("trxSeqNum", java.sql.Types.VARCHAR);

            for (RecapBankRecord r : summary.getRecords()) {
                table.addRow(r.noUrut(), r.studentId(), r.trxAmount(), r.trxDatetime(), r.trxSeqNum());
            }

            try (Connection conn = dataSource.getConnection()) {
                SQLServerConnection sqlConn = conn.unwrap(SQLServerConnection.class);
                try (CallableStatement cs = sqlConn.prepareCall("{call dbo.usp_Upload_Bank_Recap(?, ?, ?, ?, ?, ?, ?, ?, ? ,?)}")) {
                    SQLServerCallableStatement sqlCs = (SQLServerCallableStatement) cs;

                    sqlCs.setString(1, caId);
                    sqlCs.setTimestamp(2, Timestamp.valueOf(summary.getTanggal().atStartOfDay()));
                    sqlCs.setLong(3, summary.getTotalTransaksi());
                    sqlCs.setBigDecimal(4, summary.getJumlah());
                    sqlCs.setBigDecimal(5, summary.getKomisi());
                    sqlCs.setStructured(6, "dbo.RecapBankType", table);
                    sqlCs.setString(7, filename);
                    sqlCs.setString(8, method);
                    sqlCs.setDate(9, Date.valueOf(start));
                    sqlCs.setDate(10, Date.valueOf(end));
                    sqlCs.execute();
                    sqlCs.close();
                }
            }catch (Exception e) {
                log.info("Failed to execute procedure bcava bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
                throw new RuntimeException("Failed to upload bcava bank recap", e);
            }
        } catch (SQLServerException e) {
            log.info("Failed to upload bcava bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
            e.printStackTrace();
        }
    }

    private void uploadBankMandiriRecap(RecapSummaryBank summary, String filename, String method, LocalDate start, LocalDate end) {
        String caId = CAID_MANDIRI;
        SQLServerDataTable table;
        try {
            table = new SQLServerDataTable();
            table.addColumnMetadata("noUrut", java.sql.Types.BIGINT);
            table.addColumnMetadata("studentId", java.sql.Types.VARCHAR);
            table.addColumnMetadata("trxAmount", java.sql.Types.NUMERIC);
            table.addColumnMetadata("trxDatetime", java.sql.Types.TIMESTAMP);
            table.addColumnMetadata("trxSeqNum", java.sql.Types.VARCHAR);

            for (RecapBankRecord r : summary.getRecords()) {
                table.addRow(r.noUrut(), r.studentId(), r.trxAmount(), r.trxDatetime(), r.trxSeqNum());
            }

            try (Connection conn = dataSource.getConnection()) {
                SQLServerConnection sqlConn = conn.unwrap(SQLServerConnection.class);
                try (CallableStatement cs = sqlConn.prepareCall("{call dbo.usp_Upload_Bank_Recap(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
                    SQLServerCallableStatement sqlCs = (SQLServerCallableStatement) cs;

                    sqlCs.setString(1, caId);
                    sqlCs.setTimestamp(2, Timestamp.valueOf(summary.getTanggal().atStartOfDay()));
                    sqlCs.setLong(3, summary.getTotalTransaksi());
                    sqlCs.setBigDecimal(4, summary.getJumlah());
                    sqlCs.setBigDecimal(5, summary.getKomisi());
                    sqlCs.setStructured(6, "dbo.RecapBankType", table);
                    sqlCs.setString(7, filename);
                    sqlCs.setString(8, method);
                    sqlCs.setDate(9, Date.valueOf(start));
                    sqlCs.setDate(10, Date.valueOf(end));
                    sqlCs.execute();
                    sqlCs.close();
                }
            }catch (Exception e) {
                log.info("Failed to execute procedure mandiri bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
                throw new RuntimeException("Failed to upload mandiri bank recap", e);
            }
        } catch (SQLServerException e) {
            log.info("Failed to upload mandiri bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
            e.printStackTrace();
        }
    }

    private void uploadBankNobuRecap(RecapSummaryBank summary, String filename, String method, LocalDate start, LocalDate end) {
        String caId = CAID_NOBU;
        SQLServerDataTable table;
        try {
            table = new SQLServerDataTable();
            table.addColumnMetadata("noUrut", java.sql.Types.BIGINT);
            table.addColumnMetadata("studentId", java.sql.Types.VARCHAR);
            table.addColumnMetadata("trxAmount", java.sql.Types.NUMERIC);
            table.addColumnMetadata("trxDatetime", java.sql.Types.TIMESTAMP);
            table.addColumnMetadata("trxSeqNum", java.sql.Types.VARCHAR);

            for (RecapBankRecord r : summary.getRecords()) {
                table.addRow(r.noUrut(), r.studentId(), r.trxAmount(), r.trxDatetime(), r.trxSeqNum());
            }

            try (Connection conn = dataSource.getConnection()) {
                SQLServerConnection sqlConn = conn.unwrap(SQLServerConnection.class);
                try (CallableStatement cs = sqlConn.prepareCall("{call dbo.usp_Upload_Bank_Recap(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {
                    SQLServerCallableStatement sqlCs = (SQLServerCallableStatement) cs;

                    sqlCs.setString(1, caId);
                    sqlCs.setTimestamp(2, Timestamp.valueOf(summary.getTanggal().atStartOfDay()));
                    sqlCs.setLong(3, summary.getTotalTransaksi());
                    sqlCs.setBigDecimal(4, summary.getJumlah());
                    sqlCs.setBigDecimal(5, summary.getKomisi());
                    sqlCs.setStructured(6, "dbo.RecapBankType", table);
                    sqlCs.setString(7, filename);
                    sqlCs.setString(8, method);
                    sqlCs.setDate(9, Date.valueOf(start));
                    sqlCs.setDate(10, Date.valueOf(end));
                    sqlCs.execute();
                    sqlCs.close();
                }
            }catch (Exception e) {
                log.info("Failed to execute procedure mandiri bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
                throw new RuntimeException("Failed to upload mandiri bank recap", e);
            }
        } catch (SQLServerException e) {
            log.info("Failed to upload mandiri bank recap with error message: {} {}", e.getMessage(), e.getStackTrace());
            e.printStackTrace();
        }
    }

    public static BigDecimal parseMoneyBCAVA(String input) {
        if (input == null || input.isBlank()) {
            return BigDecimal.ZERO;
        }

        // Remove commas before parsing
        String normalized = input.replace(",", "");

        try {
            return new BigDecimal(normalized);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + input, e);
        }
    }

    public static BigDecimal parseMoneyBca(String input) {
        if (input == null || input.isBlank()) {
            return BigDecimal.ZERO;
        }

        // Remove thousand separators and convert decimal comma to dot
        String normalized = input.replace(".", "").replace(",", ".");

        try {
            return new BigDecimal(normalized);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + input, e);
        }
    }

    public static BigDecimal parseMoneyNobu(String moneyStr) {
        if (moneyStr == null || moneyStr.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }

        // Remove commas and trim whitespace
        moneyStr = moneyStr.replace(",", "").trim();

        // Split on the decimal point, if present
        String[] parts = moneyStr.split("\\.");
        String integerPart = parts[0]; // Everything before the decimal point
        String decimalPart = parts.length > 1 ? parts[1] : "00"; // Use "00" if no decimal part

        // Combine integer and decimal parts, assuming two decimal places
        String combined = integerPart + "." + (decimalPart.length() >= 2 ? decimalPart.substring(0, 2) : decimalPart + "0");

        try {
            return new BigDecimal(combined);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Failed to parse '" + moneyStr + "' to BigDecimal: " + e.getMessage(), e);
        }
    }

    private LocalDateTime parseDate(String date) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(date + " " + "00:00:01", dtf);
    }

    private LocalDateTime parseDateTime(String date, String time) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss");
        return LocalDateTime.parse(date + " " + time, dtf);
    }

    private LocalDateTime parseDateTimeMandiri(String date) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyMMdd HH:mm:ss");
        return LocalDateTime.parse(date + " " + "00:00:01", dtf);
    }

    public boolean safeBigdecimalCompareTo(BigDecimal a, BigDecimal b) {
        if(a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.compareTo(b) == 0;
    }  

    public boolean isWithinDays(LocalDate date1, LocalDate date2, long maxDays) {
    if (date1 == null && date2 == null) return true;
        return date1 != null && date2 != null
            && Math.abs(ChronoUnit.DAYS.between(date1, date2)) <= maxDays;
    }

    public List<ReconsileResultDto> removeBcaDuplicateRecord(List<ReconsileResultDto> list) {
        List<ReconsileResultDto> deduplicated = new ArrayList<>();

        for (ReconsileResultDto current : list) {
            boolean isDuplicate = false;

            for (ReconsileResultDto existing : deduplicated) {
                boolean sameStudent = Objects.equals(current.getStudentId(), existing.getStudentId());
                boolean sameAmount = current.getTrxAmount().compareTo(existing.getTrxAmount()) == 0;
                long daysBetween = ChronoUnit.DAYS.between(existing.getTrxDate(), current.getTrxDate());
                boolean within7Days = Math.abs(daysBetween) <= 7;

                if (sameStudent && sameAmount && within7Days) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                deduplicated.add(current);
            }
        }
        return deduplicated;
    }

    private String extractStudentId(String ref) {
        if (ref.length() >= 11) {
            return ref.substring(ref.length() - 11);
        }
        return null;
    }

    public Page<BatchReconcileResultProjection> findBatchReconcileResult(
        LocalDate startDate, 
        LocalDate endDate, 
        String batchStatus, 
        String bankProvider,
        Pageable pageable
    ) {
        return batchReconcileResultRepository.findBatchReconcileResult(startDate, endDate, batchStatus, bankProvider, pageable);
    }

    public Page<BatchReconcileResultProjection> findAdvanceBatchReconcileResult(
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<BatchReconcileResultProjection> allData = batchReconcileResultRepository.findBatchReconcileResult();

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<BatchReconcileResultProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<BatchReconcileResultProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<BatchReconcileResultProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    public Page<ReconsileResult> getFilteredReconsiliationResults(
        ReconsileResultsRequest requets,
        Pageable pageable
    ) {
        List<ReconsileResult> allData = reconsileResultRepository.getFilteredReconsiliationResults(requets);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<ReconsileResult> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    public Page<ReconsileResult> findAdvanceFilterReconcileResult(
        ReconsileResultsRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<ReconsileResult> allData = reconsileResultRepository.getFilteredReconsiliationResults(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<ReconsileResult> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<ReconsileResult> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<ReconsileResult> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    public Page<ReconcileFileDetail> findReconocileFileDetail(LocalDate start, LocalDate end, String method, Pageable pageable) {
        return reconsileResultRepository.findReconocileFileDetail(start, end, method, pageable);   
    }

    public Page<ReconcileFileDetail> findAdvanceFilterFileReconcileDetailResult(
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<ReconcileFileDetail> allData = reconsileResultRepository.findReconocileFileDetail();

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<ReconcileFileDetail> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<ReconcileFileDetail> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<ReconcileFileDetail> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    public InputStreamResource exportReconsileResults(List<ReconsileResult> results) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Map each entity to a format-friendly structure
        List<Map<String, Object>> mappedList = results.stream()
            .map(r -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", r.getId());
                map.put("batchId", r.getBatchId());
                map.put("status", r.getStatus());
                map.put("transactionRef", r.getTransactionRef());
                map.put("transactionDate", formatDate(r.getTransactionDate(), dateFormatter));
                map.put("transactionTime", formatTime(r.getTransactionTime(), timeFormatter));
                map.put("studentId", r.getStudentId());
                map.put("epaymentAmount", r.getEpaymentAmount());
                map.put("bankAmount", r.getBankAmount());
                map.put("sybAmount", r.getSybAmount());
                map.put("validationDate", formatDate(r.getValidationDate(), dateFormatter));
                map.put("reversal", r.getReversal());
                return map;
            })
            .toList();

        // JXLS data model
        Map<String, Object> model = new HashMap<>();
        model.put("results", mappedList);

        try {
            JxlsOutputStream output = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reconcile/ReconcileResultTemplate.xlsx").getInputStream())
                .build()
                .fill(model, output);

            return new InputStreamResource(new ByteArrayInputStream(output.getByteArray()));
        } catch (IOException e) {
            throw new RuntimeException("Failed to export Reconsile Result report", e);
        }
    }

    public InputStreamResource exportBatchReconcileResults(List<BatchReconcileResultProjection> results) {
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = results.stream()
            .map(item -> {
                Map<String, Object> formatted = new HashMap<>();
                formatted.put("startDate", item.getStartDate() != null 
                    ? item.getStartDate().format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                formatted.put("endDate", item.getEndDate() != null 
                    ? item.getEndDate().format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                formatted.put("bankProvider", item.getBankProvider());
                formatted.put("trxEpayment", item.getTrxEpayment());
                formatted.put("trxMatch", item.getTrxMatch());
                formatted.put("lastUpdated", item.getLastUpdated() != null 
                    ? item.getLastUpdated().format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                formatted.put("status", item.getStatus());
                return formatted;
            }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("results", listArea);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reconcile/BatchReconcileTemplate.xlsx").getInputStream())
                .build()
                .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public InputStreamResource exportReconcileFileDetail(List<ReconcileFileDetail> results) {
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = results.stream()
            .map(item -> {
                Map<String, Object> formatted = new HashMap<>();
                formatted.put("recapDate", item.getRecapDate() != null
                    ? item.getRecapDate().format(DateTimeFormatter.ofPattern(dateFormat))
                    : null);
                formatted.put("fileName", item.getFileName());
                formatted.put("startDate", item.getStartDate() != null
                    ? item.getStartDate().format(DateTimeFormatter.ofPattern(dateFormat))
                    : null);
                formatted.put("endDate", item.getEndDate() != null
                    ? item.getEndDate().format(DateTimeFormatter.ofPattern(dateFormat))
                    : null);
                formatted.put("transactionFound", item.getTransactionFound());
                formatted.put("transactionCount", item.getTransactionCount());
                return formatted;
            }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("results", listArea);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reconcile/ReconcileFileDetailTemplate.xlsx").getInputStream())
                .build()
                .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    private String formatDate(LocalDate date, DateTimeFormatter formatter) {
        return date != null ? date.format(formatter) : "";
    }

    private String formatTime(LocalTime time, DateTimeFormatter formatter) {
        return time != null ? time.format(formatter) : "";
    }
}
