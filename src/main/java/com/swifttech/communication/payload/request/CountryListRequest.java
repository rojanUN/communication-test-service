package com.swifttech.communication.payload.request;

/*
 * @Created At 24/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class CountryListRequest {

    private List<UUID> countryIds;
}
