package com.swifttech.communication.service.impl;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.entity.MessageDetailEntity;
import com.swifttech.communication.entity.MessageEntity;
import com.swifttech.communication.entity.MessageTemplateEntity;
import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.ErrorCodeEnum;
import com.swifttech.communication.mapper.MessageTemplateMapper;
import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.MessageTemplateDataRequest;
import com.swifttech.communication.payload.request.MessageTemplateRequest;
import com.swifttech.communication.payload.response.DatapaginationResponse;
import com.swifttech.communication.payload.response.MessageTemplateResponse;
import com.swifttech.communication.payload.response.UserList;
import com.swifttech.communication.record.EmailRecord;
import com.swifttech.communication.record.MessageRecord;
import com.swifttech.communication.record.NotificationRecord;
import com.swifttech.communication.record.SmsRecord;
import com.swifttech.communication.repository.MessageDetailRepository;
import com.swifttech.communication.repository.MessageRepository;
import com.swifttech.communication.repository.MessageTemplateRepository;
import com.swifttech.communication.service.MessageTemplateService;
import com.swifttech.communication.service.specification.MessageTemplateSpecification;
import com.swifttech.communication.util.Constant;
import com.swifttech.communication.util.Helper;
import com.swifttech.core.entity.BaseAuditEntity;
import com.swifttech.core.exception.RemitException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageTemplateServiceImpl implements MessageTemplateService {

    private final MessageTemplateRepository messageTemplateRepository;
    private final MessageRepository messageRepository;
    private final MessageDetailRepository messageDetailRepository;
    private final Helper helper;

    @Override
    public void createMessageTemplate(MessageTemplateRequest request) {
        MessageTemplateEntity messageTemplate = messageTemplateRepository.findByChannelAndModuleAndLanguage(request.getChannel(), request.getModule(), request.getLanguage());
        if (messageTemplate != null) {
            throw new RemitException(ErrorCodeEnum.MT001.name());
        }
        messageTemplate = MessageTemplateMapper.INSTANCE.toEntity(request);
        MessageEntity message = MessageEntity.builder().topic(request.getModule()).status(request.getStatus()).enableSms(Objects.equals(request.getChannel(), ChannelEnum.SMS)).enableNotification(Objects.equals(request.getChannel(), ChannelEnum.NOTIFICATION)).enableEmail(Objects.equals(request.getChannel(), ChannelEnum.EMAIL)).language(request.getLanguage()).channel(request.getChannel()).build();
        EmailRecord emailRecord = new EmailRecord(request.getSubject(), request.getBody());
        SmsRecord smsRecord = new SmsRecord(request.getBody());
        NotificationRecord notificationRecord = new NotificationRecord(request.getSubject(), request.getBody());
        MessageRecord messageRecord = new MessageRecord(emailRecord, smsRecord, notificationRecord);
        MessageDetailEntity messageDetail = MessageDetailEntity.builder().language(request.getLanguage()).message(message).details(messageRecord).build();
        message.setMessages(Collections.singletonList(messageDetail));
        messageTemplateRepository.save(messageTemplate);
        messageRepository.save(message);
    }

    @Override
    public void updateMessageTemplate(MessageTemplateRequest request) {
        MessageTemplateEntity messageTemplate = messageTemplateRepository.findById(request.getTemplateId()).orElseThrow(()
                -> new RemitException(ErrorCodeEnum.MT002.name()));
        if (messageTemplateRepository.findByChannelAndModuleAndLanguageAndIdNot(request.getChannel(), request.getModule(), request.getLanguage(), messageTemplate.getId()) != null) {
            throw new RemitException(ErrorCodeEnum.MT001.name());
        }
        MessageEntity message = messageRepository.findByTopicAndLanguageAndChannel(messageTemplate.getModule(), messageTemplate.getLanguage(), messageTemplate.getChannel());
        if (message == null) {
            throw new RemitException(ErrorCodeEnum.MSG002.name());
        }
        MessageDetailEntity messageDetail = messageDetailRepository.findByMessage(message);

        messageTemplate = MessageTemplateMapper.INSTANCE.toEntity(request, messageTemplate);
        message.setEnableEmail(request.getChannel() != null && request.getChannel().equals(ChannelEnum.EMAIL));
        message.setEnableNotification(request.getChannel().equals(ChannelEnum.NOTIFICATION));
        message.setEnableSms(request.getChannel().equals(ChannelEnum.SMS));
        message.setTopic(request.getModule());
        message.setLanguage(request.getLanguage());
        message.setStatus(request.getStatus());
        message.setChannel(request.getChannel());

        EmailRecord emailRecord = new EmailRecord(request.getSubject(), request.getBody());
        SmsRecord smsRecord = new SmsRecord(request.getBody());
        NotificationRecord notificationRecord = new NotificationRecord(request.getSubject(), request.getBody());
        MessageRecord messageRecord = new MessageRecord(emailRecord, smsRecord, notificationRecord);
        messageDetail.setLanguage(request.getLanguage());
        messageDetail.setMessage(message);
        messageDetail.setDetails(messageRecord);
        List<MessageDetailEntity> messageDetails = new ArrayList<>(Collections.singletonList(messageDetail));
        message.setMessages(messageDetails);
        messageRepository.save(message);
        messageTemplateRepository.save(messageTemplate);

    }

    @Override
    public DatapaginationResponse getAllMessageTemplates(MessageTemplateDataRequest request) {
        Pageable pageable = PageRequest.of(request.getPageNo(), request.getPageSize(),
                Sort.by(Objects.equals(request.getDirection(), "asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                        request.getSortBy() == null ? "createdAt" : request.getSortBy()));
        Specification<MessageTemplateEntity> specification = MessageTemplateSpecification.messageTemplate(request);
        Page<MessageTemplateEntity> messageTemplatePage = messageTemplateRepository.findAll(specification, pageable);
        List<MessageTemplateEntity> messageTemplates = messageTemplatePage.getContent();

        String systemDateFormat = helper.extractSystemDateFormat();
        List<UUID> createdById = messageTemplates.stream().map(BaseAuditEntity::getCreatedBy).filter(Objects::nonNull).toList();
        List<UUID> updatedById = messageTemplates.stream().map(BaseAuditEntity::getModifiedBy).filter(Objects::nonNull).toList();
        List<UserList> user1 = helper.getCreatedBy(createdById);
        List<UserList> user2 = helper.getUpdatedBy(updatedById);
        Map<UUID, UserList> createdBy = user1.stream().collect(Collectors.toMap(UserList::getId, Function.identity()));
        Map<UUID, UserList> updatedBy = user2.stream().collect(Collectors.toMap(UserList::getId, Function.identity()));


        List<MessageTemplateResponse> messageTemplateResponse = messageTemplates.stream().map(m -> {
            MessageTemplateResponse messageTemplate = MessageTemplateMapper.INSTANCE.toResponse(m);

            LocalDateTime createdAt = m.getCreatedAt();
            LocalDateTime updatedAt = m.getLastModifiedAt();
            String formattedCreatedAt = createdAt != null ? helper.formatDateTime(createdAt, systemDateFormat) : null;
            String formattedUpdatedAt = updatedAt != null ? helper.formatDateTime(updatedAt, systemDateFormat) : null;
            messageTemplate.setCreatedAt(formattedCreatedAt);
            messageTemplate.setUpdatedAt(formattedUpdatedAt);
            UserList createdByUser = createdBy.get(m.getCreatedBy());
            if (createdByUser != null) {
                messageTemplate.setCreatedBy(createdByUser.getName());
            }
            UserList updatedByUser = updatedBy.get(m.getModifiedBy());
            if (updatedByUser != null) {
                messageTemplate.setUpdatedBy(updatedByUser.getName());
            }
            messageTemplate.setLanguage(m.getLanguage().getValue());
            return messageTemplate;
        }).toList();
        return DatapaginationResponse.builder().totalElementCount(messageTemplatePage.getTotalElements()).result(messageTemplateResponse).build();
    }

    @Override
    public MessageTemplateResponse getMessageTemplateById(UUID id) {
        MessageTemplateEntity messageTemplate = messageTemplateRepository.findById(id).orElseThrow(() -> new RemitException(ErrorCodeEnum.MT002.name()));
        return MessageTemplateMapper.INSTANCE.toResponse(messageTemplate);
    }

    @Override
    public void changeStatus(ChangeStatusRequest request) {
        MessageTemplateEntity messageTemplate = messageTemplateRepository.findById(request.getId()).orElseThrow(() -> new RemitException(ErrorCodeEnum.MT002.name()));
        messageTemplate.setStatus(request.getStatus());
        messageTemplateRepository.save(messageTemplate);
    }
}
