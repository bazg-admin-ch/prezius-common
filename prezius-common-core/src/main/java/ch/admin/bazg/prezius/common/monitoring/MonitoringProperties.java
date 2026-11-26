package ch.admin.bazg.prezius.common.monitoring;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "prezius.monitoring")
public record MonitoringProperties(
        @DefaultValue("2147483647") int adviceOrder,
        @DefaultValue("0.5, 0.9, 0.95, 0.99") double[] percentiles,
        @DefaultValue("86400") long statisticExpiry
) {}
