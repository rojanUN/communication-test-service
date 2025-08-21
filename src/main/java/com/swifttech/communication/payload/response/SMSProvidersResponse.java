package com.swifttech.communication.payload.response;

/*
 * @Created At 12/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.enums.StatusEnum;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SMSProvidersResponse {

    private UUID id;
    private int priority;
    private StatusEnum status;
    private MasterCategoryItemResponse smsProvider;

}
