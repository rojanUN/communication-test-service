package com.swifttech.communication.payload.request;

/*
 * @Created At 21/05/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MFARequest {

    private String secret;
}
