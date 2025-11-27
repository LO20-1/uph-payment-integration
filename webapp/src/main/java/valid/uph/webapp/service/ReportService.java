package valid.uph.webapp.service;

import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReportService<P, R>{
    Page<P> getReport(R request, Pageable pageable);
    InputStreamResource export(R filterRequest, Pageable pageable);
}
