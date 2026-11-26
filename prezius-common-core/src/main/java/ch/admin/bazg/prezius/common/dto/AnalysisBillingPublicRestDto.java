package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.order.ControlOffice;
import ch.admin.bazg.prezius.common.domain.order.Metal;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisOption;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record AnalysisBillingPublicRestDto(
        String orderBusinessId,
        ControlOffice office,
        String businessPartnerId,
        String intermediaryBusinessPartnerId,
        List<AnalysisBillingPositionPublicRestDto> billingPositions,
        BigDecimal shippingFee,
        HourlyPriceRatePublicRestDto packingFee,
        List<Metal> metals,
        BigDecimal totalCostNoVat,
        BigDecimal totalCostWithVat,
        VatPublicRestDto vat,
        AnalysisType analysisType,
        AnalysisOption analysisOption,
        String clientReference) {

    public record AnalysisBillingPositionPublicRestDto(
            UUID id,
            int positionNumber,
            BigDecimal price,
            String description
    ) {}

    public record VatPublicRestDto(BigDecimal vatSubjectAmount, BigDecimal vatPercent, BigDecimal vatAmount) {}

    public record HourlyPriceRatePublicRestDto(BigDecimal totalPrice, BigDecimal hours) {}

}
