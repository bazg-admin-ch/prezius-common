package ch.admin.bazg.prezius.common.kafka.acknowledge;

import ch.admin.bit.jeap.messaging.model.Message;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class AcknowledgeWithoutExceptionAspect implements Ordered {

    private final AcknowledgeWithoutExceptionProperties properties;

    @Around(value = "@annotation(ch.admin.bazg.prezius.common.kafka.acknowledge.AcknowledgeWithoutException) && args(message, ack,..)", argNames = "joinPoint,message,ack")
    public Object handleAcknowledge(final ProceedingJoinPoint joinPoint, final Message message, final Acknowledgment ack) throws Throwable {
        final Object proceed = joinPoint.proceed();
        ack.acknowledge();
        return proceed;
    }


    @Override
    public int getOrder() {
        return properties.adviceOrder();
    }
}
