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
import valid.uph.webapp.model.dto.projection.SearchByStudentProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.SearchByStudentFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class StudentTransactionService implements ReportService<SearchByStudentProjection, SearchByStudentFilterRequest> {

    private final ReportingRepository reportingRepository;

    @Override
    public Page<SearchByStudentProjection> getReport(SearchByStudentFilterRequest request, Pageable pageable) {
        List<SearchByStudentProjection> allData = reportingRepository.getStudentTransaction(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<SearchByStudentProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(SearchByStudentFilterRequest filterRequest, Pageable pageable) {
        
        Page<SearchByStudentProjection> projections = getReport(filterRequest, pageable);

        List<Map<String, Object>> dataList = projections.stream().map(p -> {
            Map<String, Object> row = new HashMap<>();
            row.put("studentId", p.getStudentId());
            row.put("trxType", p.getTrxType());
            row.put("trxDate", p.getTrxDate() != null ?
                p.getTrxDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) : null);
            row.put("status", p.getStatus());
            row.put("trxAmount", p.getTrxAmount());
            row.put("bank", p.getBank());
            row.put("description", p.getDescription());
            return row;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("studentTransactions", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/SearchByStudentTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);
            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<SearchByStudentProjection> projections) {
        List<Map<String, Object>> dataList = projections.stream().map(p -> {
            Map<String, Object> row = new HashMap<>();
            row.put("studentId", p.getStudentId());
            row.put("trxType", p.getTrxType());
            row.put("trxDate", p.getTrxDate() != null ?
                p.getTrxDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) : null);
            row.put("status", p.getStatus());
            row.put("trxAmount", p.getTrxAmount());
            row.put("bank", p.getBank());
            row.put("description", p.getDescription());
            return row;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("studentTransactions", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/Reporting/SearchByStudentTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);
            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Page<SearchByStudentProjection> getReportAdvacedFilter(
        SearchByStudentFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<SearchByStudentProjection> allData = reportingRepository.getStudentTransaction(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<SearchByStudentProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<SearchByStudentProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<SearchByStudentProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
}
