package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.ServletSemanticAuthorization;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import ch.admin.bit.jeap.security.test.resource.extension.WithAuthentication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = {PreziusAuthorizationService.class, PreziusAuthorizationServiceIT.TestConfig.class})
class PreziusAuthorizationServiceIT {

    @Configuration
    static class TestConfig {
        @Bean
        public ServletSemanticAuthorization servletSemanticAuthorization() {
            return new ServletSemanticAuthorization("prezius");
        }

    }

    private static final String BP_READ = "bp_read";
    private static final String BP1_UPDATE = "bp1_update";
    private static final String BP2_UPDATE = "bp2_update";

    @Autowired
    private PreziusAuthorizationService serviceUnderTest;



    @Test
    @WithAuthentication("createAuthenticationWithReadRightForAllOperations")
    void whenGivenNoUserRoleForOperation_thenReturnNotAuthorized() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "delete");

        assertFalse(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationWithReadRightForTenantNe")
    void whenGivenUserRoleWithTenant_thenReturnTenantInfo() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "read");

        assertFalse(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants())
                .hasSize(1)
                .containsExactly(Tenant.NE);
    }

    @Test
    @WithAuthentication("createAuthenticationWithReadRightForAllOperations")
    void whenGivenUserRoleWithoutTenant_thenReturnCanAccessAllInfo() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "read");

        assertTrue(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationWithAllRights")
    void whenGivenUserRoleWithAllRights_thenReturnCanAccessAllInfo() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "read");

        assertTrue(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationWithReadRightForTenantNe")
    void whenGivenUserRoleWithTenantDoesNotMatchRequiredRole_thenReturnNotAuthorized() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "delete");

        assertFalse(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationForBp")
    void whenGivenBusinessPartnerRole_thenReturnBpInfo() {

        final var result = serviceUnderTest.generateAuthorizationInfo("order", "update");

        assertFalse(result.canAccessAll());
        assertThat(result.allowedBusinessPartners())
                .hasSize(2)
                .containsExactly(BP1_UPDATE, BP2_UPDATE);
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationForBp")
    void whenGivenBusinessPartnerRoleDoesNotMatchRequiredRole_thenReturnNotAuthorized() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "create");

        assertFalse(result.canAccessAll());
        assertThat(result.allowedBusinessPartners()).isEmpty();
        assertThat(result.allowedTenants()).isEmpty();
    }

    @Test
    @WithAuthentication("createAuthenticationWithReadRightForUnknownTenant")
    void whenOnlyUnknownTenantRoleExists_thenCanAccessAllIsFalse() {
        final var result = serviceUnderTest.generateAuthorizationInfo("order", "read");

        assertFalse(result.canAccessAll());
    }

    private JeapAuthenticationToken createAuthenticationWithReadRightForAllOperations() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius_@order_#read")
                                                 .build();
    }

    private JeapAuthenticationToken createAuthenticationWithAllRights() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius")
                                                 .build();
    }

    private JeapAuthenticationToken createAuthenticationWithReadRightForTenantNe() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius_%NE_@order_#read")
                                                 .withUserRoles("prezius_%NEW_@order_#read")
                                                 .build();
    }

    private JeapAuthenticationToken createAuthenticationWithReadRightForUnknownTenant() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius_%NEW_@order_#read")
                                                 .build();
    }

    private JeapAuthenticationToken createAuthenticationForBp() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withBusinessPartnerRoles(BP_READ, "prezius_@order_#read")
                                                 .withBusinessPartnerRoles(BP1_UPDATE, "prezius_@order_#update")
                                                 .withBusinessPartnerRoles(BP2_UPDATE, "prezius_@order_#update")
                                                 .build();
    }
}

