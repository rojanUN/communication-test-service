package com.swifttech.communication.controller;

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.enums.PlatformEnum;
import com.swifttech.communication.payload.request.CommunicationRequest;
import com.swifttech.communication.payload.request.CommunicationSearchFilterPaginationRequest;
import com.swifttech.communication.payload.request.OTPVerifyRequest;
import com.swifttech.communication.service.CommunicationService;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CommunicationRestController
@RequiredArgsConstructor
public class CommunicationController {

    private final CommunicationService communicationService;

    @PostMapping("/send")
    public ResponseEntity<RemitResponse> sendMessage(
            @RequestHeader(name = "User-Id", required = false) String userId,
            @RequestHeader(name = "Device-Id", required = false) String deviceId,
            @RequestHeader(name = "Device-Type", required = false) String deviceType,
            @RequestHeader(name = "Device-Version", required = false) String deviceVersion,
            @RequestHeader(name = "Channel-Id", required = false) String channelId,
            @RequestBody CommunicationRequest request) throws RemitException {
        communicationService.send(request);
        return ResponseEntity.ok()
                .body(ServiceResponseBuilder.buildSuccessResponse("Message sent successfully."));
    }

    @PostMapping("/send/micro")
    public ResponseEntity<RemitResponse> sendMicroMessage(
            @RequestHeader(name = "User-Id", required = false) String userId,
            @RequestHeader(name = "Device-Id", required = false) String deviceId,
            @RequestHeader(name = "Device-Type", required = false) String deviceType,
            @RequestHeader(name = "Device-Version", required = false) String deviceVersion,
            @RequestHeader(name = "Channel-Id", required = false) String channelId,
            @RequestBody CommunicationRequest request) throws RemitException {
        request.setPlatform(PlatformEnum.WEB);
        communicationService.send(request);
        return ResponseEntity.ok()
                .body(ServiceResponseBuilder.buildSuccessResponse("Message sent successfully."));
    }

    @PostMapping("/generateOTP")
    public ResponseEntity<RemitResponse> generateOTP(
            @RequestHeader(name = "User-Id", required = false) String userId,
            @RequestHeader(name = "Device-Id", required = false) String deviceId,
            @RequestHeader(name = "Device-Type", required = false) String deviceType,
            @RequestHeader(name = "Device-Version", required = false) String deviceVersion,
            @RequestHeader(name = "Channel-Id", required = false) String channelId,
            @RequestBody CommunicationRequest request) throws RemitException {
        return ResponseEntity.ok()
                .body(communicationService.generateOTP(request));
    }

    @PostMapping("/generateOTP/micro")
    public ResponseEntity<RemitResponse> generateMicroOTP(
            @RequestHeader(name = "User-Id", required = false) String userId,
            @RequestHeader(name = "Device-Id", required = false) String deviceId,
            @RequestHeader(name = "Device-Type", required = false) String deviceType,
            @RequestHeader(name = "Device-Version", required = false) String deviceVersion,
            @RequestHeader(name = "Channel-Id", required = false) String channelId,
            @RequestBody CommunicationRequest request) throws RemitException {
        return ResponseEntity.ok()
                .body(communicationService.generateOTP(request));
    }

    @PostMapping("/verifyOTP")
    public ResponseEntity<RemitResponse> verifyOTP(
            @RequestHeader(name = "User-Id", required = false) String userId,
            @RequestHeader(name = "Device-Id", required = false) String deviceId,
            @RequestHeader(name = "Device-Type", required = false) String deviceType,
            @RequestHeader(name = "Device-Version", required = false) String deviceVersion,
            @RequestHeader(name = "Channel-Id", required = false) String channelId,
            @RequestBody OTPVerifyRequest request) throws RemitException {
        return ResponseEntity.ok()
                .body(communicationService.verifyOTP(request));
    }

    @PostMapping("/logs")
    public ResponseEntity<RemitResponse> getCommunicationsLog(@RequestBody CommunicationSearchFilterPaginationRequest request) {
        return ResponseEntity.ok(communicationService.getCommunicationsLog(request));
    }

    @GetMapping("/topic")
    public ResponseEntity<RemitResponse> getTopicEnums() {
        return ResponseEntity.ok(communicationService.getTopicEnums());
    }

}
