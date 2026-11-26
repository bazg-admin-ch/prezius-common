package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.SemanticApplicationRole;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.ServletSemanticAuthorization;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Component
public class PreziusAuthorizationService {

    private final ServletSemanticAuthorization jeapAuthorization;

    /**
     *
     * @param resources List of resources, role has to be present for ANY of those resources
     * @param operation Operation
     * @return Merged AuthenticationInfo. Needs only the role for any of the given resources, not for all of them.
     * Should be used for endpoints where different roles are allowed
     */
    public AuthorizationInfo generateOrMergedAuthorizationInfo(List<String> resources, final String operation) {
        final List<AuthorizationInfo> generatedAuthorizationInfoList = resources.stream()
                .map(resource -> generateAuthorizationInfo(resource, operation))
                .toList();
        return AuthorizationInfoMerger.orMerge(generatedAuthorizationInfoList);
    }

    public AuthorizationInfo generateAuthorizationInfo(final String resource, final String operation) {
        if (!jeapAuthorization.hasRole(resource, operation)) {
            return createUnauthorizedInfo();
        } else {
            return createInfoForRoles(resource, operation);
        }
    }

    private AuthorizationInfo createUnauthorizedInfo() {
        return new AuthorizationInfo(false, List.of(), List.of());
    }

    private AuthorizationInfo createInfoForRoles(final String resource, final String operation) {
        final List<Tenant> allowedTenants = getAllowedTenants(resource, operation);
        final List<String> allowedBp = getAllowedBusinessPartners(resource, operation);
        final boolean canAccessAll = jeapAuthorization.getUserRoles().stream()
                                                      .anyMatch(assignedRole -> assignedRole.getTenant() == null &&
                                                                                (assignedRole.getResource() == null || assignedRole.getResource().equals(resource)) &&
                                                                                (assignedRole.getOperation() == null || assignedRole.getOperation().equals(operation)));
        return new AuthorizationInfo(canAccessAll, allowedBp, allowedTenants);
    }

    private List<Tenant> getAllowedTenants(final String resource, final String operation) {
        return jeapAuthorization.getUserRoles().stream()
                                .filter(role -> hasRightForResourceAndOperation(role, resource, operation))
                                .map(SemanticApplicationRole::getTenant)
                                .distinct()
                                .map(Tenant::byName)
                                .filter(Objects::nonNull)
                                .toList();
    }

    private boolean hasRightForResourceAndOperation(final SemanticApplicationRole role, final String resource, final String operation) {
        return (role.getResource() == null || role.getResource().equals(resource))
               && (role.getOperation() == null || role.getOperation().equals(operation));
    }

    private List<String> getAllowedBusinessPartners(final String resource, final String operation) {
        return jeapAuthorization.getPartnersForRole(resource, operation).stream().toList();
    }
}
