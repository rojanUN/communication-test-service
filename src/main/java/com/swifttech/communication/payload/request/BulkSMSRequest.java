package com.swifttech.communication.payload.request;

/*
 * @Created At 18/06/2024
 * @Author binod.nakhan
 */

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BulkSMSRequest {

    private Long mobile;
    private String message;
}
