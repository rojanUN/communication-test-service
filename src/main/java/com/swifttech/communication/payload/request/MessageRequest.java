package com.swifttech.communication.payload.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MessageRequest {

    private String title;
    private String body;
    private String priority = "high";
    private String image;
    private Map<String, String> data;
    private String fcmId;
}
