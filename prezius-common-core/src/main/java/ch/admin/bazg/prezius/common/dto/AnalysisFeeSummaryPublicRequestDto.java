package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisOption;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisType;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Builder
public record AnalysisFeeSummaryPublicRequestDto(
        UUID orderId,
        String businessPartnerId,
        String intermediaryBusinessPartnerId,
        AnalysisType analysisType,
        AnalysisOption analysisOption,
        boolean arbitraryAnalysisNeeded,
        boolean au,
        boolean ag,
        boolean pt,
        boolean pd,
        String clientReference,
        List<PositionInput> positionsInput
) {
    @Builder
    public record PositionInput(
            UUID id,
            int number,
            String description,
            BigDecimal deliveryCost,
            BigDecimal analysisFeeHours
    ) {
    }
}
