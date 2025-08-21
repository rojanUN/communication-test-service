package com.swifttech.communication.controller;

import com.swifttech.communication.annotation.CommunicationRestController;
import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.OrderRequest;
import com.swifttech.communication.payload.request.SMSRouteRequest;
import com.swifttech.communication.service.SMSRouteService;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.model.RemitResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Slf4j
@CommunicationRestController
@RequiredArgsConstructor
@Tag(name = "SMS Route API")
public class SMSRouteController {

    private final SMSRouteService smsRouteService;

    @Operation(summary = "Create New SMS Route", description = """
            Creates new SMS route
            """)
    @ApiResponse(responseCode = "500", description = "Failed Operation")
    @PostMapping("/sms-route/create")
    public ResponseEntity<RemitResponse> createSMSRoute(@RequestBody SMSRouteRequest request) {
      smsRouteService.createSMSRoute(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "SMS route created successfully"));
    }

    @Operation(summary = "Update Existing SMS Route", description = """
            Updates existing SMS route
            """)
    @ApiResponse(responseCode = "500", description = "Failed Operation")
    @PutMapping("/sms-route/update")
    public ResponseEntity<RemitResponse> updateSMSRoute(@RequestBody List<OrderRequest> request) {
        smsRouteService.updateSMSRouteOrder(request);
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(null, "SMS route updated successfully"));
    }

    @Operation(summary = "Get All SMS Routes")
    @ApiResponse(responseCode = "500", description = "Failed Operation")
    @GetMapping("/sms-route/all")
    public ResponseEntity<RemitResponse> getAllSMSRoutes() {
        return ResponseEntity.ok(ServiceResponseBuilder.buildSuccessResponse(smsRouteService.getAllSMSRoutes()));
    }

    @Operation(summary = "Get Existing SMS Route by id")
    @ApiResponse(responseCode = "500", description = "Failed Operation")
    @PutMapping("/sms-route/change-status")
    public ResponseEntity<RemitResponse> changeStatus(@RequestBody ChangeStatusRequest request) {
        smsRouteService.changeStatus(request);
        return ResponseEntity.ok(
                ServiceResponseBuilder.buildSuccessResponse(null, "SMS Route status changed successfully"));
    }

}
