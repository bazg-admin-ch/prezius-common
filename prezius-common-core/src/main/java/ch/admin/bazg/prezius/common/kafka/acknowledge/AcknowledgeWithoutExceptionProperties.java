package ch.admin.bazg.prezius.common.kafka.acknowledge;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "prezius.messaging.acknowledge-without-exception")
public record AcknowledgeWithoutExceptionProperties(
        @DefaultValue("2147483647") int adviceOrder
) {}
