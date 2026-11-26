package ch.admin.bazg.prezius.common.domain.order;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum RiskProfile {
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    NO_DATA(4);

    private final int code;
}
