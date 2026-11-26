package ch.admin.bazg.prezius.common.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record AnalysisPositionPublicRestDto(
        UUID id,
        UUID orderId,
        String orderBusinessId,
        int number,
        String description,
        boolean analysisDone,
        BigDecimal deliveryCost
) {}
