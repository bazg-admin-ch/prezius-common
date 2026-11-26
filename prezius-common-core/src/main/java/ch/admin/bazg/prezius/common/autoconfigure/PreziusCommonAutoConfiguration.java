package ch.admin.bazg.prezius.common.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@Import(PreziusCommonConfig.class)
public class PreziusCommonAutoConfiguration {
}
