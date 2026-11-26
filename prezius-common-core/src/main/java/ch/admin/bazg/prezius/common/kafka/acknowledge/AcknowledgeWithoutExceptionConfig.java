package ch.admin.bazg.prezius.common.kafka.acknowledge;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan
@EnableAspectJAutoProxy
@EnableConfigurationProperties(AcknowledgeWithoutExceptionProperties.class)
public class AcknowledgeWithoutExceptionConfig {
}
