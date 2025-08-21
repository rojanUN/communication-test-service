package com.swifttech.communication.service;

import com.swifttech.communication.payload.request.MFARequest;
import com.swifttech.communication.payload.request.MFAVerifyRequest;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;

public interface MfaService {
    RemitResponse verifyMFA(MFAVerifyRequest mfaVerifyRequest);
    RemitResponse generateQrAndOtp(MFARequest mfaRequest) throws RemitException;


}
