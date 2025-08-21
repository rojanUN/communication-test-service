package com.swifttech.communication.payload.response;

/*
 * @Created At 18/12/2024
 * @Author ashim.gotame
 */

import com.swifttech.communication.payload.request.MessageCustomRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerNotificationResponse {

    private MessageCustomRequest message;
    private Boolean isRead;
    private UUID id;
    private String createdDate;

}
