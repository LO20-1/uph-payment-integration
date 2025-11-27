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
import valid.uph.webapp.model.dto.projection.EpaymentTransactionProjection;
import valid.uph.webapp.model.request.AdvancedFilterRequest;
import valid.uph.webapp.model.request.EpaymentTransactionFilterRequest;
import valid.uph.webapp.repository.ReportingRepository;
import valid.uph.webapp.service.ReportService;
import valid.uph.webapp.specification.InMemoryFilter;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class EpaymentTransactionService implements ReportService<EpaymentTransactionProjection, EpaymentTransactionFilterRequest>{
    
    private final ReportingRepository reportingRepository;

    @Override
    public Page<EpaymentTransactionProjection> getReport(
        EpaymentTransactionFilterRequest request,
        Pageable pageable
    ) {
        List<EpaymentTransactionProjection> allData = reportingRepository.getEpaymentTransaction(request);

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<EpaymentTransactionProjection> content = allData.subList(start, end);
        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public InputStreamResource export(EpaymentTransactionFilterRequest filterRequest, Pageable pageable) {
        Page<EpaymentTransactionProjection> epaymentData = getReport(filterRequest, pageable);

        List<Map<String, Object>> exportList = epaymentData.getContent().stream().map(item -> {
            Map<String, Object> transactions = new HashMap<>();
            transactions.put("caId", item.getCaId());
            transactions.put("bankDate", item.getBankDate());
            transactions.put("tglBayar", item.getTglBayar());
            transactions.put("jamBayar", item.getJamBayar());
            transactions.put("studentId", item.getStudentId());
            transactions.put("trxTypeId", item.getTrxTypeId());
            transactions.put("emplid", item.getEmplid());
            transactions.put("kdJur", item.getKdJur());
            transactions.put("trxAmount", item.getTrxAmount());
            transactions.put("opcsPaymentAmt", item.getOpcsPaymentAmt());
            transactions.put("spp", item.getSpp());
            transactions.put("bpp", item.getBpp());
            transactions.put("sks", item.getSks());
            transactions.put("fsl", item.getFsl());
            transactions.put("ccl", item.getCcl());
            transactions.put("her", item.getHer());
            transactions.put("seragam", item.getSeragam());
            transactions.put("jas", item.getJas());
            transactions.put("lab", item.getLab());
            transactions.put("mis", item.getMis());
            transactions.put("tby", item.getTby());
            transactions.put("lbh", item.getLbh());
            transactions.put("fee", item.getFee());
            transactions.put("ebk", item.getEbk());
            transactions.put("other", item.getOther());
            transactions.put("jumlah", item.getJumlah());
            return transactions;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("transactions", exportList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(new ClassPathResource("template/reporting/EpaymentTransactionTemplate.xlsx").getInputStream())
                    .build()
                    .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public InputStreamResource export(Page<EpaymentTransactionProjection> epaymentData) {
        List<Map<String, Object>> exportList = epaymentData.getContent().stream().map(item -> {
            Map<String, Object> transactions = new HashMap<>();
            transactions.put("caId", item.getCaId());
            transactions.put("bankDate", item.getBankDate());
            transactions.put("tglBayar", item.getTglBayar());
            transactions.put("jamBayar", item.getJamBayar());
            transactions.put("studentId", item.getStudentId());
            transactions.put("trxTypeId", item.getTrxTypeId());
            transactions.put("emplid", item.getEmplid());
            transactions.put("kdJur", item.getKdJur());
            transactions.put("trxAmount", item.getTrxAmount());
            transactions.put("opcsPaymentAmt", item.getOpcsPaymentAmt());
            transactions.put("spp", item.getSpp());
            transactions.put("bpp", item.getBpp());
            transactions.put("sks", item.getSks());
            transactions.put("fsl", item.getFsl());
            transactions.put("ccl", item.getCcl());
            transactions.put("her", item.getHer());
            transactions.put("seragam", item.getSeragam());
            transactions.put("jas", item.getJas());
            transactions.put("lab", item.getLab());
            transactions.put("mis", item.getMis());
            transactions.put("tby", item.getTby());
            transactions.put("lbh", item.getLbh());
            transactions.put("fee", item.getFee());
            transactions.put("ebk", item.getEbk());
            transactions.put("other", item.getOther());
            transactions.put("jumlah", item.getJumlah());
            return transactions;
        }).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("transactions", exportList);

        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(new ClassPathResource("template/reporting/EpaymentTransactionTemplate.xlsx").getInputStream())
                    .build()
                    .fill(data, jxlsOutput);

            return new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Page<EpaymentTransactionProjection> getReportAdvacedFilter(
        EpaymentTransactionFilterRequest request,
        AdvancedFilterRequest advancedFilterRequest, 
        Pageable pageable
    ) {
        List<EpaymentTransactionProjection> allData = reportingRepository.getEpaymentTransaction(request);

        if (!advancedFilterRequest.getFilters().isEmpty()) {
            InMemoryFilter<EpaymentTransactionProjection> filter = new InMemoryFilter<>(advancedFilterRequest.getFilters());
            Predicate<EpaymentTransactionProjection> predicate = filter.buildPredicate();
            allData = allData.stream().filter(predicate).toList();
        }

        int total = allData.size();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), total);

        List<EpaymentTransactionProjection> content = allData.subList(start, end);
        return new PageImpl<>(content, pageable, total);
    }

}
