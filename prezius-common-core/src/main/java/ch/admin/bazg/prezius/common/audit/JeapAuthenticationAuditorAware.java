package ch.admin.bazg.prezius.common.audit;

import ch.admin.bit.jeap.security.resource.semanticAuthentication.ServletSemanticAuthorization;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationContext;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JeapAuthenticationAuditorAware implements AuditorAware<UserAuditMetadata> {

    private final ServletSemanticAuthorization jeapAuthorization;

    @Override
    public Optional<UserAuditMetadata> getCurrentAuditor() {
        final JeapAuthenticationToken jeapAuthenticationToken = jeapAuthorization.getAuthenticationToken();
        if (jeapAuthenticationToken == null) {
            return Optional.of(UserAuditMetadata.ofSystem());
        }
        if (jeapAuthenticationToken.getJeapAuthenticationContext() == JeapAuthenticationContext.SYS) {
            return Optional.of(UserAuditMetadata.ofSystem());
        }
        return Optional.of(UserAuditMetadata.ofUser(jeapAuthenticationToken.getTokenName(), jeapAuthenticationToken.getPreferredUsername()));
    }
}
