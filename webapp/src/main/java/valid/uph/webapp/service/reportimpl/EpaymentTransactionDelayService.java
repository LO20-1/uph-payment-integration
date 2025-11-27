package valid.uph.webapp.service.reportimpl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import valid.uph.webapp.model.dto.projection.TransactionDelayProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.EpaymentTransactionFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class EpaymentTransactionDelayService implements ReportService<TransactionDelayProjection, EpaymentTransactionFilterRequest> {

    private final ReportingRepository reportingRepository;

    @Override
    public Page<TransactionDelayProjection> getReport(
        EpaymentTransactionFilterRequest request,
        Pageable pageable
    ) {
        List<TransactionDelayProjection> allData = reportingRepository.getEpaymentTransactionDelay(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionDelayProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(EpaymentTransactionFilterRequest filterRequest, Pageable pageable) {
        Page<TransactionDelayProjection> page = getReport(filterRequest, pageable);
        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> dataList = page.getContent().stream().map(p -> {
            Map<String, Object> map = new HashMap<>();
            map.put("trxSeqNumber", p.getTrxSeqNumber());
            map.put("studentId", p.getStudentId());
            map.put("paymentDate", p.getPaymentDate());
            map.put("trxAmount", p.getTrxAmount());
            map.put("rcOriginal", p.getRcOriginal());
            map.put("retryPosting", p.getRetryPosting());
            map.put("lastAction", p.getLastAction());
            map.put("lastActionId", p.getLastActionId());
            map.put("lastRc", p.getLastRc());
            map.put("lastStartWs", p.getLastStartWs() != null ? p.getLastStartWs().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("lastEndWs", p.getLastEndWs() != null ? p.getLastEndWs().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("delayData", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/TransactionDelayTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<TransactionDelayProjection> page) {
        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> dataList = page.getContent().stream().map(p -> {
            Map<String, Object> map = new HashMap<>();
            map.put("trxSeqNumber", p.getTrxSeqNumber());
            map.put("studentId", p.getStudentId());
            map.put("paymentDate", p.getPaymentDate());
            map.put("trxAmount", p.getTrxAmount());
            map.put("rcOriginal", p.getRcOriginal());
            map.put("retryPosting", p.getRetryPosting());
            map.put("lastAction", p.getLastAction());
            map.put("lastActionId", p.getLastActionId());
            map.put("lastRc", p.getLastRc());
            map.put("lastStartWs", p.getLastStartWs() != null ? p.getLastStartWs().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("lastEndWs", p.getLastEndWs() != null ? p.getLastEndWs().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("delayData", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/TransactionDelayTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Page<TransactionDelayProjection> getReportAdvacedFilter(
        EpaymentTransactionFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<TransactionDelayProjection> allData = reportingRepository.getEpaymentTransactionDelay(request);

         if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<TransactionDelayProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<TransactionDelayProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionDelayProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
}
