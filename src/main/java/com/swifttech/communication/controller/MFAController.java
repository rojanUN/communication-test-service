package com.swifttech.communication.controller;

/*
 * @Created At 21/05/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.payload.request.MFARequest;
import com.swifttech.communication.payload.request.MFAVerifyRequest;
import com.swifttech.communication.service.MfaService;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CommunicationRestController
@RequiredArgsConstructor
public class MFAController {

    private final MfaService mfaService;

    @PostMapping("/generateMfaCode")
    public ResponseEntity<RemitResponse> generateQrAndOtp(@RequestBody MFARequest mfaRequest) throws Exception {
        return ResponseEntity.ok(mfaService.generateQrAndOtp(mfaRequest));
    }

    @PostMapping("/generateMfaCode/micro")
    public ResponseEntity<RemitResponse> generateQrAndMicroOtp(@RequestBody MFARequest mfaRequest) throws Exception {
        return ResponseEntity.ok(mfaService.generateQrAndOtp(mfaRequest));
    }

    @PostMapping("/verifyMfaCode")
    public ResponseEntity<RemitResponse> verifyMfaCode(@RequestBody MFAVerifyRequest verifyRequest) {
        return ResponseEntity.ok(mfaService.verifyMFA(verifyRequest));
    }

    @PostMapping("/verifyMfaCode/micro")
    public ResponseEntity<RemitResponse> verifyMicroMfaCode(@RequestBody MFAVerifyRequest verifyRequest) {
        return ResponseEntity.ok(mfaService.verifyMFA(verifyRequest));
    }
}
