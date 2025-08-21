package com.swifttech.communication.communication;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.jose.shaded.gson.Gson;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.ApiError;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ClientResponse;
import reactor.core.publisher.Mono;

import java.io.IOException;
@Service
public class InterCommunicationErrorHandler {

    private static final Logger logger = LoggerFactory.getLogger(InterCommunicationErrorHandler.class);

    private InterCommunicationErrorHandler() {

    }
    @NotNull
    public static Mono<RemitException> getMono(ClientResponse clientResponse) {
        return clientResponse.bodyToMono(String.class)
                .flatMap(body -> {
                    try {
                        ApiError errorResponse = new ObjectMapper().readValue(body, ApiError.class);
                        InterCommunicationErrorHandler.logger.error(new Gson().toJson(errorResponse));
                        return Mono.error(new RemitException(errorResponse.getCode(), errorResponse.getMessage()));
                    } catch (IOException e) {
                        InterCommunicationErrorHandler.logger.error(e.getMessage());
                        return Mono.error(new RemitException(e.getMessage()));
                    }
                });
    }

}
