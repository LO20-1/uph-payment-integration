package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.CreditBalance;
import valid.uph.payment.repository.CreditBalanceRepository;

@Service
@RequiredArgsConstructor
public class CreditBalanceService {

    private static final Logger logger = LoggerFactory.getLogger(CreditBalanceService.class);
    private final CreditBalanceRepository creditBalanceRepository;

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void saveCreditBalance(List<CreditBalance> creditBalances) {
        creditBalanceRepository.saveAll(creditBalances);
    }

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void deleteCreditBalance(List<CreditBalance> creditBalances) {
        creditBalanceRepository.deleteAll(creditBalances);
    }
}
