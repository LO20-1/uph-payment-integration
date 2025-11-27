package valid.uph.webapp.service;

import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SetupService<T, R, I> {
    Page<T> findAll(Pageable pageable);
    Page<T> findFiltered(R filterRequest, Pageable pageable);
    T findById(I id);
    T save(T object);
    void delete(I id);
    InputStreamResource export(R filterRequest, Pageable pageable);
}
