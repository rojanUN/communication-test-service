package com.swifttech.communication.payload.response;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnumResponse {

    private String key;
    private String value;
}
