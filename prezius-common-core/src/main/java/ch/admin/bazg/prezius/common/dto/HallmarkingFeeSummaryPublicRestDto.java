package ch.admin.bazg.prezius.common.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Builder
public record HallmarkingFeeSummaryPublicRestDto(
        BigDecimal totalCostWithFees,
        boolean furtherFees,
        List<PositionCostDto> positionCosts
) {
    @Builder
    public record PositionCostDto(
            UUID positionId,
            int number,
            int pieceCount,
            BigDecimal pricePerPiece,
            BigDecimal totalPrice
    ) {
    }
}
