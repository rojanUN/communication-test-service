package com.swifttech.communication.payload.request;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CustomerIdRequest {

    private List<String> data;
}
