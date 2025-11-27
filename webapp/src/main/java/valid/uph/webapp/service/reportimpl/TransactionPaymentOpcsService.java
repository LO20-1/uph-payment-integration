package valid.uph.webapp.service.reportimpl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class TransactionPaymentOpcsService implements ReportService<TransactionPaymentOpcsProjection, TransactionPaymentOpcsFilterRequest>{

    private final ReportingRepository reportingRepository;

    @Override
    public Page<TransactionPaymentOpcsProjection> getReport(
        TransactionPaymentOpcsFilterRequest request,
        Pageable pageable
    ) {
        List<TransactionPaymentOpcsProjection> allData = reportingRepository.getTransactionPaymentOpcs(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionPaymentOpcsProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(TransactionPaymentOpcsFilterRequest filterRequest, Pageable pageable) {
        Page<TransactionPaymentOpcsProjection> page = getReport(filterRequest, pageable);
        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> dataList = page.getContent().stream().map(p -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("caId", p.getCaId());
            map.put("paymentDate", p.getPaymentDate() != null ? p.getPaymentDate().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("studentId", p.getStudentId());
            map.put("emplid", p.getEmplid());
            map.put("kdJur", p.getKdJur());
            map.put("jurusan", p.getJurusan());
            map.put("admitTerm", p.getAdmitTerm());
            map.put("trxAmount", p.getTrxAmount());
            map.put("spp", p.getSpp());
            map.put("bpp", p.getBpp());
            map.put("sks", p.getSks());
            map.put("fsl", p.getFsl());
            map.put("ccl", p.getCcl());
            map.put("her", p.getHer());
            map.put("seragam", p.getSeragam());
            map.put("jas", p.getJas());
            map.put("lab", p.getLab());
            map.put("mis", p.getMis());
            map.put("tby", p.getTby());
            map.put("lbh", p.getLbh());
            map.put("other", p.getOther());
            map.put("jumlah", p.getJumlah());
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("opcsPayments", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/OpcsPaymentTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<TransactionPaymentOpcsProjection> page) {
        String dateFormat = "dd-MM-yyyy HH:mm:ss";

        List<Map<String, Object>> dataList = page.getContent().stream().map(p -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("caId", p.getCaId());
            map.put("paymentDate", p.getPaymentDate() != null ? p.getPaymentDate().format(DateTimeFormatter.ofPattern(dateFormat)) : null);
            map.put("studentId", p.getStudentId());
            map.put("emplid", p.getEmplid());
            map.put("kdJur", p.getKdJur());
            map.put("jurusan", p.getJurusan());
            map.put("admitTerm", p.getAdmitTerm());
            map.put("trxAmount", p.getTrxAmount());
            map.put("spp", p.getSpp());
            map.put("bpp", p.getBpp());
            map.put("sks", p.getSks());
            map.put("fsl", p.getFsl());
            map.put("ccl", p.getCcl());
            map.put("her", p.getHer());
            map.put("seragam", p.getSeragam());
            map.put("jas", p.getJas());
            map.put("lab", p.getLab());
            map.put("mis", p.getMis());
            map.put("tby", p.getTby());
            map.put("lbh", p.getLbh());
            map.put("other", p.getOther());
            map.put("jumlah", p.getJumlah());
            return map;
        }).toList();

        Map<String, Object> context = new HashMap<>();
        context.put("opcsPayments", dataList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/OpcsPaymentTemplate.xlsx").getInputStream())
                .build().fill(context, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Page<TransactionPaymentOpcsProjection> getReportAdvacedFilter(
        TransactionPaymentOpcsFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {

        List<TransactionPaymentOpcsProjection> allData = reportingRepository.getTransactionPaymentOpcs(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<TransactionPaymentOpcsProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<TransactionPaymentOpcsProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionPaymentOpcsProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
}
