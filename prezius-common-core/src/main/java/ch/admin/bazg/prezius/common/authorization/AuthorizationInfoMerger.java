package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class AuthorizationInfoMerger {

    static AuthorizationInfo orMerge(List<AuthorizationInfo> authorizationInfoList) {
        final boolean mergedCanAccessAll = authorizationInfoList
                .stream()
                .anyMatch(AuthorizationInfo::canAccessAll);
        final List<String> mergedAllowedBusinessPartners = authorizationInfoList
                .stream()
                .map(AuthorizationInfo::allowedBusinessPartners)
                .flatMap(List::stream)
                .toList();
        final List<Tenant> mergedAllowedTenants = authorizationInfoList
                .stream()
                .map(AuthorizationInfo::allowedTenants)
                .flatMap(List::stream)
                .toList();

        return new AuthorizationInfo(mergedCanAccessAll, mergedAllowedBusinessPartners, mergedAllowedTenants);
    }
}
