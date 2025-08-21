package com.swifttech.communication.payload.request;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.enums.PlatformEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class SpecificCustomerDetail {

    private UUID country;
    @Enumerated(EnumType.STRING)
    private PlatformEnum platform;
    GeneralRequest gender;
}
