package com.swifttech.communication.listener;

/*
 * @Created At 10/04/2024
 * @Author suroj.awal
 */

import com.google.gson.Gson;
import com.swifttech.communication.entity.CustomerNotificationEntity;
import com.swifttech.communication.enums.MobileTopicEnum;
import com.swifttech.communication.payload.request.*;
import com.swifttech.communication.repository.CustomerNotificationEntityRepository;
import com.swifttech.communication.service.CommunicationService;
import com.swifttech.communication.service.FirebaseNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.modelmapper.ModelMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class CustomKafkaListener {

    private final CustomerNotificationEntityRepository customerNotificationEntityRepository;

    private final CommunicationService communicationService;
    private final ModelMapper modelMapper = new ModelMapper();
    private final FirebaseNotificationService firebaseNotificationService;

    private static final String TOPIC = "Topic: {}";
    private static final String HEADER = "Headers: {}";
    private static final String BODY = "Body: {}";

    @KafkaListener(topics = "${kafka.topic.notification}", groupId = "notification_id")
    public void consume(ConsumerRecord<String, String> payload) throws Exception {
        log.info(TOPIC, payload.topic());
        log.info(HEADER, payload.headers());
        log.info(BODY, payload.value());
        CommunicationRequest request = new Gson().fromJson(payload.value(), CommunicationRequest.class);
        List<String> topics = Arrays.asList("FORGOT_PASSWORD", "RESET_PASSWORD", "RESET_PIN", "NEW_DEVICE_DETECTED");
        if (topics.contains(request.getTopic()
                .name())) {
            log.info("Generate OTP called");
            communicationService.generateOTP(request);
        } else {
            log.info("Send Topic");
            communicationService.send(request);
        }
    }

    @KafkaListener(topics = "${kafka.topic.mobile}", groupId = "mobile_id")
    public void mobileNotification(ConsumerRecord<String, String> payload) throws Exception {
        log.info(TOPIC, payload.topic());
        log.info(HEADER, payload.headers());
        log.info(BODY, payload.value());

        MessageRequest request = new Gson().fromJson(payload.value(), MessageRequest.class);
        MessageCustomRequest customRequest = modelMapper.map(request, MessageCustomRequest.class);
        log.info("Parsed MessageRequest: {}", request);
        CustomerNotificationEntity customerNotification = new CustomerNotificationEntity();
        Map<String, String> requestData = request.getData();
        if (requestData != null && !requestData.isEmpty()) {
            String customerCode = requestData.get("customerCode");
            if (customerCode != null) {
                customerNotification.setCustomerCode(customerCode);
            }
            String topicType = requestData.get("topicType");
            if (topicType != null) {
                customerNotification.setMobileTopic(MobileTopicEnum.valueOf(topicType));
            }
        }
        customerNotification.setMessageTitle(request.getTitle());
        customerNotification.setMessageBody(request.getBody());
        customerNotification.setMessage(customRequest);
        firebaseNotificationService.sendNotification(request);
        customerNotificationEntityRepository.save(customerNotification);
    }

    @KafkaListener(topics = "${kafka.topic.bulkWithDiffMessage}", groupId = "bulkWithDiffMessage_id")
    public void bulkWithDiffMessageNotification(ConsumerRecord<String, String> payload) {
        log.info(TOPIC, payload.topic());
        log.info(HEADER, payload.headers());
        log.info(BODY, payload.value());
        BulkNotificationWithDiffMessageRequest messageRequest =
                new Gson().fromJson(payload.value(), BulkNotificationWithDiffMessageRequest.class);
        if (MobileTopicEnum.contains(payload.topic())) {
            firebaseNotificationService.sendBulkNotificationsWithDiffMessage(messageRequest.getMessageRequests());
        }
    }

    @KafkaListener(topics = "${kafka.topic.bulkWithSameMessage}", groupId = "bulkWithSameMessage_id")
    public void bulkWithSameMessageNotification(ConsumerRecord<String, String> payload) {
        log.info(TOPIC, payload.topic());
        log.info(HEADER, payload.headers());
        log.info(BODY, payload.value());
        BulkNotificationWithSameMessageRequest messageRequest =
                new Gson().fromJson(payload.value(), BulkNotificationWithSameMessageRequest.class);
        if (MobileTopicEnum.contains(payload.topic())) {
            firebaseNotificationService.sendBulkNotificationWithSameMessage(messageRequest);
        }
    }
}
