package com.swifttech.communication.controller;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.ParameterEnum;
import com.swifttech.communication.enums.TopicEnum;
import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.MessageTemplateDataRequest;
import com.swifttech.communication.payload.request.MessageTemplateRequest;
import com.swifttech.communication.payload.response.EnumResponse;
import com.swifttech.communication.service.MessageTemplateService;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.model.RemitResponse;
import com.swifttech.core.model.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@CommunicationRestController
@RequiredArgsConstructor
public class MessageTemplateController {

    private final MessageTemplateService messageTemplateService;

    @GetMapping("/language")
    public ResponseEntity<RemitResponse> language() {
        List<EnumResponse> enums = new ArrayList<>();
        for (LanguageEnum language : LanguageEnum.values()) {
            EnumResponse enumResponse = EnumResponse.builder()
                    .key(language.name())
                    .value(language.getValue())
                    .build();
            enums.add(enumResponse);
        }
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(enums));
    }

    @GetMapping("/module")
    public ResponseEntity<RemitResponse> module() {
        List<EnumResponse> enums = new ArrayList<>();
        for (TopicEnum topic : TopicEnum.values()) {
            EnumResponse enumResponse = EnumResponse.builder()
                    .key(topic.name())
                    .value(topic.getValue())
                    .build();
            enums.add(enumResponse);
        }
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(enums));
    }

    @GetMapping("/parameter")
    public ResponseEntity<RemitResponse> parameter() {
        List<EnumResponse> enums = new ArrayList<>();
        for (ParameterEnum parameter : ParameterEnum.values()) {
            EnumResponse enumResponse = EnumResponse.builder()
                    .key(parameter.name())
                    .value(parameter.getValue())
                    .build();
            enums.add(enumResponse);
        }
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(enums));
    }

    @PostMapping("/create/message/template")
    public ResponseEntity<RemitResponse> createTemplate(@RequestBody MessageTemplateRequest request) {
        messageTemplateService.createMessageTemplate(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message Template Created success."));
    }

    @PutMapping("/update/message/template")
    public ResponseEntity<RemitResponse> updateTemplate(@RequestBody MessageTemplateRequest request) {
        messageTemplateService.updateMessageTemplate(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message Template Updated success."));
    }

    @PostMapping("/message/template/list")
    public ResponseEntity<RemitResponse> messageTemplateList(@RequestBody MessageTemplateDataRequest request) {
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(messageTemplateService.getAllMessageTemplates(request)));
    }

    @GetMapping("/message/template/detail")
    public ResponseEntity<RemitResponse> messageTemplateDetail(@RequestHeader UUID templateId) {
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(messageTemplateService.getMessageTemplateById(templateId)));

    }

    @PutMapping("/change-status/message/template")
    public ResponseEntity<RemitResponse> changeStatus(@RequestBody ChangeStatusRequest request) {
        messageTemplateService.changeStatus(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "Message Template Status changed success."));
    }

}
