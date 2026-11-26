package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.order.hallmarking.GoodsType;
import ch.admin.bazg.prezius.common.domain.order.hallmarking.HallmarkingLocation;
import ch.admin.bazg.prezius.common.domain.hallmark.HallmarkingMethod;
import ch.admin.bazg.prezius.common.domain.order.hallmarking.HallmarkingType;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
@Builder
public record InputForCalculationFeeSummaryPublicRestDto(
        OrderInput orderInput,
        List<ComplaintInput> complaintInput,
        Map<UUID, List<HallmarkingInput>> hallmarkingsPerPositionInput

) {
    @Builder
    public record OrderInput(
            UUID orderId,
            String orderBusinessId,
            String businessPartnerId,
            HallmarkingLocation hallmarkingLocation,
            boolean certifiedMaterial,
            List<PositionInput> positionsInput

    ) {
        @Builder
        public record PositionInput(
                UUID id,
                int batchCount,
                int pieceCount,
                int number,
                GoodsType goodsType,
                boolean ag,
                boolean au,
                boolean pd,
                boolean pt,
                BigDecimal deliveryCost
        ) {}
    }
    @Builder
    public record ComplaintInput(
            UUID complaintId,
            UUID positionId,
            boolean immediateCompliance,
            int contestedBatchCount,
            int contestedPieceCount
    ) {}
    @Builder
    public record HallmarkingInput(
            HallmarkingType hallmarkingType,
            HallmarkingMethod hallmarkingMethod
    ) {}
}
