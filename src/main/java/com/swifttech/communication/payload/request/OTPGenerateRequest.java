package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.TopicEnum;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OTPGenerateRequest {
    private String userId;
    private String username;
    private Long mobile;
    private String email;
    private String countryCode;
    private TopicEnum topicEnum;
}
