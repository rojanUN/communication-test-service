package com.swifttech.communication.payload.request;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageTemplateDataRequest extends PaginationRequest{

    private String searchText;
    private String channel;
}
