package com.swifttech.communication.service;

import com.swifttech.communication.payload.request.CommunicationRequest;
import com.swifttech.communication.payload.request.CommunicationSearchFilterPaginationRequest;
import com.swifttech.communication.payload.request.OTPVerifyRequest;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;

import java.io.IOException;

public interface CommunicationService {
    String send(CommunicationRequest request) throws RemitException;

    RemitResponse generateOTP(CommunicationRequest request) throws RemitException;

    RemitResponse verifyOTP(OTPVerifyRequest request) throws RemitException;

    RemitResponse getCommunicationsLog(CommunicationSearchFilterPaginationRequest request);

    RemitResponse getTopicEnums();
}
