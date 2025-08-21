package com.swifttech.communication.communication;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.payload.request.AppMessageRequest;
import com.swifttech.communication.payload.request.CountryListRequest;
import com.swifttech.communication.payload.request.GeneralRequest;
import com.swifttech.communication.payload.response.SystemConfigResponse;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MasterServiceCommunication {

    private final WebClient webclient;

    @Value("${services.master}")
    private String master;

    public RemitResponse getCategoryItemListByCategoryItemIds(GeneralRequest generalRequest) {
        return webclient
                .post()
                .uri(master + "/validate/itemByCategory/micro")
                .bodyValue(generalRequest)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getItemDetailByIds(List<UUID> itemId) {
        return webclient
                .post()
                .uri(master + "find-list-of-category-items/micro")
                .bodyValue(itemId)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse countryDetail(UUID countryId) {
        return webclient
                .get()
                .uri(master + "country/micro/" + countryId)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getGender(List<GeneralRequest> request) {
        return webclient
                .post()
                .uri(master + "validate/item/ByCategory/micro")
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getGender(GeneralRequest request) {
        return webclient
                .post()
                .uri(master + "validate/itemByCategory/micro")
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }

    public RemitResponse getCountriesByIds(CountryListRequest countryIds) {
            return webclient
                    .post()
                    .uri(master + "country/validate/micro")
                    .bodyValue(countryIds)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                    .bodyToMono(RemitResponse.class)
                    .block();
    }


    public SystemConfigResponse getSystemConfig() {
        return webclient
                .get()
                .uri(master + "system/config/detail/micro")
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(SystemConfigResponse.class)
                .block();
    }

    public RemitResponse getMessage(AppMessageRequest request) {
        return webclient
                .post()
                .uri(master + "/application/message")
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::isError, InterCommunicationErrorHandler::getMono)
                .bodyToMono(RemitResponse.class)
                .block();
    }


}
