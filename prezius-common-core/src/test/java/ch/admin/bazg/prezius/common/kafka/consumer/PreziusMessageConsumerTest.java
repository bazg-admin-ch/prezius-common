package ch.admin.bazg.prezius.common.kafka.consumer;

import ch.admin.bazg.prezius.common.exceptions.MessageProcessingException;
import ch.admin.bazg.prezius.common.exceptions.PreziusAccessDeniedException;
import ch.admin.bazg.prezius.common.exceptions.PreziusBusinessLogicException;
import ch.admin.bazg.prezius.common.exceptions.PreziusNotFoundException;
import ch.admin.bazg.prezius.common.exceptions.PreziusValidationException;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.AvroMessageIdentity;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerExceptionInformation;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.support.Acknowledgment;

import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PreziusMessageConsumerTest {

    private final PreziusMessageConsumer preziusMessageConsumer = new PreziusMessageConsumer();

    @Mock
    private Acknowledgment acknowledgment;
    @Mock
    private AvroMessage avroMessage;
    @Mock
    private AvroMessageIdentity avroMessageIdentity;

    @BeforeEach
    void setUp() {
        when(avroMessage.getIdentity()).thenReturn(avroMessageIdentity);
        when(avroMessageIdentity.getId()).thenReturn(UUID.randomUUID().toString());
    }

    @Test
    void whenNoExceptionIsThrown_thenAcknowledgeMessage() {
        preziusMessageConsumer.consumeWithErrorHandling(avroMessage -> {}, avroMessage, acknowledgment);

        verify(acknowledgment).acknowledge();
    }

    @Test
    void whenPreziusAccessDeniedExceptionIsThrown_thenThrowPermanentMessageProcessingException() {
        final Runnable runnableThrowsAccessDeniedException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new PreziusAccessDeniedException("my message") {
                @Override
                public String getMessage() {
                    return super.getMessage();
                }
            };
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsAccessDeniedException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.PERMANENT);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenPreziusNotFoundExceptionIsThrown_thenThrowPermanentMessageProcessingException() {
        final Runnable runnableThrowsNotFoundException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new PreziusNotFoundException("my message");
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsNotFoundException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.PERMANENT);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenPreziusValidationExceptionIsThrown_thenThrowPermanentMessageProcessingException() {
        final Runnable runnableThrowsValidationException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new PreziusValidationException("my message");
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsValidationException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.PERMANENT);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenPreziusBusinessLogicExceptionIsThrown_thenThrowPermanentMessageProcessingException() {
        final Runnable runnableThrowsBusinessLogicException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new PreziusBusinessLogicException("my message") {
                @Override
                public String getMessage() {
                    return super.getMessage();
                }
            };
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsBusinessLogicException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.PERMANENT);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenConstraintViolationException_thenThrowPermanentMessageProcessingException() {
        final Runnable runnableThrowsNotFoundException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new ConstraintViolationException("", Set.of());
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsNotFoundException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.PERMANENT);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenAnyRuntimeExceptionIsThrown_thenThrowTemporaryMessageProcessingException() {
        final Runnable runnableThrowsNotFoundException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw new RuntimeException();
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsNotFoundException::run);
        assertThat(exception.getTemporality()).isEqualTo(MessageHandlerExceptionInformation.Temporality.TEMPORARY);
        verify(acknowledgment, never()).acknowledge();
    }

    @Test
    void whenMessageProcessingExceptionIsThrown_thenRethrowMessageProcessingException() {
        final var messageProcessingException = new MessageProcessingException("my message", MessageHandlerExceptionInformation.Temporality.TEMPORARY);
        final Runnable runnableThrowsNotFoundException = () -> preziusMessageConsumer.consumeWithErrorHandling(message -> {
            throw messageProcessingException;
        }, avroMessage, acknowledgment);

        final var exception = assertThrows(MessageProcessingException.class, runnableThrowsNotFoundException::run);
        assertThat(exception).isEqualTo(messageProcessingException);
        verify(acknowledgment, never()).acknowledge();
    }

}