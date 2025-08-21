package com.swifttech.communication.service;

import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.MessageTemplateDataRequest;
import com.swifttech.communication.payload.request.MessageTemplateRequest;
import com.swifttech.communication.payload.response.DatapaginationResponse;
import com.swifttech.communication.payload.response.MessageTemplateResponse;

import java.util.UUID;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
public interface MessageTemplateService {

    void createMessageTemplate(MessageTemplateRequest request);

    void updateMessageTemplate(MessageTemplateRequest request);

    DatapaginationResponse getAllMessageTemplates(MessageTemplateDataRequest request);

    MessageTemplateResponse getMessageTemplateById(UUID id);

    void changeStatus(ChangeStatusRequest request);
}
