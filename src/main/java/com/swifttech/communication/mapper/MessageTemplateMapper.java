package com.swifttech.communication.mapper;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.entity.MessageTemplateEntity;
import com.swifttech.communication.payload.request.MessageTemplateRequest;
import com.swifttech.communication.payload.response.MessageTemplateResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MessageTemplateMapper {

    MessageTemplateMapper INSTANCE = Mappers.getMapper(MessageTemplateMapper.class);

    MessageTemplateEntity toEntity(MessageTemplateRequest messageTemplateRequest);

    MessageTemplateResponse toResponse(MessageTemplateEntity messageTemplateEntity);

    MessageTemplateEntity toEntity(MessageTemplateRequest messageTemplateRequest, @MappingTarget MessageTemplateEntity messageTemplateEntity);

}
