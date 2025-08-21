package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.StatusEnum;
import lombok.*;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SMSRouteRequest {

    private GeneralRequest smsProvider;
    private StatusEnum status;
    private int priority;

}
