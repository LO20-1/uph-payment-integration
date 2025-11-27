package valid.uph.webapp.service.reportimpl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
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
import valid.uph.webapp.model.dto.projection.EpaymentTransactionGlProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.EpaymentTransactionFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class EpaymentTransactionGlService implements ReportService<EpaymentTransactionGlProjection, EpaymentTransactionFilterRequest>{
    
    private final ReportingRepository reportingRepository;

    @Override
    public Page<EpaymentTransactionGlProjection> getReport(
        EpaymentTransactionFilterRequest request,
        Pageable pageable
    ) {
        List<EpaymentTransactionGlProjection> allData = reportingRepository.getEpaymentTransactionGl(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<EpaymentTransactionGlProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(EpaymentTransactionFilterRequest filterRequest, Pageable pageable) {
        Page<EpaymentTransactionGlProjection> epaymentData = getReport(filterRequest, pageable);

        List<Map<String, Object>> exportList = epaymentData.getContent().stream().map(item -> {
            Map<String, Object> row = new HashMap<>();
            row.put("caId", item.getCaId());
            row.put("bankDate", item.getBankDate());
            row.put("tglBayar", item.getTglBayar());
            row.put("jamBayar", item.getJamBayar());
            row.put("studentId", item.getStudentId());
            row.put("trxTypeId", item.getTrxTypeId());
            row.put("emplid", item.getEmplid());
            row.put("kdJur", item.getKdJur());
            row.put("trxAmount", item.getTrxAmount());
            row.put("opcsPaymentAmt", item.getOpcsPaymentAmt());
            row.put("spp", item.getSpp());
            row.put("bpp", item.getBpp());
            row.put("sks", item.getSks());
            row.put("fsl", item.getFsl());
            row.put("ccl", item.getCcl());
            row.put("her", item.getHer());
            row.put("seragam", item.getSeragam());
            row.put("jas", item.getJas());
            row.put("lab", item.getLab());
            row.put("mis", item.getMis());
            row.put("tby", item.getTby());
            row.put("lbh", item.getLbh());
            row.put("fee", item.getFee());
            row.put("ebk", item.getEbk());
            row.put("other", item.getOther());
            row.put("jumlah", item.getJumlah());
            return row;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("transactions", exportList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(new ClassPathResource("template/reporting/EpaymentTransactionGlExportTemplate.xlsx").getInputStream())
                    .build()
                    .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<EpaymentTransactionGlProjection> epaymentData) {
        List<Map<String, Object>> exportList = epaymentData.getContent().stream().map(item -> {
            Map<String, Object> row = new HashMap<>();
            row.put("caId", item.getCaId());
            row.put("bankDate", item.getBankDate());
            row.put("tglBayar", item.getTglBayar());
            row.put("jamBayar", item.getJamBayar());
            row.put("studentId", item.getStudentId());
            row.put("trxTypeId", item.getTrxTypeId());
            row.put("emplid", item.getEmplid());
            row.put("kdJur", item.getKdJur());
            row.put("trxAmount", item.getTrxAmount());
            row.put("opcsPaymentAmt", item.getOpcsPaymentAmt());
            row.put("spp", item.getSpp());
            row.put("bpp", item.getBpp());
            row.put("sks", item.getSks());
            row.put("fsl", item.getFsl());
            row.put("ccl", item.getCcl());
            row.put("her", item.getHer());
            row.put("seragam", item.getSeragam());
            row.put("jas", item.getJas());
            row.put("lab", item.getLab());
            row.put("mis", item.getMis());
            row.put("tby", item.getTby());
            row.put("lbh", item.getLbh());
            row.put("fee", item.getFee());
            row.put("ebk", item.getEbk());
            row.put("other", item.getOther());
            row.put("jumlah", item.getJumlah());
            return row;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("transactions", exportList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(new ClassPathResource("template/reporting/EpaymentTransactionGlTemplate.xlsx").getInputStream())
                    .build()
                    .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Page<EpaymentTransactionGlProjection> getReportAdvacedFilter(
        EpaymentTransactionFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest, 
        Pageable pageable
    ) {
        List<EpaymentTransactionGlProjection> allData = reportingRepository.getEpaymentTransactionGl(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<EpaymentTransactionGlProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<EpaymentTransactionGlProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<EpaymentTransactionGlProjection> content = allData.subList(start, end);

        return new PageImpl<>(content, pageable, total);
    }
}
