package com.swifttech.communication.service.impl;

import com.swifttech.communication.entity.CommunicationEntity;
import com.swifttech.communication.entity.MessageDetailEntity;
import com.swifttech.communication.entity.MessageEntity;
import com.swifttech.communication.entity.OTPEntity;
import com.swifttech.communication.enums.*;
import com.swifttech.communication.payload.request.CommunicationRequest;
import com.swifttech.communication.payload.request.CommunicationSearchFilterPaginationRequest;
import com.swifttech.communication.payload.request.MessageRequest;
import com.swifttech.communication.payload.request.OTPVerifyRequest;
import com.swifttech.communication.payload.response.CommunicationLogResponse;
import com.swifttech.communication.payload.response.DatapaginationResponse;
import com.swifttech.communication.payload.response.TopicEnumResponse;
import com.swifttech.communication.record.EmailRecord;
import com.swifttech.communication.record.NotificationRecord;
import com.swifttech.communication.record.SmsRecord;
import com.swifttech.communication.repository.CommunicationRepository;
import com.swifttech.communication.repository.MessageRepository;
import com.swifttech.communication.repository.OTPRepository;
import com.swifttech.communication.service.CommunicationService;
import com.swifttech.communication.service.EmailService;
import com.swifttech.communication.service.FirebaseNotificationService;
import com.swifttech.communication.service.SmsService;
import com.swifttech.communication.service.specification.CommunicationSpecification;
import com.swifttech.communication.util.GeneralUtil;
import com.swifttech.communication.util.Helper;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;
import com.swifttech.core.util.AESService;
import groovy.text.SimpleTemplateEngine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class CommunicationServiceImpl implements CommunicationService {

    @Value("${otp.length}")
    private Integer otpLength;
    @Value("${otp.expiry-time-second}")
    private Long otpDuration;

    private final MessageRepository messageRepository;
    private final EmailService emailService;
    private final GeneralUtil generalUtil;
    private final OTPRepository otpRepository;

    private final CommunicationRepository communicationRepository;

    private final SmsService smsService;
    private final FirebaseNotificationService firebaseNotificationService;
    private final AESService aesService;
    private static final SimpleTemplateEngine engine = new SimpleTemplateEngine();

    @Override
    public String send(CommunicationRequest request) throws RemitException {
        MessageEntity message = messageRepository.findByTopicAndLanguage(request.getTopic(), request.getLanguage());
        MessageDetailEntity messageDetail = message.getMessages()
                .stream()
                .parallel()
                .filter(m -> m.getLanguage()
                        .equals(LanguageEnum.EN))
                .findAny()
                .orElse(new MessageDetailEntity());
        if (Boolean.TRUE.equals(message.getEnableEmail())) {
            EmailRecord emailRecord = messageDetail.getDetails()
                    .email();
            //Save send email history
            CommunicationEntity communication = CommunicationEntity.builder()
                    .topic(request.getTopic())
                    .username(request.getUsername())
                    .language(request.getLanguage())
                    .subject(emailRecord.subject())

                    .type(ChannelEnum.EMAIL)
                    .build();
            try {
                communication.setMessage(engine.createTemplate(emailRecord.body())
                        .make(request.getData())
                        .toString());
                emailService.sendEmail(request, messageDetail.getDetails()
                        .email());
                communication.setStatus(StatusEnum.DELIVER);
            } catch (Exception ex) {
                communication.setStatus(StatusEnum.FAILED);
                communication.setResponse(ex.getMessage());
            }
            communicationRepository.save(communication);
        }

        if (Boolean.TRUE.equals(message.getEnableSms())) {
            SmsRecord smsRecord = messageDetail.getDetails()
                    .sms();
            //Save send message history
            CommunicationEntity communication = CommunicationEntity.builder()
                    .topic(request.getTopic())
                    .username(request.getMobile()
                            .toString())
                    .language(request.getLanguage())

                    .type(ChannelEnum.SMS)
                    .build();
            try {
                communication.setMessage(engine.createTemplate(smsRecord.body())
                        .make(request.getData())
                        .toString());
                smsService.sendSMS(request, smsRecord);
                communication.setStatus(StatusEnum.DELIVER);
            } catch (Exception e) {
                communication.setStatus(StatusEnum.FAILED);
                communication.setResponse(e.getMessage());
            }
            communicationRepository.save(communication);
        }

        if (Boolean.TRUE.equals(message.getEnableNotification())) {
            NotificationRecord notification = messageDetail.getDetails()
                    .notification();
            CommunicationEntity communication = CommunicationEntity.builder()
                    .topic(request.getTopic())
                    .username(request.getMobile()
                            .toString())
                    .language(request.getLanguage())
                    .type(ChannelEnum.NOTIFICATION)
                    .build();
            try {
                //Save send message history
                communication.setMessage(engine.createTemplate(notification.body())
                        .make(request.getData())
                        .toString());

                firebaseNotificationService.sendNotification(MessageRequest.builder()
                        .build());
                communication.setStatus(StatusEnum.DELIVER);
            } catch (Exception e) {
                communication.setStatus(StatusEnum.FAILED);
                communication.setResponse(e.getMessage());
            }
            communicationRepository.save(communication);
        }
        return "success";
    }


    @Override
    public RemitResponse generateOTP(CommunicationRequest request) throws RemitException {
        Long code = generalUtil.generateOTP(4);
        log.info("OTP generated: " + code);

        Map<String, String> data = new HashMap<>();
        data.put("CODE", code.toString());
        request.setData(data);
        send(request);

        Map<String, Object> otpData = new HashMap<>();
        LocalDateTime expireAt = LocalDateTime.now()
                .plusSeconds(otpDuration);
        otpData.put("expireAt", expireAt);
        otpData.put("sendTo", request.getEmail());
        log.info("DATE {}", expireAt);
        //Update Previous OTP code
        OTPEntity otp = otpRepository.findByUsernameAndTopicAndStatus(request.getUsername(), request.getTopic(),
                OTPStatusEnum.PENDING);
        if (otp != null) {
            otp.setStatus(OTPStatusEnum.FAILED);
            otpRepository.save(otp);
        }
        OTPEntity otpEntity = OTPEntity.builder()
                .email(request.getEmail())
                .username(request.getUsername())
                .code(aesService.encrypt(code.toString()))
                .topic(request.getTopic())
                .status(OTPStatusEnum.PENDING)
                .build();
        otpRepository.save(otpEntity);
        return ServiceResponseBuilder.buildSuccessResponse(otpData, "Otp Sent success");
    }

    @Override
    public RemitResponse verifyOTP(OTPVerifyRequest request) throws RemitException {
        OTPEntity otpEntity = otpRepository.findFirstByUsernameAndTopicOrderByCreatedAtDesc(request.getUsername(), request.getTopic());
        if (otpEntity == null) {
            throw new RemitException("OTP001");
        }
        if (request.getCode()
                .length() != otpLength) {
            throw new RemitException("OTP002");
        }
        if (otpEntity.getStatus().equals(OTPStatusEnum.FAILED)) {
            return ServiceResponseBuilder.buildResponse("Otp expired.", HttpStatus.BAD_REQUEST);
        }
        long secondBetween = ChronoUnit.SECONDS.between(otpEntity.getCreatedAt(), LocalDateTime.now());

        if (secondBetween >= otpDuration) {
            otpEntity.setStatus(OTPStatusEnum.FAILED);
            otpRepository.save(otpEntity);
            return ServiceResponseBuilder.buildResponse("Otp expired.", HttpStatus.BAD_REQUEST);
        }
        if (!request.getCode()
                .equals(aesService.decrypt(otpEntity.getCode()))) {
            throw new RemitException("OTP004");
        }
        otpEntity.setStatus(OTPStatusEnum.VERIFIED);
        otpRepository.save(otpEntity);
        return ServiceResponseBuilder.buildSuccessResponse(null, "OTP verified successfully.");
    }

    @Override
    public RemitResponse getCommunicationsLog(CommunicationSearchFilterPaginationRequest request) {
        Pageable pageable = Helper.getPagination(request);
        Specification<CommunicationEntity> specification = CommunicationSpecification.getCommunications(request);
        Page<CommunicationEntity> communicationEntityPage = communicationRepository.findAll(specification, pageable);
        List<CommunicationEntity> communications = communicationEntityPage.getContent();
        List<CommunicationLogResponse> communicationLogResponses = communications.stream()
                .map(communicationEntity -> new ModelMapper().map(communicationEntity, CommunicationLogResponse.class))
                .toList();
        DatapaginationResponse datapaginationResponse = DatapaginationResponse.builder()
                .totalElementCount(communicationEntityPage.getTotalElements())
                .result(communicationLogResponses)
                .build();
        return ServiceResponseBuilder.buildSuccessResponse(datapaginationResponse);
    }

    @Override
    public RemitResponse getTopicEnums() {
        List<TopicEnumResponse> topicEnumResponses = new ArrayList<>();
        for (TopicEnum topicEnum : TopicEnum.values()) {
            TopicEnumResponse topicEnumResponse = TopicEnumResponse.builder()
                    .key(topicEnum.name())
                    .value(topicEnum.getValue())
                    .build();
            topicEnumResponses.add(topicEnumResponse);
        }
        return ServiceResponseBuilder.buildSuccessResponse(topicEnumResponses);
    }

}

