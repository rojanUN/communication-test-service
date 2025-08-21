package com.swifttech.communication.controller;

/*
 * @Created At 18/11/2024
 * @Author ashim.gotame
 */

import com.google.firebase.messaging.FirebaseMessagingException;
import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.payload.request.CommunicationRequest;
import com.swifttech.communication.payload.request.MessageRequest;
import com.swifttech.communication.service.CommunicationService;
import com.swifttech.communication.service.FirebaseNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CommunicationRestController
@RequiredArgsConstructor
public class FCMTestController {

    private final FirebaseNotificationService firebaseNotificationService;
    private final CommunicationService communicationService;

    @PostMapping("/fcm/test")
    public String test(@RequestBody MessageRequest messageRequest)
            throws FirebaseMessagingException {
        return firebaseNotificationService.sendNotification(messageRequest);

    }

    @PostMapping("/send-email/test")
    public String test(@RequestBody CommunicationRequest messageRequest) throws Exception {
        return communicationService.send(messageRequest);

    }

}
