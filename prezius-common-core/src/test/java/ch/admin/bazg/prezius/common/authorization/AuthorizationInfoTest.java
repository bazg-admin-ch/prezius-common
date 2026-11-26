package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class AuthorizationInfoTest {

    @ParameterizedTest(name = "BPs {3} and Tenants {4} can access entity with bps [{0},{1}] and tenant {2}? - {5}")
    @MethodSource("provideArguments")
    void getAccessiblePosition(final String businessPartner, final String intermediaryBp, final Tenant tenant,
                               final AuthorizationInfo authorizationInfo, final boolean expectedHasAccess) {

        assertThat(authorizationInfo.isAllowedToAccess(tenant, businessPartner, intermediaryBp)).isEqualTo(expectedHasAccess);
    }

    @ParameterizedTest(name = "When {0} then return {1}")
    @MethodSource("provideArgumentsForIsControlOffice")
    void isControlOffice(final AuthorizationInfo authorizationInfo, final boolean expectedHasAccess) {
        assertThat(authorizationInfo.isControlOffice()).isEqualTo(expectedHasAccess);
    }

    private static Stream<Arguments> provideArguments() {
        final String allowedBp = "allowedBp";
        return Stream.of(
                Arguments.of(allowedBp, null, Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(allowedBp), List.of()),
                             true),
                Arguments.of("other", allowedBp, Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(allowedBp), List.of()),
                             true),
                Arguments.of("mainBp", "otherBp", Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(allowedBp), List.of()),
                             false),
                Arguments.of("mainBp", null, Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(allowedBp), List.of()),
                             false),
                Arguments.of("mainBp", "otherBp", Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(), List.of(Tenant.BAZG)),
                             true),
                Arguments.of("mainBp", "otherBp", Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(), List.of(Tenant.NE)),
                             false),
                Arguments.of("mainBp", "otherBp", Tenant.BAZG,
                             new AuthorizationInfo(true, List.of(), List.of()),
                             true),
                Arguments.of("mainBp", "otherBp", Tenant.BAZG,
                             new AuthorizationInfo(false, List.of(), List.of()),
                             false),
                Arguments.of(null, null, Tenant.BAZG,
                        new AuthorizationInfo(false, List.of(), List.of()),
                        false)
                        );
    }

    private static Stream<Arguments> provideArgumentsForIsControlOffice() {
        final String allowedBp = "allowedBp";
        return Stream.of(
                Arguments.of(new AuthorizationInfo(false, List.of(), List.of()), false),
                Arguments.of(new AuthorizationInfo(false, List.of(allowedBp), List.of(Tenant.NE)), true),
                Arguments.of(new AuthorizationInfo(false, List.of(allowedBp), List.of(Tenant.BAZG)), true),
                Arguments.of(new AuthorizationInfo(false, List.of(allowedBp), List.of()), false),
                Arguments.of(new AuthorizationInfo(false, List.of(), List.of(Tenant.NE)), true),
                Arguments.of(new AuthorizationInfo(true, List.of(), List.of()), true),
                Arguments.of(new AuthorizationInfo(true, List.of(allowedBp), List.of(Tenant.NE)), true),
                Arguments.of(new AuthorizationInfo(true, List.of(allowedBp), List.of(Tenant.BAZG)), true),
                Arguments.of(new AuthorizationInfo(true, List.of(allowedBp), List.of()), true),
                Arguments.of(new AuthorizationInfo(true, List.of(), List.of(Tenant.NE)), true)
                        );
    }

    @Test
    void asTenant_whenTenantPassed_thenReturnAuthInfoWithTenantAndEmptyBps() {
        final var authInfo = AuthorizationInfo.asTenant(Tenant.BAZG);

        assertThat(authInfo.allowedTenants()).isEqualTo(List.of(Tenant.BAZG));
        assertThat(authInfo.allowedBusinessPartners()).isEmpty();
        assertThat(authInfo.canAccessAll()).isFalse();
    }

    @Test
    void asBusinessPartner_whenBpPassed_thenReturnAuthInfoWithBpAbdEmptyTenants() {
        final var authInfo = AuthorizationInfo.asBusinessPartner("BP_946");

        assertThat(authInfo.allowedBusinessPartners()).isEqualTo(List.of("BP_946"));
        assertThat(authInfo.allowedTenants()).isEmpty();
        assertThat(authInfo.canAccessAll()).isFalse();
    }

}

