package ch.admin.bazg.prezius.common.orderPublicApiClient;

import ch.admin.bazg.prezius.common.domain.order.Metal;
import ch.admin.bazg.prezius.common.domain.order.Tenant;
import ch.admin.bazg.prezius.common.domain.order.analysis.AnalysisType;
import ch.admin.bazg.prezius.common.dto.AnalysisOrderPublicRestDto;
import ch.admin.bazg.prezius.common.dto.HallmarkingOrderPublicRestDto;
import ch.admin.bazg.prezius.common.dto.HallmarkingPositionPublicRestDto;
import ch.admin.bazg.prezius.common.dto.OrderStatusPublicRestDto;
import ch.admin.bazg.prezius.common.exceptions.PreziusNotFoundException;
import ch.admin.bazg.prezius.common.publicEnum.OrderStatus;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PreziusOrderPublicApiClient {
    private final RestClient restClient;

    @Retryable
    public HallmarkingPositionPublicRestDto fetchHallmarkingPositionById(final UUID positionId) {
        return restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/public/hallmarking-positions/{positionId}")
                        .build(positionId))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(
                        HttpStatus.NOT_FOUND::equals,
                        (request, response) -> {
                            throw new PreziusNotFoundException("Position %s could not be found, REST returned 404".formatted(positionId));
                        })
                .body(HallmarkingPositionPublicRestDto.class);
    }

    @Retryable
    public HallmarkingOrderPublicRestDto fetchHallmarkingOrderById(final UUID orderId) {
        return this.restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/public/hallmarking-orders/{orderId}")
                        .build(orderId))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(
                        HttpStatus.NOT_FOUND::equals,
                        (request, response) -> {
                            throw new PreziusNotFoundException("Order %s could not be found, REST returned 404".formatted(orderId));
                        })
                .body(HallmarkingOrderPublicRestDto.class);
    }

    @Retryable
    public AnalysisOrderPublicRestDto fetchAnalysisOrderById(final UUID orderId) {
        return this.restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/public/analysis-orders/{orderId}")
                        .build(orderId))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(
                        HttpStatus.NOT_FOUND::equals,
                        (request, response) -> {
                            throw new PreziusNotFoundException("Order %s could not be found, REST returned 404".formatted(orderId));
                        })
                .body(AnalysisOrderPublicRestDto.class);
    }

    @Retryable
    public OrderStatusPublicRestDto fetchOrderStatusByPositionId(final UUID positionId) {
        return this.restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/public/positions/{positionId}/status")
                        .build(positionId))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(OrderStatusPublicRestDto.class);
    }

    @Retryable
    public List<AnalysisOrderPublicRestDto> searchAnalysisOrder(final SearchAnalysisOrderInput input) {
        return this.restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/public/analysis-orders")
                        .queryParam("status", input.status())
                        .queryParam("tenants", input.tenants())
                        .queryParamIfPresent("analysisType", Optional.ofNullable(input.analysisType()))
                        .queryParamIfPresent("metals", Optional.ofNullable(input.metals()))
                        .queryParamIfPresent("businessPartnerId", Optional.ofNullable(input.businessPartnerId()))
                        .queryParamIfPresent("orderBusinessId", Optional.ofNullable(input.orderBusinessId()))
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    @Builder
    public record SearchAnalysisOrderInput(AnalysisType analysisType,
                                           @NotNull OrderStatus status,
                                           String businessPartnerId,
                                           String orderBusinessId,
                                           @NotEmpty List<Tenant> tenants,
                                           List<Metal> metals) {
    }
}
