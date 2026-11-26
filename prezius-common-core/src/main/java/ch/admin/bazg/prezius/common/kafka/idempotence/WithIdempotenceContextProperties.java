package ch.admin.bazg.prezius.common.kafka.idempotence;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "jeap.messaging.with-idempotence-context")
public record WithIdempotenceContextProperties(
        @DefaultValue("2147483647") int adviceOrder
) {}
