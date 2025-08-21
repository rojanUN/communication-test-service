package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.StatusEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommunicationSearchFilterPaginationRequest extends PaginationRequest {
    private String searchText;
    private StatusEnum status;
    private ChannelEnum type;
    private LanguageEnum language;
    private String topic;
    private String fromDate;
    private String toDate;
}
