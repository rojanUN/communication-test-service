package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.ChannelEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommunicationDetailRequest {
    private String subject;
    private String body;
    private ChannelEnum type;
}
