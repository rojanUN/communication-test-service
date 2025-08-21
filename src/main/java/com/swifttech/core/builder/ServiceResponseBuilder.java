package com.swifttech.core.builder;

import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.ApiError;
import com.swifttech.core.model.RemitResponse;
import com.swifttech.core.util.ExceptionUtil;
import com.swifttech.core.util.I18nUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class ServiceResponseBuilder {

    private ServiceResponseBuilder () {}

    public static RemitResponse buildSuccessResponse(Object o) {
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.TRUE);
        response.setData(o);
        return response;
    }

    public static RemitResponse buildSuccessResponse(Object o, String message) {
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.TRUE);
        response.setData(o);
        response.setMessage(I18nUtils.messageResolver(message));
        return response;
    }

    public static RemitResponse buildSuccessResponse(String message) {
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.TRUE);
        response.setMessage(I18nUtils.messageResolver(message));
        return response;
    }

    public static ApiError buildFailResponse(RemitException exception) {
        ApiError response = new ApiError();
        response.setSuccess(Boolean.FALSE);
        response.setCode(exception.getCode());
        response.setMessage(exception.getMessage());
        return response;

    }

    public static RemitResponse buildFailResponse(String message) {
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.FALSE);
        response.setMessage(I18nUtils.messageResolver(message));
        return response;

    }

    public static ApiError buildUnknownFailResponse(Exception exception) {
        ApiError response = new ApiError();
        response.setSuccess(Boolean.FALSE);
        response.setCode("000000");
        response.setMessage(exception.getMessage());
        response.setDebugMessage(ExceptionUtil.getStackTraceString(exception));
        return response;

    }

    public static RemitResponse buildResponse(String message, HttpStatus httpStatus) {
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.FALSE);
        response.setMessage(I18nUtils.messageResolver(message));
        response.setHttpStatus(httpStatus);
        return response;
    }

    public static RemitResponse buildFailResponseFromExceptionWithDetails(Exception exception, String message,
                                                                          HttpStatus httpStatus) {
        log.error("Error: "+ exception.getMessage());
        RemitResponse response = new RemitResponse();
        response.setSuccess(Boolean.FALSE);
        response.setCode("000000");
        response.setMessage(I18nUtils.messageResolver(message));
        response.setHttpStatus(httpStatus);
        return response;
    }

}
