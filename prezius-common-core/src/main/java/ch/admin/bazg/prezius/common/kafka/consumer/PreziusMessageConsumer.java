package ch.admin.bazg.prezius.common.kafka.consumer;

import ch.admin.bazg.prezius.common.exceptions.MessageProcessingException;
import ch.admin.bazg.prezius.common.exceptions.PreziusAccessDeniedException;
import ch.admin.bazg.prezius.common.exceptions.PreziusBusinessLogicException;
import ch.admin.bazg.prezius.common.exceptions.PreziusNotFoundException;
import ch.admin.bazg.prezius.common.exceptions.PreziusValidationException;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerExceptionInformation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Consumer;

@Component
@Slf4j
public class PreziusMessageConsumer {

    /**
     *
     * @param consumerHandler - handler that calls the correct KafkaAdapter
     * @param avroMessage - AvroEvent or AvroCommand
     * @param acknowledgment - Kafka Acknowledgement
     */
    public void consumeWithErrorHandling(
            final Consumer<AvroMessage> consumerHandler,
            final AvroMessage avroMessage,
            final Acknowledgment acknowledgment) {
        try {
            consumerHandler.accept(avroMessage);
            acknowledgment.acknowledge();
            this.logConsumedMessage(avroMessage);
        } catch (final MessageProcessingException ex) {
            this.logErrorMessage(ex, avroMessage);
            throw ex;
        } catch (final Exception ex) {
            this.logErrorMessage(ex, avroMessage);
            this.throwMessageProcessingException(ex);
        }

    }

    private void throwMessageProcessingException(final Exception thrownException) {
        final MessageHandlerExceptionInformation.Temporality temporality = this.isPermanentException(thrownException)
                ? MessageHandlerExceptionInformation.Temporality.PERMANENT
                : MessageHandlerExceptionInformation.Temporality.TEMPORARY;
        throw new MessageProcessingException(thrownException.getMessage(), temporality, thrownException);
    }

    private boolean isPermanentException(final Exception thrownException) {
        return getPermanentExceptions().stream()
                                   .anyMatch(ex -> ex.isAssignableFrom(thrownException.getClass()));
    }

    private void logConsumedMessage(final AvroMessage avroMessage) {
        log.info("Consuming {}: {}.",
                 avroMessage.getClass().getSimpleName(),
                 avroMessage.getIdentity().getId());
    }

    private void logErrorMessage(final Exception originalException, final AvroMessage avroMessage) {
        log.info("Error in consuming {} with id {}: {} - {}",
                 avroMessage.getClass().getSimpleName(),
                 avroMessage.getIdentity().getId(),
                 originalException.getClass().getSimpleName(),
                 originalException.getMessage());
    }

    /**
     * Can be overriden to provide a custom class of permanent exceptions
     * @return list of permanent exception
     */
    protected List<Class<? extends Exception>> getPermanentExceptions() {
        return List.of(
                PreziusAccessDeniedException.class,
                PreziusNotFoundException.class,
                PreziusValidationException.class,
                PreziusBusinessLogicException.class,
                ConstraintViolationException.class
               );
    }

}