package com.swifttech.core.config;

import com.swifttech.core.util.AESService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.server.resource.web.reactive.function.client.ServerBearerExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    private final AESService aesService;
    private static final String REQUEST_ID = "Request Id";
    @Value("${aes.encryption.xsrfToken}")
    private String xsrfToken;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .defaultHeader("X-Xsrf-Token", aesService.encrypt(xsrfToken))
                .filter(addRequestIdHeaderFilter())
                .filter(new ServerBearerExchangeFilterFunction())
                .build();
    }
    private ExchangeFilterFunction addRequestIdHeaderFilter() {
        return (clientRequest, next) -> Mono.deferContextual(context -> {
            ServerWebExchange exchange = context.getOrDefault(ServerWebExchange.class, null);
            if (exchange != null) {
                String requestId = Optional.ofNullable(exchange.getRequest().getHeaders().getFirst(REQUEST_ID)).orElse("");
                ClientRequest mutatedRequest = ClientRequest.from(clientRequest)
                        .header(REQUEST_ID, requestId)
                        .build();
                return next.exchange(mutatedRequest);
            }
            return next.exchange(clientRequest);
        });
    }
}
