package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;

import java.util.List;
import java.util.Optional;

public record AuthorizationInfo(boolean canAccessAll, List<String> allowedBusinessPartners, List<Tenant> allowedTenants) {

    public static AuthorizationInfo createCanAccessAll() {
        return new AuthorizationInfo(true, List.of(), List.of());
    }

    public static AuthorizationInfo asTenant(final Tenant tenant) {
        return new AuthorizationInfo(false, List.of(), List.of(tenant));
    }

    public static AuthorizationInfo asBusinessPartner(final String businessPartner) {
        return new AuthorizationInfo(false, List.of(businessPartner), List.of());
    }

    public boolean isAllowedToAccess(final Tenant tenant, final String businessPartnerId) {
        return isAllowedToAccess(tenant, businessPartnerId, null);
    }

    public boolean isAllowedToAccess(final Tenant tenant, final String businessPartnerId, final String intermediaryBusinessPartnerId) {
        return this.canAccessAll()
                || hasOrderAllowedTenant(tenant)
                || hasAllowedBusinessPartner(businessPartnerId, intermediaryBusinessPartnerId);
    }

    public boolean isControlOffice() {
        return this.canAccessAll() || !allowedTenants().isEmpty();
    }

    private boolean hasOrderAllowedTenant(final Tenant tenant) {
        return allowedTenants().contains(tenant);
    }

    private boolean hasAllowedBusinessPartner(final String businessPartnerId, final String intermediaryBusinessPartnerId) {
        if (businessPartnerId == null) {
            return false;
        }
        final var allowedBusinessPartners = allowedBusinessPartners();
        return allowedBusinessPartners.contains(businessPartnerId)
                || Optional.ofNullable(intermediaryBusinessPartnerId)
                           .map(allowedBusinessPartners::contains)
                           .orElse(false);
    }
}
