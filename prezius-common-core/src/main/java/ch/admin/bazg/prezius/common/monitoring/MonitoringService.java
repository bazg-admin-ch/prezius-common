package ch.admin.bazg.prezius.common.monitoring;

import java.time.Duration;
import java.util.function.Supplier;

public interface MonitoringService {

    void incrementCounter(final String name);
    void decrementCounter(final String name);
    <T> T measureDuration(final String name, final Supplier<T> func);
    void measureDuration(final String name, final Runnable runnable);
    void measureDuration(final String name, final Duration duration);
}
