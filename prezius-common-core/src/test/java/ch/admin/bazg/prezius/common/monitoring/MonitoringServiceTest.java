package ch.admin.bazg.prezius.common.monitoring;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Duration;
import java.util.List;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import static java.time.temporal.ChronoUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;

class MonitoringServiceTest {

    private final MeterRegistry meterRegistry = new SimpleMeterRegistry();
    private final MonitoringProperties properties = new MonitoringProperties(
            2147483647,
            new double[] {0.5, 0.9, 0.95, 0.99},
            86400
    );
    private MonitoringServiceImpl monitoringService;

    @BeforeEach
    void setup() {
        this.monitoringService = new MonitoringServiceImpl(meterRegistry, properties);
    }

    @ParameterizedTest(name = "Number of increments: {0}")
    @MethodSource("provideIncrements")
    void incrementCounter(final long numberOfIncrements) {
        String counterName = "counter";

        LongStream.range(0, numberOfIncrements).forEach(l -> this.monitoringService.incrementCounter(counterName));

        assertThat(this.monitoringService.counters).contains(counterName);
        assertThat(this.meterRegistry.get(counterName)).isNotNull();
        assertThat(this.meterRegistry.get(counterName).counter().count()).isEqualTo(numberOfIncrements);
    }

    private static Stream<Arguments> provideIncrements() {
        return Stream.of(
                Arguments.of(1L),
                Arguments.of(100L),
                Arguments.of(100000L)
                        );
    }

    @ParameterizedTest(name = "Number of decrements: {0}")
    @MethodSource("provideDecrements")
    void decrementCounter(final Long numberOfDecrements) {
        String counterName = "counter";

        LongStream.range(0, numberOfDecrements).forEach(l -> this.monitoringService.decrementCounter(counterName));

        assertThat(this.monitoringService.counters).contains(counterName);
        assertThat(this.meterRegistry.get(counterName)).isNotNull();
        assertThat(this.meterRegistry.get(counterName).counter().count()).isEqualTo(-1*numberOfDecrements);
    }

    private static Stream<Arguments> provideDecrements() {
        return Stream.of(
                Arguments.of(1L),
                Arguments.of(100L),
                Arguments.of(100000L)
                        );
    }

    @Test
    void combinedIncrementAndDecrement() {
        String counterName = "counter";

        this.monitoringService.incrementCounter(counterName);
        this.monitoringService.incrementCounter(counterName);

        assertThat(this.monitoringService.counters).contains(counterName);
        assertThat(this.meterRegistry.get(counterName)).isNotNull();
        assertThat(this.meterRegistry.get(counterName).counter().count()).isEqualTo(2);

        this.monitoringService.decrementCounter(counterName);
        this.monitoringService.decrementCounter(counterName);

        assertThat(this.monitoringService.counters).contains(counterName);
        assertThat(this.meterRegistry.get(counterName)).isNotNull();
        assertThat(this.meterRegistry.get(counterName).counter().count()).isZero();
    }

    @Test
    void multipleCounters() {
        List<String> counterNames = List.of("A", "B", "C", "D");

        counterNames.forEach(name -> this.monitoringService.incrementCounter(name));

        assertThat(this.monitoringService.counters).hasSize(counterNames.size());
        assertThat(this.monitoringService.counters).contains(counterNames.toArray(String[]::new));
        counterNames.forEach(name -> assertThat(this.meterRegistry.get(name).counter().count()).isOne());
    }

    @Test
    void measureDurationSupplier() {
        String timerName = "timer";

        this.monitoringService.measureDuration(timerName, () -> "long running task");

        assertThat(this.monitoringService.timers).contains(timerName);
        assertThat(this.meterRegistry.get(timerName)).isNotNull();
        assertThat(this.meterRegistry.get(timerName).timers()).isNotNull();
    }

    @Test
    void measureDurationRunnable() {
        String timerName = "timer";

        this.monitoringService.measureDuration(timerName, () -> {});

        assertThat(this.monitoringService.timers).contains(timerName);
        assertThat(this.meterRegistry.get(timerName)).isNotNull();
        assertThat(this.meterRegistry.get(timerName).timers()).isNotNull();
    }

    @Test
    void measureDurationWithDuration() {
        String timerName = "timer";

        this.monitoringService.measureDuration(timerName, Duration.of(1, SECONDS));

        assertThat(this.monitoringService.timers).contains(timerName);
        assertThat(this.meterRegistry.get(timerName)).isNotNull();
        assertThat(this.meterRegistry.get(timerName).timers()).isNotNull();
    }
}
