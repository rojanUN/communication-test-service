package com.swifttech.communication.controller;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.MessageDataRequest;
import com.swifttech.communication.payload.request.MessageManageRequest;
import com.swifttech.communication.service.MessageManageService;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.model.RemitResponse;
import com.swifttech.core.model.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.UUID;

@CommunicationRestController
@RequiredArgsConstructor
public class MessageManageController {

    private final MessageManageService messageManageService;

    @PostMapping("/create/message")
    public ResponseEntity<RemitResponse> createMessage(@RequestBody MessageManageRequest request) throws IOException, ClassNotFoundException {
        messageManageService.createMessageManage(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message created success"));
    }

    @PostMapping("/message/list")
    public ResponseEntity<RemitResponse> messageList(@RequestBody MessageDataRequest request) {
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(messageManageService.getAllMessages(request)));

    }

    @PutMapping("/update/message")
    public ResponseEntity<RemitResponse> updateMessage(@RequestBody MessageManageRequest request) {
        messageManageService.updateMessageManage(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message updated success"));
    }

    @PutMapping("/change-status/message")
    public ResponseEntity<RemitResponse> changeStatus(@RequestBody ChangeStatusRequest request) {
        messageManageService.changeStatus(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message status changed success"));
    }


    @GetMapping("/message/detail")
    public ResponseEntity<Response> messages(@RequestHeader UUID messageId) {
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(messageManageService.getMessageManageById(messageId)));
    }
}
