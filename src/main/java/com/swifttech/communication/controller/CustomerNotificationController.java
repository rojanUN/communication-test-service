package com.swifttech.communication.controller;

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.payload.request.NotificationFilterRequest;
import com.swifttech.communication.service.CustomerNotificationHistoryService;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.model.RemitResponse;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

/*
 * @Created At 17/12/2024
 * @Author ashim.gotame
 */

@CommunicationRestController
@RequiredArgsConstructor
public class CustomerNotificationController {

    private final CustomerNotificationHistoryService customerNotificationHistoryService;

    @Hidden
    @PostMapping("/customer/notification/list/micro")
    public ResponseEntity<RemitResponse> getCustomerNotificationPaginated(
            @Valid @RequestBody NotificationFilterRequest notificationFilterRequest) {
        return ResponseEntity.ok(customerNotificationHistoryService.getAllNotification(notificationFilterRequest));
    }

    @Hidden
    @PostMapping("/customer/notification/read/{notificationId}/micro")
    public ResponseEntity<RemitResponse> readNotification(@PathVariable UUID notificationId) {
        customerNotificationHistoryService.readNotification(notificationId);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(""));
    }

    @Hidden
    @GetMapping("/customer/notification/count/{customerCode}")
    public ResponseEntity<RemitResponse> getNotificationCount(@PathVariable String customerCode) {
        return ResponseEntity.ok(customerNotificationHistoryService.getUnreadNotificationCount(customerCode));
    }
}
