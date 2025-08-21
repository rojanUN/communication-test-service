package com.swifttech.communication.payload.request;

/*
 * @Created At 11/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaginationRequest {

    private int pageNo;
    private int pageSize;
    private String sortBy;
    private String direction;
}
