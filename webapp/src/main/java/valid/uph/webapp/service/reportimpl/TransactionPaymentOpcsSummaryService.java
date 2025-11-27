package valid.uph.webapp.service.reportimpl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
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
import valid.uph.webapp.model.dto.projection.TransactionPaymentOpcsSummaryProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.TransactionPaymentOpcsSummaryFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class TransactionPaymentOpcsSummaryService implements ReportService<TransactionPaymentOpcsSummaryProjection, TransactionPaymentOpcsSummaryFilterRequest>{

    private final ReportingRepository reportingRepository;

    @Override
    public Page<TransactionPaymentOpcsSummaryProjection> getReport(
        TransactionPaymentOpcsSummaryFilterRequest request,
        Pageable pageable
    ) {
        List<TransactionPaymentOpcsSummaryProjection> allData = reportingRepository.getTransactionPaymentOpcsSumarry(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionPaymentOpcsSummaryProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(TransactionPaymentOpcsSummaryFilterRequest filterRequest, Pageable pageable) {

        Page<TransactionPaymentOpcsSummaryProjection> projections = getReport(filterRequest, pageable);

        List<Map<String, Object>> list = projections.getContent().stream().map(p -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("INSTITUTION", p.getInstitution());
            m.put("BANK_ACC", p.getBankAcc());
            m.put("PAYMENT_AMT", p.getPaymentAmt());
            m.put("REFUND", p.getRefund());
            m.put("NET_PAYMENT", p.getNetPayment());
            m.put("JUMLAH", p.getJumlah());
            m.put("SELISIH", p.getSelisih());
            m.put("SPP", p.getSpp());
            m.put("SSF", p.getSsf());
            m.put("BPP", p.getBpp());
            m.put("TUI", p.getTui());
            m.put("SKS", p.getSks());
            m.put("STO", p.getSto());
            m.put("LAB", p.getLab());
            m.put("JAS", p.getJas());
            m.put("HER", p.getHer());
            m.put("LAF", p.getLaf());
            m.put("ADM", p.getAdm());
            m.put("DENDA", p.getDenda());
            m.put("PINDAH", p.getPindah());
            m.put("SIDANG", p.getSidang());
            m.put("WISUDA", p.getWisuda());
            m.put("OTH_INCOME", p.getOthIncome());
            m.put("EXCESS", p.getExcess());
            return m;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("summary", list);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/OpcsPaymentSummaryTemplate.xlsx").getInputStream())
                .build().fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<TransactionPaymentOpcsSummaryProjection> projections) {
        List<Map<String, Object>> list = projections.getContent().stream().map(p -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("INSTITUTION", p.getInstitution());
            m.put("BANK_ACC", p.getBankAcc());
            m.put("PAYMENT_AMT", p.getPaymentAmt());
            m.put("REFUND", p.getRefund());
            m.put("NET_PAYMENT", p.getNetPayment());
            m.put("JUMLAH", p.getJumlah());
            m.put("SELISIH", p.getSelisih());
            m.put("SPP", p.getSpp());
            m.put("SSF", p.getSsf());
            m.put("BPP", p.getBpp());
            m.put("TUI", p.getTui());
            m.put("SKS", p.getSks());
            m.put("STO", p.getSto());
            m.put("LAB", p.getLab());
            m.put("JAS", p.getJas());
            m.put("HER", p.getHer());
            m.put("LAF", p.getLaf());
            m.put("ADM", p.getAdm());
            m.put("DENDA", p.getDenda());
            m.put("PINDAH", p.getPindah());
            m.put("SIDANG", p.getSidang());
            m.put("WISUDA", p.getWisuda());
            m.put("OTH_INCOME", p.getOthIncome());
            m.put("EXCESS", p.getExcess());
            return m;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("summary", list);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                .withTemplate(new ClassPathResource("template/reporting/OpcsPaymentSummaryTemplate.xlsx").getInputStream())
                .build().fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Page<TransactionPaymentOpcsSummaryProjection> getReportAdvacedFilter(
        TransactionPaymentOpcsSummaryFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest,
        Pageable pageable
    ) {
        List<TransactionPaymentOpcsSummaryProjection> allData = reportingRepository.getTransactionPaymentOpcsSumarry(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<TransactionPaymentOpcsSummaryProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<TransactionPaymentOpcsSummaryProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<TransactionPaymentOpcsSummaryProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
    
}
