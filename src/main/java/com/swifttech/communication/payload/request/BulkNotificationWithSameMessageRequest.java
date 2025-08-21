package com.swifttech.communication.payload.request;

/*
 * @Created At 27/11/2024
 * @Author ashim.gotame
 */

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BulkNotificationWithSameMessageRequest {

    List<String> fcmIds;
    MessageRequest messageRequest;

}
