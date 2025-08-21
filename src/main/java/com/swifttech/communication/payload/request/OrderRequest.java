package com.swifttech.communication.payload.request;

/*
 * @Created At 12/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class OrderRequest {

    private int priority;
    private UUID smsRouteId;
}
