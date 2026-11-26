package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AuthorizationInfoMergerTest {

    private static final String BP_1 = "bp1";
    private static final String BP_2 = "bp2";

    @Test
    void orMerge_whenBothCannotAccessAll_thenMergeListOfBpsAndTenants() {
        final AuthorizationInfo authenticationInfo1 = new AuthorizationInfo(false, List.of(BP_1), List.of(Tenant.BAZG));
        final AuthorizationInfo authenticationInfo2 = new AuthorizationInfo(false, List.of(BP_2), List.of(Tenant.NE));

        final var merged = AuthorizationInfoMerger.orMerge(List.of(authenticationInfo1, authenticationInfo2));

        assertThat(merged).isEqualTo(new AuthorizationInfo(false, List.of(BP_1, BP_2), List.of(Tenant.BAZG, Tenant.NE)));
    }

    @Test
    void orMerge_whenOneCanAccessAll_thenReturnCanAccessAll() {
        final AuthorizationInfo authenticationInfo1 = new AuthorizationInfo(true, List.of(BP_1), List.of(Tenant.BAZG));
        final AuthorizationInfo authenticationInfo2 = new AuthorizationInfo(false, List.of(BP_2), List.of(Tenant.NE));

        final var merged = AuthorizationInfoMerger.orMerge(List.of(authenticationInfo1, authenticationInfo2));

        assertThat(merged).isEqualTo(new AuthorizationInfo(true, List.of(BP_1, BP_2), List.of(Tenant.BAZG, Tenant.NE)));
    }

}
