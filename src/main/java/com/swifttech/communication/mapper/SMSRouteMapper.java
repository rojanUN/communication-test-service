package com.swifttech.communication.mapper;

/*
 * @Created At 12/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.entity.SMSRouteEntity;
import com.swifttech.communication.payload.request.SMSRouteRequest;
import com.swifttech.communication.payload.response.SMSRouteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SMSRouteMapper {

    SMSRouteMapper INSTANCE = Mappers.getMapper(SMSRouteMapper.class);

    @Mapping(source = "smsProvider.itemId", target = "smsProvider")
    SMSRouteEntity toEntity(SMSRouteRequest smsRouteRequest);

    @Mapping(source = "smsProvider.itemId", target = "smsProvider")
    SMSRouteEntity toEntity(SMSRouteRequest smsRouteRequest, @MappingTarget SMSRouteEntity smsRouteEntity);

    @Mapping(source = "smsProvider", target = "smsProvider.itemId")
    SMSRouteResponse toResponse(SMSRouteEntity smsRouteEntity);
}
