package com.swifttech.core.util;

import com.swifttech.communication.communication.MasterServiceCommunication;
import com.swifttech.communication.enums.MessageTypeEnum;
import com.swifttech.communication.payload.request.AppMessageRequest;
import com.swifttech.communication.payload.response.MessageResponse;
import com.swifttech.core.model.RemitResponse;
import lombok.NonNull;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.lang.reflect.Type;
import java.text.MessageFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class MessageResolveUtil implements ApplicationContextAware {
    private static ApplicationContext context;

    public static String getMessage(String key, Locale locale, Object... args) {
        AppMessageRequest appMessageRequest = AppMessageRequest.builder()
                .messageType(MessageTypeEnum.SUCCESS)
                .locale(locale.getLanguage().toUpperCase())
                .build();
        RemitResponse response = getRepository().getMessage(appMessageRequest);
        Type messageList = new TypeToken<List<MessageResponse>>() {
        }.getType();
        if (response.isSuccess() && response.getData() != null) {
            List<MessageResponse> messages = new ModelMapper().map(response.getData(), messageList);
            Map<String, List<MessageResponse>> groupedMessages = messages.stream()
                    .collect(Collectors.groupingBy(MessageResponse::getCode));
            List<MessageResponse> messageGroup = groupedMessages.get(key);
            if (messageGroup != null) {
                return messageGroup.stream()
                        .map(msg -> msg.getLanguageSpecificMessage() != null ? MessageFormat.format(msg.getLanguageSpecificMessage(), args) : null)
                        .filter(Objects::nonNull)
                        .findFirst()
                        .orElseGet(() -> messageGroup.stream()
                                .map(msg -> msg.getDefaultEnglishMessage() != null ? MessageFormat.format(msg.getDefaultEnglishMessage(), args) : null)
                                .filter(Objects::nonNull)
                                .findFirst()
                                .orElse("FAILED"));
            }

        }
        return "SUCCESS";
    }

    private static MasterServiceCommunication getRepository() {
        if (context == null) {
            throw new IllegalStateException("Application context is not initialized");
        }
        return context.getBean(MasterServiceCommunication.class);
    }

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        synchronized (MessageResolveUtil.class) {
            if (MessageResolveUtil.context == null) {
                MessageResolveUtil.context = applicationContext;
            }
        }
    }
}
