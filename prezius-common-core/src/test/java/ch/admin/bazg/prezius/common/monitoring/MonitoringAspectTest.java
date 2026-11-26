package ch.admin.bazg.prezius.common.monitoring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import org.springframework.aop.framework.AopProxy;
import org.springframework.aop.framework.DefaultAopProxyFactory;

import java.time.Duration;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class MonitoringAspectTest {

    private static final String CALL_COUNT = "CALL_COUNT";
    private static final String TOTAL_CALL_COUNT = "TOTAL_CALL_COUNT";
    private static final String EXCEPTION_COUNT = "EXCEPTION_COUNT";
    private static final String TOTAL_EXCEPTION_COUNT = "TOTAL_EXCEPTION_COUNT";
    private static final String EXECUTION_DURATION = "EXECUTION_DURATION";

    private final DefaultAopProxyFactory proxyFactory = new DefaultAopProxyFactory();
    private final MonitoringProperties properties = new MonitoringProperties(
            2147483647,
            new double[] {0.5, 0.9, 0.95, 0.99},
            86400
    );
    private MonitoringService monitoringService;
    private MonitoringAspect aspect;

    @BeforeEach
    void setup() {
        monitoringService = Mockito.mock(MonitoringService.class);
        aspect = new MonitoringAspect(monitoringService, properties);
    }

    @Test
    void noMonitor() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new NoMonitor());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        NoMonitor noMonitor = (NoMonitor) aopProxy.getProxy();
        noMonitor.method();

        verify(monitoringService, times(0)).incrementCounter(anyString());
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    @Test
    void monitorCallCount() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorCallCount());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorCallCount monitorCallCount = (MonitorCallCount) aopProxy.getProxy();
        monitorCallCount.method();

        verify(monitoringService, times(1)).incrementCounter(CALL_COUNT);
        verify(monitoringService, times(0)).incrementCounter(TOTAL_CALL_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    @Test
    void monitorMultipleCallCount() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorMultipleCallCount());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorMultipleCallCount monitorMultipleCallCount = (MonitorMultipleCallCount) aopProxy.getProxy();
        monitorMultipleCallCount.method();

        verify(monitoringService, times(1)).incrementCounter(CALL_COUNT);
        verify(monitoringService, times(1)).incrementCounter(TOTAL_CALL_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    @Test
    void monitorExceptionCount() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorExceptionCount());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorExceptionCount monitorExceptionCount = (MonitorExceptionCount) aopProxy.getProxy();

        assertThrows(UnsupportedOperationException.class, monitorExceptionCount::method);

        verify(monitoringService, times(1)).incrementCounter(EXCEPTION_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    @Test
    void monitorMultipleExceptionCount() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorMultipleExceptionCount());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorMultipleExceptionCount monitorMultipleExceptionCount = (MonitorMultipleExceptionCount) aopProxy.getProxy();

        assertThrows(UnsupportedOperationException.class, monitorMultipleExceptionCount::method);

        verify(monitoringService, times(1)).incrementCounter(EXCEPTION_COUNT);
        verify(monitoringService, times(1)).incrementCounter(TOTAL_EXCEPTION_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    @Test
    void monitorExecutionDuration() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorExecutionDuration());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorExecutionDuration monitorExecutionDuration = (MonitorExecutionDuration) aopProxy.getProxy();
        monitorExecutionDuration.method();

        verify(monitoringService, times(0)).incrementCounter(anyString());
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(1)).measureDuration(eq(EXECUTION_DURATION), any(Duration.class));
    }

    @Test
    void monitorCombinedWithoutException() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorCombinedWithoutException());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorCombinedWithoutException monitorCombinedWithoutException = (MonitorCombinedWithoutException) aopProxy.getProxy();
        monitorCombinedWithoutException.method();

        verify(monitoringService, times(1)).incrementCounter(CALL_COUNT);
        verify(monitoringService, times(0)).incrementCounter(TOTAL_CALL_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(1)).measureDuration(eq(EXECUTION_DURATION), any(Duration.class));
    }

    @Test
    void monitorCombinedWithException() {
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(new MonitorCombinedWithException());
        aspectJProxyFactory.addAspect(aspect);
        AopProxy aopProxy = proxyFactory.createAopProxy(aspectJProxyFactory);
        MonitorCombinedWithException monitorCombinedWithException = (MonitorCombinedWithException) aopProxy.getProxy();

        assertThrows(UnsupportedOperationException.class, monitorCombinedWithException::method);

        verify(monitoringService, times(1)).incrementCounter(CALL_COUNT);
        verify(monitoringService, times(0)).incrementCounter(TOTAL_CALL_COUNT);
        verify(monitoringService, times(1)).incrementCounter(EXCEPTION_COUNT);
        verify(monitoringService, times(0)).decrementCounter(anyString());
        verify(monitoringService, times(0)).measureDuration(anyString(), ArgumentMatchers.<Supplier<Object>>any());
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Runnable.class));
        verify(monitoringService, times(0)).measureDuration(anyString(), any(Duration.class));
    }

    static class NoMonitor {
        @Monitor
        void method() {
            // test method
        }
    }

    static class MonitorCallCount {
        @Monitor(call = CALL_COUNT)
        void method() {
            // test method
        }
    }

    static class MonitorMultipleCallCount {
        @Monitor(call = {CALL_COUNT, TOTAL_CALL_COUNT})
        void method() {
            // test method
        }
    }

    static class MonitorExceptionCount {
        @Monitor(exception = EXCEPTION_COUNT)
        void method() {throw new UnsupportedOperationException();}
    }

    static class MonitorMultipleExceptionCount {
        @Monitor(exception = {EXCEPTION_COUNT, TOTAL_EXCEPTION_COUNT})
        void method() {throw new UnsupportedOperationException();}
    }

    static class MonitorExecutionDuration {
        @Monitor(duration = EXECUTION_DURATION)
        void method() {
            // test method
        }
    }

    static class MonitorCombinedWithoutException {
        @Monitor(call = CALL_COUNT, exception = EXCEPTION_COUNT, duration = EXECUTION_DURATION)
        void method() {
            // test method
        }
    }

    static class MonitorCombinedWithException {
        @Monitor(call = CALL_COUNT, exception = EXCEPTION_COUNT, duration = EXECUTION_DURATION)
        void method() { throw new UnsupportedOperationException(); }
    }
}
