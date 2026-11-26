package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.publicEnum.OrderStatus;

public record OrderStatusPublicRestDto(
        OrderStatus status
) {
}
