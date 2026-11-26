package ch.admin.bazg.prezius.common.monitoring;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.util.Arrays;

import static java.time.temporal.ChronoUnit.MILLIS;

@Aspect
@Component
@RequiredArgsConstructor
public class MonitoringAspect implements Ordered {

    private final MonitoringService monitoringService;
    private final MonitoringProperties properties;

    @Around("@annotation(monitor)")
    public Object monitor(final ProceedingJoinPoint joinPoint, final Monitor monitor) throws Throwable {

        this.logCallCount(monitor);

        try {

            long start = System.currentTimeMillis();
            final Object proceed = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            this.logExecutionTime(monitor, executionTime);
            return proceed;

        } catch (final Throwable throwable) {
            this.logExceptionCount(monitor);
            throw throwable;
        }
    }

    @Override
    public int getOrder() {
        return this.properties.adviceOrder();
    }

    private void logCallCount(final Monitor monitor) {
        final String[] callCounterName = monitor.call();
        Arrays.stream(callCounterName)
              .filter(StringUtils::hasText)
              .forEach(this.monitoringService::incrementCounter);
    }

    private void logExceptionCount(final Monitor monitor) {
        final String[] exceptionCounterName = monitor.exception();
        Arrays.stream(exceptionCounterName)
                .filter(StringUtils::hasText)
                .forEach(this.monitoringService::incrementCounter);
    }

    private void logExecutionTime(final Monitor monitor, final long executionTime) {
        final String executionDurationName = monitor.duration();
        if (StringUtils.hasText(executionDurationName)) {
            this.monitoringService.measureDuration(executionDurationName, Duration.of(executionTime, MILLIS));
        }
    }
}
