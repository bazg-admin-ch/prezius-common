package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.hallmark.HallmarkingMethod;
import ch.admin.bazg.prezius.common.domain.order.ControlOffice;
import ch.admin.bazg.prezius.common.domain.order.Invoicing;
import ch.admin.bazg.prezius.common.domain.order.RiskProfile;
import ch.admin.bazg.prezius.common.domain.order.hallmarking.HallmarkingLocation;
import ch.admin.bazg.prezius.common.publicEnum.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record HallmarkingOrderPublicRestDto(
        UUID id,
        String orderBusinessId,
        ControlOffice office,
        String businessPartnerId,
        String intermediaryBusinessPartnerId,
        boolean certifiedMaterial,
        boolean swissPunching,
        boolean internationalPunching,
        HallmarkingMethod hallmarkingMethod,
        HallmarkingLocation hallmarkingLocation,
        Invoicing invoicing,
        OrderStatus status,
        LocalDateTime validationDate,
        List<HallmarkingPositionPublicRestDto> positions,
        RiskProfile riskProfile,
        boolean isValidated
) {}
