package com.swifttech.communication.communication;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.payload.request.CustomerIdRequest;
import com.swifttech.communication.payload.request.SpecifiedCustomerRequest;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class CustomerCommunication {

    private static final Logger logger = LoggerFactory.getLogger(CustomerCommunication.class);

    private final WebClient.Builder webclient;

    @Value("${services.customer}")
    private String customerURL;

    public RemitResponse getMobileNumbersFromCodes(CustomerIdRequest customer) {
        return webclient.build()
                .post()
                .uri(customerURL + "mobile-by-codes")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(customer)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getAllCustomer() {
        return webclient.build()
                .get()
                .uri(customerURL + "mobile-for-all")
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getSpecifiedCustomer(SpecifiedCustomerRequest customer) {
        return webclient.build()
                .post()
                .uri(customerURL + "mobile-by-gender-and-nationality")
                .bodyValue(customer)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

}
