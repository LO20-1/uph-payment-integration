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
import valid.uph.webapp.model.dto.projection.ElapsedTransactionProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.ElapsedTransactionFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class ElapsedTransactionService implements ReportService<ElapsedTransactionProjection, ElapsedTransactionFilterRequest> {

    private final ReportingRepository reportingRepository;

    @Override
    public Page<ElapsedTransactionProjection> getReport(ElapsedTransactionFilterRequest request, Pageable pageable) {

        List<ElapsedTransactionProjection> allData = reportingRepository.getElapsedTransaction(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<ElapsedTransactionProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(ElapsedTransactionFilterRequest filterRequest, Pageable pageable) {
        Page<ElapsedTransactionProjection> projections = getReport(filterRequest, pageable);

        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> formattedData = projections.getContent().stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put("trxSeqNumber", e.getTrxSeqNumber());
            map.put("studentId", e.getStudentId());
            map.put("emplid", e.getEmplid());
            map.put("responCode", e.getResponCode());
            map.put("caId", e.getCaId());
            map.put("channel", e.getChannel());
            map.put("areaCode", e.getAreaCode());
            map.put("paymentDate", e.getPaymentDate() != null ? e.getPaymentDate().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("trxAmount", e.getTrxAmount());
            map.put("inquiryId", e.getInquiryId());
            map.put("waktuProsesInquiry", e.getWaktuProsesInquiry());
            map.put("waktuProsesWebService", e.getWaktuProsesWebService());
            map.put("totalWaktuProses", e.getTotalWaktuProses());
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("elapsedTransactions", formattedData);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/ElapsedTransactionTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<ElapsedTransactionProjection> projections) {
        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> formattedData = projections.getContent().stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put("trxSeqNumber", e.getTrxSeqNumber());
            map.put("studentId", e.getStudentId());
            map.put("emplid", e.getEmplid());
            map.put("responCode", e.getResponCode());
            map.put("caId", e.getCaId());
            map.put("channel", e.getChannel());
            map.put("areaCode", e.getAreaCode());
            map.put("paymentDate", e.getPaymentDate() != null ? e.getPaymentDate().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("trxAmount", e.getTrxAmount());
            map.put("inquiryId", e.getInquiryId());
            map.put("waktuProsesInquiry", e.getWaktuProsesInquiry());
            map.put("waktuProsesWebService", e.getWaktuProsesWebService());
            map.put("totalWaktuProses", e.getTotalWaktuProses());
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("elapsedTransactions", formattedData);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/ElapsedTransactionTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Page<ElapsedTransactionProjection> getReportAdvacedFilter(
        ElapsedTransactionFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {

        List<ElapsedTransactionProjection> allData = reportingRepository.getElapsedTransaction(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<ElapsedTransactionProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<ElapsedTransactionProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<ElapsedTransactionProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
}
