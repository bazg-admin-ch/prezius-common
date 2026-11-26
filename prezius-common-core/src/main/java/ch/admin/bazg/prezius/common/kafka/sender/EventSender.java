package ch.admin.bazg.prezius.common.kafka.sender;

import ch.admin.bazg.prezius.common.exceptions.PreziusRuntimeException;
import ch.admin.bazg.prezius.common.kafka.BaseTopic;
import ch.admin.bit.jeap.domainevent.avro.AvroDomainEvent;
import ch.admin.bit.jeap.messaging.api.MessagePublisher;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.AvroMessageKey;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * The EventSender class is a base class for all senders of domain events.
 * It is essential that a corresponding topic configuration exists.
 *
 * @param <T> the corresponding topic configuration.
 */
// "throws" declarations should not be superfluous
@SuppressWarnings("java:S1130")
@Component
@Slf4j
@RequiredArgsConstructor
public abstract class EventSender<T  extends BaseTopic> implements MessagePublisher<AvroDomainEvent> {

    private static final int SEND_TIMEOUT_SEC = 30;
    private final KafkaTemplate<AvroMessageKey, AvroMessage> kafkaTemplate;
    private final T topicConfiguration;

    private static final String DEFAULT_EXCEPTION_MESSAGE = "Cannot send event.";

    /**
     * This is the default send method as defined in {@link MessagePublisher}. Here it will
     * send out event with a null-key. If you do this the events will be send to a random consumer.
     * This normally works fine but if you have constraints about the order of events you need
     * to use keys.
     * <p>
     * As in our case the key cannot be computed out of the message itself, we need another method
     * (see below) getting additional arguments to compute the key.
     */
    @Override
    public void send(final AvroDomainEvent event) throws PreziusRuntimeException {
        log.debug("Send [{}] event {} with null key.", event.getType().getName(), event);
        // Note this does an asynchronous send. When this fails there is no exception here,
        // we need to add get() to block the call and get the exception.
        try {
            kafkaTemplate.send(topicConfiguration.getTopicName(), event).get(SEND_TIMEOUT_SEC, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new PreziusRuntimeException(DEFAULT_EXCEPTION_MESSAGE, e);
        } catch (ExecutionException e) {
            throw new PreziusRuntimeException(DEFAULT_EXCEPTION_MESSAGE, e);
        } catch (TimeoutException e) {
            throw new PreziusRuntimeException("Timeout while sending event", e);
        }
    }

    /**
     * This is the default send method as defined in {@link MessagePublisher}. Here it will
     * send out event with a null-key. If you do this the events will be send to a random consumer.
     * This normally works fine but if you have constraints about the order of events you need
     * to use keys.
     */
    public void send(final AvroDomainEvent event, AvroMessageKey key) throws PreziusRuntimeException {
        log.debug("Send [{}] event {} with key {}.", event.getType().getName(), event, key);
        // Note this does an asynchronous send. When this fails there is no exception here,
        // we need to add get() to block the call and get the exception.
        try {
            kafkaTemplate.send(topicConfiguration.getTopicName(), key, event).get(SEND_TIMEOUT_SEC, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new PreziusRuntimeException(DEFAULT_EXCEPTION_MESSAGE, e);
        } catch (ExecutionException e) {
            throw new PreziusRuntimeException(DEFAULT_EXCEPTION_MESSAGE, e);
        } catch (TimeoutException e) {
            throw new PreziusRuntimeException("Timeout while sending event", e);
        }
    }
}
