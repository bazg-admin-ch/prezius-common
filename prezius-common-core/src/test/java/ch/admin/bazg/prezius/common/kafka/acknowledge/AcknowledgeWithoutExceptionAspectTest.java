package ch.admin.bazg.prezius.common.kafka.acknowledge;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.kafka.support.Acknowledgment;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AcknowledgeWithoutExceptionAspectTest {

    private final ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
    private final Acknowledgment ack = mock(Acknowledgment.class);
    private final AcknowledgeWithoutExceptionProperties properties = new AcknowledgeWithoutExceptionProperties(2147483647);
    private final AcknowledgeWithoutExceptionAspect aspect = new AcknowledgeWithoutExceptionAspect(properties);

    @Test
    void handleAcknowledgeWithoutException() {
        assertThatCode(() -> aspect.handleAcknowledge(joinPoint, null, ack)).doesNotThrowAnyException();
        verify(ack, times(1)).acknowledge();
    }

    @ParameterizedTest
    @ArgumentsSource(ThrowableProvider.class)
    void handleAcknowledgeWithDifferentExceptions(final Throwable throwable) throws Throwable {
        when(joinPoint.proceed()).thenThrow(throwable);
        assertThatThrownBy(() -> aspect.handleAcknowledge(joinPoint, null, ack)).isInstanceOf(throwable.getClass());
        verify(ack, times(0)).acknowledge();
    }

    static class ThrowableProvider implements ArgumentsProvider {

        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(Arguments.of(new Throwable()),
                             Arguments.of(new RuntimeException()),
                             Arguments.of(new Error()),
                             Arguments.of(new NullPointerException()));
        }
    }
}
