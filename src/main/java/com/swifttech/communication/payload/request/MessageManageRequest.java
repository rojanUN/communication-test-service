package com.swifttech.communication.payload.request;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.ChannelMode;
import com.swifttech.communication.enums.CustomerTypeEnum;
import com.swifttech.communication.enums.StatusEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MessageManageRequest {
    UUID messageId;
    String scheduleTime;
    boolean schedule;
    ChannelEnum channel;
    ChannelMode mode;
    CustomerIdRequest customer;
    String title;
    String message;
    String image;
    StatusEnum status;
    CustomerTypeEnum customerType;
    SpecificCustomerDetail customerDetail;
}
