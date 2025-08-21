package com.swifttech.communication.mapper;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.entity.MessageManageEntity;
import com.swifttech.communication.payload.request.MessageManageRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MessageManageMapper {

    MessageManageMapper INSTANCE = Mappers.getMapper(MessageManageMapper.class);

    MessageManageEntity toEntity(MessageManageRequest request);

    MessageManageEntity toEntity(MessageManageRequest request, @MappingTarget MessageManageEntity entity);

}
