package ch.admin.bazg.prezius.common.audit;

import ch.admin.bit.jeap.security.resource.semanticAuthentication.ServletSemanticAuthorization;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationContext;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JeapAuthenticationAuditorAwareTest {

    @Mock
    private ServletSemanticAuthorization jeapAuthorization;

    @InjectMocks
    private JeapAuthenticationAuditorAware serviceUnderTest;

    private static final String USER_PREFERRED_USERNAME = "844eecb7-572e-44c4-8464-b7bb54421e47";
    private static final String USER_NAME = "Mario Luigiani";

    @Test
    void getCurrentAuditor_whenAuthenticatedAsUser_thenResolveAsUser() {
        when(jeapAuthorization.getAuthenticationToken()).thenReturn(createAuthenticationAsUser());
        assertThat(serviceUnderTest.getCurrentAuditor()).get()
                                                        .satisfies(resolvedAuditMetadata -> {
                                                            assertThat(resolvedAuditMetadata.isSystem()).isFalse();
                                                            assertThat(resolvedAuditMetadata.getFullName()).isEqualTo(USER_NAME);
                                                            assertThat(resolvedAuditMetadata.getPreferredUsername()).isEqualTo(USER_PREFERRED_USERNAME);
                                                        });
    }

    @Test
    void getCurrentAuditor_whenAuthenticatedAsSystem_thenResolveAsSystem() {
        when(jeapAuthorization.getAuthenticationToken()).thenReturn(createAuthenticationAsSystem());
        assertThat(serviceUnderTest.getCurrentAuditor()).get()
                                                        .satisfies(resolvedAuditMetadata -> {
                                                            assertThat(resolvedAuditMetadata.isSystem()).isTrue();
                                                            assertThat(resolvedAuditMetadata.getFullName()).isNull();
                                                            assertThat(resolvedAuditMetadata.getPreferredUsername()).isNull();
                                                        });
    }

    @Test
    void getCurrentAuditor_whenNotAuthenticated_thenResolveAsSystem() {
        assertThat(serviceUnderTest.getCurrentAuditor()).get()
                                                        .satisfies(resolvedAuditMetadata -> {
                                                            assertThat(resolvedAuditMetadata.isSystem()).isTrue();
                                                            assertThat(resolvedAuditMetadata.getFullName()).isNull();
                                                            assertThat(resolvedAuditMetadata.getPreferredUsername()).isNull();
                                                        });
    }


    private JeapAuthenticationToken createAuthenticationAsUser() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius_@order_#read")
                                                 .withName(USER_NAME)
                                                 .withPreferredUsername(USER_PREFERRED_USERNAME)
                                                 .withContext(JeapAuthenticationContext.USER)
                                                 .build();
    }

    private JeapAuthenticationToken createAuthenticationAsSystem() {
        return JeapAuthenticationTestTokenBuilder.create()
                                                 .withUserRoles("prezius_@order_#read")
                                                 .withContext(JeapAuthenticationContext.SYS)
                                                 .build();
    }
}
