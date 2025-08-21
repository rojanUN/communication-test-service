package com.swifttech.communication.payload.response;

/*
 * @Created At 18/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.enums.PlatformEnum;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SpecificCustomerResponse {

    private CountryResponse country;
    private MasterCategoryItemResponse gender;
    private PlatformEnum platform;
}
