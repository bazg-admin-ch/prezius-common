package ch.admin.bazg.prezius.common.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Builder
public record AnalysisFeeSummaryPublicResponseDto(
        BigDecimal totalCostWithFees,
        boolean furtherFees,
        List<AnalysisPositionCostDto> positionCosts
) {
    @Builder
    public record AnalysisPositionCostDto(
            UUID positionId,
            int number,
            BigDecimal totalCosts
    ) {
    }
}
