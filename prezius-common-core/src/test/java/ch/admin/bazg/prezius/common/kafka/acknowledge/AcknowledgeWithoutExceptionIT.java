package ch.admin.bazg.prezius.common.kafka.acknowledge;

import ch.admin.bit.jeap.messaging.model.Message;
import ch.admin.bit.jeap.messaging.model.MessageType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.kafka.support.Acknowledgment;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
class AcknowledgeWithoutExceptionIT {

    @Configuration
    @Import(AcknowledgeWithoutExceptionConfig.class)
    static class TestConfig {

        @Bean
        public MessageListener messageListener() {
            return new MessageListener();
        }

    }

    static class MessageListener {

        @AcknowledgeWithoutException
        public void receive(final Message message, final Acknowledgment ack) {
            message.getType();
        }

    }

    @Autowired
    private MessageListener messageListener;

    private final Acknowledgment ack = mock(Acknowledgment.class);

    @Test
    void handleAcknowledgeWithoutException() {
        final Message msg = mock(Message.class);
        when(msg.getType()).thenReturn(mock(MessageType.class));
        assertThatCode(() -> messageListener.receive(msg, ack)).doesNotThrowAnyException();
        verify(ack, times(1)).acknowledge();
    }

    @ParameterizedTest
    @ArgumentsSource(ThrowableProvider.class)
    void handleAcknowledgeWithDifferentExceptions(final Throwable throwable) {
        final Message msg = mock(Message.class);
        when(msg.getType()).thenThrow(throwable);
        assertThatThrownBy(() -> messageListener.receive(msg, ack));
        verify(ack, times(0)).acknowledge();
    }

    static class ThrowableProvider implements ArgumentsProvider {

        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(Arguments.of(new RuntimeException()),
                             Arguments.of(new Error()),
                             Arguments.of(new NullPointerException()));
        }
    }
}
