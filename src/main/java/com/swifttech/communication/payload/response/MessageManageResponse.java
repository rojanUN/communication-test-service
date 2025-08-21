package com.swifttech.communication.payload.response;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.ChannelMode;
import com.swifttech.communication.enums.CustomerTypeEnum;
import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.payload.request.CustomerIdRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageManageResponse {
    UUID id;
    boolean schedule;
    String scheduleTime;
    ChannelEnum channel;
    ChannelMode mode;
    CustomerIdRequest customer;
    String title;
    String message;
    String image;
    StatusEnum status;
    CustomerTypeEnum customerType;
    SpecificCustomerResponse customerDetail;
    String createdAt;
    String updatedAt;
    String createdBy;
    String updatedBy;
}
