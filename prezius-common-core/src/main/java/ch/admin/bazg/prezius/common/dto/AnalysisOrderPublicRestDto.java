package ch.admin.bazg.prezius.common.dto;

import ch.admin.bazg.prezius.common.domain.order.ControlOffice;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisOption;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisType;
import ch.admin.bazg.prezius.common.domain.order.Invoicing;
import ch.admin.bazg.prezius.common.publicEnum.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record AnalysisOrderPublicRestDto(
        UUID id,
        String orderBusinessId,
        ControlOffice office,
        String businessPartnerId,
        String intermediaryBusinessPartnerId,
        Invoicing invoicing,
        OrderStatus status,
        List<AnalysisPositionPublicRestDto> positions,
        AnalysisType analysisType,
        AnalysisOption analysisOption,
        boolean arbitraryAnalysisNeeded,
        boolean ag,
        boolean au,
        boolean pd,
        boolean pt,
        String clientReference,
        LocalDateTime materialReceivedDate,
        LocalDateTime setToDoneAt
) {}
