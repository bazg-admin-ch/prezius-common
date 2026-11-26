package ch.admin.bazg.prezius.common.domain.order;

import java.util.stream.Stream;

public enum Tenant {

    BAZG,
    NE; /* Kanton Neuenburg */

    public static Tenant byName(final String name) {
        return Stream.of(Tenant.values())
                .filter(tenant -> tenant.name().equals(name))
                .findFirst()
                .orElse(null);
    }
}
