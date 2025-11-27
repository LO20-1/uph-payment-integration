package valid.uph.payment.scheduler;

import jakarta.annotation.PostConstruct;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;
import valid.uph.payment.service.impl.PaymentQueueProcessor;

@Slf4j
@Component
@RequiredArgsConstructor
public class DynamicPaymentScheduler {

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> scheduledFuture;
    private final SystemParameterEpaymentRepository systemParameterEpaymentRepository;
    private final PaymentQueueProcessor paymentQueueProcessor;

    @PostConstruct
    public void startScheduler() {
        long initialDelay = 0L;
        long paymentInterval = systemParameterEpaymentRepository.getPaymentDelay();
        long checkStatusInterval = systemParameterEpaymentRepository.getHitCheckStatusDelay();

        scheduleTask(initialDelay, paymentInterval);
        hitCheckStatusTask(initialDelay, checkStatusInterval);
    }

    public void scheduleTask(long initialDelay, long interval) {
        scheduledFuture = scheduler.scheduleAtFixedRate(() -> {
            try {
                paymentQueueProcessor.processPaymentQueue();
                paymentQueueProcessor.processDokuQueue();
            } catch (Exception e) {
                log.info("Error while excuting payment scheduling: {}", e.getMessage());
            }
        }, initialDelay, interval, TimeUnit.MILLISECONDS);
    }

    public void hitCheckStatusTask(long initialDelay, long interval) {
        scheduledFuture = scheduler.scheduleAtFixedRate(() -> {
            try {
                // paymentQueueProcessor.processHitCheckStatus();
            } catch (Exception e) {
                log.info("Error while excuting check-status scheduling: {}", e.getMessage());
            }
        }, initialDelay, interval, TimeUnit.MILLISECONDS);
    }

    // Optional: call this if interval is updated at runtime
    public void updateSchedule() {
        long newInterval = systemParameterEpaymentRepository.getPaymentDelay();
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        scheduleTask(0L, newInterval);
    }
}
