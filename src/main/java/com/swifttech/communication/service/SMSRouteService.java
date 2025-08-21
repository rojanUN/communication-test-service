package com.swifttech.communication.service;

import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.OrderRequest;
import com.swifttech.communication.payload.request.SMSRouteRequest;
import com.swifttech.communication.payload.response.SMSProvidersResponse;

import java.util.List;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
public interface SMSRouteService {

    void createSMSRoute(SMSRouteRequest smsRouteRequest);

    void updateSMSRouteOrder(List<OrderRequest> request);

    List<SMSProvidersResponse> getAllSMSRoutes();

    void changeStatus(ChangeStatusRequest request);
}
