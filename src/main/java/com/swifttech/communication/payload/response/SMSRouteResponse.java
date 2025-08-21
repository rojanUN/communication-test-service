package com.swifttech.communication.payload.response;

import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.payload.request.GeneralRequest;
import lombok.*;

import java.util.UUID;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SMSRouteResponse {

    private UUID id;
    private GeneralRequest smsProvider;
    private int order;
    private StatusEnum status;

}
