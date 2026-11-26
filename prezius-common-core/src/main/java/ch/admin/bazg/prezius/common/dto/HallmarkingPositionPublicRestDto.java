package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.order.hallmarking.Category;
import ch.admin.bazg.prezius.common.domain.order.hallmarking.GoodsType;

import java.math.BigDecimal;
import java.util.UUID;

public record HallmarkingPositionPublicRestDto(
        UUID id,
        UUID orderId,
        String orderBusinessId,
        int batchCount,
        int notContestedBatchCount,
        int number,
        GoodsType goodsType,
        boolean ag,
        boolean au,
        boolean pd,
        boolean pt,
        String responsibilityMark,
        String tool,
        int pieceCount,
        int notContestedPieceCount,
        boolean formalExamDone,
        boolean materialExamDone,
        boolean validationDone,
        boolean complaintResolved,
        boolean hallmarkingDone,
        boolean certificateRequiredBySystem,
        boolean certificateUploaded,
        AnalysisOrderReferenceDto analysisOrderReference,
        BigDecimal deliveryCost,
        Category category,
        String fineness,
        String clientReference
) {
    public record AnalysisOrderReferenceDto(UUID orderId, String orderBusinessId) {}
}
