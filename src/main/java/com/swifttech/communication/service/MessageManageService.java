package com.swifttech.communication.service;

import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.MessageDataRequest;
import com.swifttech.communication.payload.request.MessageManageRequest;
import com.swifttech.communication.payload.response.DatapaginationResponse;
import com.swifttech.communication.payload.response.MessageManageResponse;

import java.io.IOException;
import java.util.UUID;

/**
 * @author manohar.bhattarai on 4/29/2024
 */
public interface MessageManageService {
    void createMessageManage(MessageManageRequest request) throws IOException, ClassNotFoundException;

    void updateMessageManage(MessageManageRequest request);

    DatapaginationResponse getAllMessages(MessageDataRequest request);

    void changeStatus(ChangeStatusRequest request);

    MessageManageResponse getMessageManageById(UUID id);
}
