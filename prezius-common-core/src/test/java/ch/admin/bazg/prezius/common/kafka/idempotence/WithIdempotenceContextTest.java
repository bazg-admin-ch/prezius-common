package ch.admin.bazg.prezius.common.kafka.idempotence;

import ch.admin.bit.jeap.messaging.model.Message;
import ch.admin.bit.jeap.messaging.model.MessageIdentity;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@SpringBootTest
class WithIdempotenceContextTest {

    @Configuration
    @Import(WithIdempotenceContextConfig.class)
    static class TestConfig {

        @Bean
        public MyMessageReceiverWithIdempotenceContext myMessageReceiverWithIdempotenceContext(final IdempotenceContextHolder idempotenceContextHolder) {
            return new MyMessageReceiverWithIdempotenceContext(idempotenceContextHolder);
        }

        @Bean
        public MyMessageReceiverWithoutIdempotenceContext myMessageReceiverWithoutIdempotenceContext(final IdempotenceContextHolder idempotenceContextHolder) {
            return new MyMessageReceiverWithoutIdempotenceContext(idempotenceContextHolder);
        }
    }

    @RequiredArgsConstructor
    static class MyMessageReceiverWithIdempotenceContext {

        private final IdempotenceContextHolder holder;

        @WithIdempotenceContext
        void receive(final Message message) {
            final String messageId = message.getIdentity().getIdempotenceId();
            final String holderId = holder.getIdempotenceId();
            assertThat(messageId).isEqualTo(holderId);
        }

    }

    @RequiredArgsConstructor
    static class MyMessageReceiverWithoutIdempotenceContext {

        private final IdempotenceContextHolder holder;

        void receive(final Message message) {
            final String messageId = message.getIdentity().getIdempotenceId();
            final String holderId = holder.getIdempotenceId();
            assertThat(messageId).isNotEqualTo(holderId);
            assertThat(holderId).isNull();
        }

    }

    @Autowired
    MyMessageReceiverWithIdempotenceContext messageReceiverWithIdempotenceContext;
    @Autowired
    MyMessageReceiverWithoutIdempotenceContext messageReceiverWithoutIdempotenceContext;

    @Test
    void checkIdempotenceContextIsKept() {
        final String idempotenceId = "id";
        final MessageIdentity messageIdentity = Mockito.mock(MessageIdentity.class);
        final Message message = Mockito.mock(Message.class);
        when(messageIdentity.getIdempotenceId()).thenReturn(idempotenceId);
        when(message.getIdentity()).thenReturn(messageIdentity);

        messageReceiverWithIdempotenceContext.receive(message);
    }

    @Test
    void checkIdempotenceContextIsNotKept() {
        final String idempotenceId = "id";
        final MessageIdentity messageIdentity = Mockito.mock(MessageIdentity.class);
        final Message message = Mockito.mock(Message.class);
        when(messageIdentity.getIdempotenceId()).thenReturn(idempotenceId);
        when(message.getIdentity()).thenReturn(messageIdentity);

        messageReceiverWithoutIdempotenceContext.receive(message);
    }
}
