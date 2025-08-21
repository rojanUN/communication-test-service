package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.TopicEnum;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OTPVerifyRequest {
    private String username;
    private String userId;
    private String code;
    private TopicEnum topic;
}
