package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.enums.TopicEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MessageTemplateRequest {
    UUID templateId;
    ChannelEnum channel;
    TopicEnum module;
    LanguageEnum language;
    String title;
    String subject;
    String body;
    StatusEnum status;
    String image;
}
