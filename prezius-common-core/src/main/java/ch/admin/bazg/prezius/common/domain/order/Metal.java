package ch.admin.bazg.prezius.common.domain.order;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Metal {

    GOLD("au"),
    SILVER("ag"),
    PLATINUM("pt"),
    PALLADIUM("pd");

    private final String symbol;
}
