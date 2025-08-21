package com.swifttech.communication.service;

/*
 * @Created At 18/12/2024
 * @Author ashim.gotame
 */

import com.swifttech.communication.payload.request.NotificationFilterRequest;
import com.swifttech.core.model.RemitResponse;

import java.util.UUID;

public interface CustomerNotificationHistoryService {

    RemitResponse getAllNotification(NotificationFilterRequest notificationFilterRequest);

    void readNotification(UUID notificationId);

    RemitResponse getUnreadNotificationCount(String customerCode);

}
