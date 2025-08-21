package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.TopicEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageSentRequest {
    private TopicEnum topic;
    private String username;
    private String countryCode;
    private LanguageEnum language;
    private ChannelEnum type;
    private Map<String, String> data;
}
