package ch.admin.bazg.prezius.common.autoconfigure;

import ch.admin.bazg.prezius.common.PreziusCommon;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = PreziusCommon.class)
public class PreziusCommonConfig {
}
