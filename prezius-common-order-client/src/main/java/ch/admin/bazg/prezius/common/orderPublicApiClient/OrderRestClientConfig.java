package ch.admin.bazg.prezius.common.orderPublicApiClient;

import ch.admin.bit.jeap.security.restclient.JeapOAuth2RestClientBuilderFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
@EnableConfigurationProperties(OrderRestProperties.class)
@RequiredArgsConstructor
class OrderRestClientConfig {

    private final OrderRestProperties orderRestProperties;
    private final JeapOAuth2RestClientBuilderFactory restClientBuilderFactory;

    @Bean
    @Profile("!mock-restclient")
    public PreziusOrderPublicApiClient preziusOrderPublicApiClient() {
        final String clientId = orderRestProperties.clientId();
        final String baseUrl = orderRestProperties.apiUrl();

        final var requestFactory = new JdkClientHttpRequestFactory();
        requestFactory.setReadTimeout(Duration.ofSeconds(3));

        final RestClient orderRestClient = restClientBuilderFactory
                .createForClientRegistryId(clientId)
                .requestFactory(requestFactory)
                .baseUrl(baseUrl)
                .build();

        return new PreziusOrderPublicApiClient(orderRestClient);
    }
}
