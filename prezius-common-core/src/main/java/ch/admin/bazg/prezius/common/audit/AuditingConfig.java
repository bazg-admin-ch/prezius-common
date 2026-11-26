package ch.admin.bazg.prezius.common.audit;

import ch.admin.bit.jeap.security.resource.semanticAuthentication.ServletSemanticAuthorization;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class AuditingConfig {

    @Bean
    JeapAuthenticationAuditorAware jeapAuthenticationAuditorAware(final ServletSemanticAuthorization servletSemanticAuthorization) {
        return new JeapAuthenticationAuditorAware(servletSemanticAuthorization);
    }
}
