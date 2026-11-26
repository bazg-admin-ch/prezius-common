package ch.admin.bazg.prezius.common.kafka.idempotence;

import ch.admin.bit.jeap.messaging.model.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class WithIdempotenceContextAspect implements Ordered {

    private final IdempotenceContextHolderImpl idempotenceContextHolder;
    private final WithIdempotenceContextProperties properties;

    @Before("@annotation(ch.admin.bazg.prezius.common.kafka.idempotence.WithIdempotenceContext) && args(message,..)")
    public void setIdempotenceId(final Message message) {
        String idempotenceId = message.getIdentity().getIdempotenceId();
        this.idempotenceContextHolder.setIdempotenceId(idempotenceId);
        log.debug("Set idempotenceId: {}.", idempotenceId);
    }

    @After("@annotation(ch.admin.bazg.prezius.common.kafka.idempotence.WithIdempotenceContext) && args(message,..)")
    public void removeIdempotenceId(final Message message) {
        final String idempotenceId = this.idempotenceContextHolder.getIdempotenceId();
        this.idempotenceContextHolder.removeIdempotenceId();
        log.debug("Removed idempotenceId: {}.", idempotenceId);
    }

    @Override
    public int getOrder() {
        return properties.adviceOrder();
    }
}
