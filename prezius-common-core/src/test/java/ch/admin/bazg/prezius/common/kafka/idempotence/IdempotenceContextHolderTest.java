package ch.admin.bazg.prezius.common.kafka.idempotence;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
class IdempotenceContextHolderTest {

    private static final CountDownLatch waiter = new CountDownLatch(3);
    private final IdempotenceContextHolderImpl holder = new IdempotenceContextHolderImpl();

    @RequiredArgsConstructor
    static class SimpleRunnable implements Runnable {

        private final String name;
        private final long timeoutMs;
        private final IdempotenceContextHolderImpl holder;

        @Override
        @SneakyThrows
        public void run() {
            log.info("{}: Started", name);
            this.holder.setIdempotenceId(name);
            log.info("{}: Put value in holder {}", name, name);

            String storedIdempotenceId = holder.getIdempotenceId();
            log.info("{}: Value in holder {}", name, storedIdempotenceId);
            if (!storedIdempotenceId.equals(name)) { throw new RuntimeException(); }

            waiter.await(timeoutMs, TimeUnit.MILLISECONDS);

            log.info("{}: Wake up after {}ms", name, timeoutMs);

            storedIdempotenceId = holder.getIdempotenceId();
            log.info("{}: Value in holder {}", name, storedIdempotenceId);
            if (!storedIdempotenceId.equals(name)) { throw new RuntimeException(); }

            this.holder.removeIdempotenceId();
            log.info("{}: Removed value in holder", name);

            storedIdempotenceId = holder.getIdempotenceId();
            log.info("{}: Value in holder {}", name, storedIdempotenceId);
            if (storedIdempotenceId != null) { throw new RuntimeException(); }
        }
    }

    @Test
    void checkThreadDependentValue() throws InterruptedException {

        final Thread thread1 = new Thread(new SimpleRunnable("First", 1000L, holder));
        final Thread thread2 = new Thread(new SimpleRunnable("Second", 2000L, holder));
        final Thread thread3 = new Thread(new SimpleRunnable("Third", 2000L, holder));

        final AtomicInteger count = new AtomicInteger();

        thread1.setUncaughtExceptionHandler((thread, throwable) -> count.incrementAndGet());
        thread2.setUncaughtExceptionHandler((thread, throwable) -> count.incrementAndGet());
        thread3.setUncaughtExceptionHandler((thread, throwable) -> count.incrementAndGet());

        thread1.start();
        waiter.await(1000L, TimeUnit.MILLISECONDS);
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertThat(count.get()).isZero();
    }

}
