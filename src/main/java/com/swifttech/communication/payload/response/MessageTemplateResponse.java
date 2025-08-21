package com.swifttech.communication.payload.response;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.enums.TopicEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageTemplateResponse {
    UUID id;
    ChannelEnum channel;
    TopicEnum module;
    String language;
    String title;
    String subject;
    String body;
    StatusEnum status;
    String image;
    String createdAt;
    String updatedAt;
    String createdBy;
    String updatedBy;
}
