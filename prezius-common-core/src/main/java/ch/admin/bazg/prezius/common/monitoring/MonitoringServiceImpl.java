package ch.admin.bazg.prezius.common.monitoring;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

@Slf4j
@Component
@RequiredArgsConstructor
class MonitoringServiceImpl implements MonitoringService {

    protected final Set<String> counters = ConcurrentHashMap.newKeySet();
    protected final Set<String> timers = ConcurrentHashMap.newKeySet();

    private final MeterRegistry meterRegistry;
    private final MonitoringProperties properties;

    @Override
    public void incrementCounter(final String name) {
        this.addCounterIfAbsent(name);
        this.meterRegistry.counter(name).increment();
        log.trace("Incremented counter: {}", name);
    }

    @Override
    public void decrementCounter(final String name) {
        this.addCounterIfAbsent(name);
        this.meterRegistry.counter(name).increment(-1);
        log.trace("Decremented counter: {}", name);
    }

    @Override
    public <T> T measureDuration(final String name, final Supplier<T> func) {
        this.addTimerIfAbsent(name);
        final T result = this.meterRegistry.timer(name).record(func);
        log.trace("Measured duration: {}", name);
        return result;
    }

    @Override
    public void measureDuration(final String name, final Runnable runnable) {
        this.addTimerIfAbsent(name);
        this.meterRegistry.timer(name).record(runnable);
        log.trace("Measured duration: {}", name);
    }

    @Override
    public void measureDuration(final String name, final Duration duration) {
        this.addTimerIfAbsent(name);
        this.meterRegistry.timer(name).record(duration);
        log.trace("Measured duration: {}", name);
    }

    private void addCounterIfAbsent(final String name) {
        if (this.counters.contains(name)) { return; }

        Counter.builder(name).register(this.meterRegistry);
        this.counters.add(name);
        log.info("Registered new counter: {}", name);
    }

    private void addTimerIfAbsent(final String name) {
        if (this.timers.contains(name)) { return; }

        Timer.builder(name)
             .publishPercentiles(this.properties.percentiles())
             .distributionStatisticExpiry(Duration.ofSeconds(properties.statisticExpiry()))
             .publishPercentileHistogram()
             .register(meterRegistry);
        this.timers.add(name);
        log.info("Registered new timer: {}", name);
    }
}
