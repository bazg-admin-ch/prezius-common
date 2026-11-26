package ch.admin.bazg.prezius.common.authorization;

import ch.admin.bazg.prezius.common.domain.order.Tenant;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TenantTest {

    @Test
    void byName_whenValidName_thenReturnTenant() {
        assertThat(Tenant.byName("BAZG")).isEqualTo(Tenant.BAZG);
    }

    @Test
    void byName_whenInvalidName_thenReturnNull() {
        assertThat(Tenant.byName("INVALID")).isNull();
    }

    @Test
    void byName_whenNameIsNull_thenReturnNull() {
        assertThat(Tenant.byName(null)).isNull();
    }

}
