package com.swifttech.core.exception.handler;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.ApiError;
import com.swifttech.core.model.RemitResponse;
import com.swifttech.core.model.Response;
import com.swifttech.core.util.MessageResolveUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
@Slf4j
public class ExceptionHandlerBaseController {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlerBaseController.class);

    @ExceptionHandler(RemitException.class)
    public ResponseEntity<Response> handleRemitsException(RemitException e) {
        logger.error(e.getMessage());
        return ResponseEntity.status(e.getHttpStatus())
                .body(ServiceResponseBuilder.buildFailResponse(e));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleException(Exception e) {
        logger.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ServiceResponseBuilder.buildUnknownFailResponse(e));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Response> handleException(HandlerMethodValidationException e) {
        logger.error(e.getMessage());
        List<ParameterErrors> bindingResult = e.getBeanResults();
        Map<String, List<String>> data = bindingResult.stream()
                .flatMap(result -> result.getFieldErrors().stream())
                .collect(Collectors.groupingBy(
                        FieldError::getField,
                        Collectors.mapping(DefaultMessageSourceResolvable::getDefaultMessage, Collectors.toList())
                ));

        RemitResponse remitResponse = new RemitResponse();
        remitResponse.setSuccess(false);
        remitResponse.setCode(String.valueOf(HttpStatus.UNPROCESSABLE_ENTITY.value()));
        remitResponse.setData(data);
        return ResponseEntity.badRequest()
                .body(remitResponse);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Response> handleResourceNotFoundException(NoResourceFoundException e) {
        logger.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ServiceResponseBuilder.buildUnknownFailResponse(e));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Response> s(final AuthenticationException e) {
        logger.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ServiceResponseBuilder.buildUnknownFailResponse(e));
    }

    @ExceptionHandler(WebClientResponseException.Forbidden.class)
    public ResponseEntity<Response> handleNotAuthorizedException(final WebClientResponseException.Forbidden e) {
        logger.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ServiceResponseBuilder.buildUnknownFailResponse(e));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Response> handleAccessDeniedException(final AccessDeniedException e) {
        logger.error(e.getMessage());
        RemitResponse remitResponse = new RemitResponse();
        remitResponse.setSuccess(false);
        remitResponse.setMessage(MessageResolveUtil.getMessage("PER004", LocaleContextHolder.getLocale()));
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(remitResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Response> handleDataIntegrityViolationException(final DataIntegrityViolationException e) {
        logger.error(e.getMessage());
        ApiError apiResponse = new ApiError();
        apiResponse.setSuccess(false);
        apiResponse.setMessage(MessageResolveUtil.getMessage("USR026", LocaleContextHolder.getLocale()));
        apiResponse.setDebugMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(apiResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RemitResponse> handleException(MethodArgumentNotValidException e) {
        logger.error(e.getMessage());
        BindingResult bindingResult = e.getBindingResult();
        Map<String, List<String>> errors = bindingResult.getAllErrors().stream()
                .collect(Collectors.groupingBy(error -> {
                    if (error instanceof FieldError fieldError) {
                        return fieldError.getField();
                    } else {
                        return error.getObjectName();
                    }
                }, Collectors.mapping(DefaultMessageSourceResolvable::getDefaultMessage, Collectors.toList())));
        RemitResponse remitResponse = new RemitResponse();
        remitResponse.setSuccess(false);
        remitResponse.setCode(String.valueOf(HttpStatus.UNPROCESSABLE_ENTITY.value()));
        remitResponse.setData(errors);
        return ResponseEntity.badRequest()
                .body(remitResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RemitResponse> handleHttpMessageNotReadableException(final HttpMessageNotReadableException e) {
        log.error("Message not readable", e);
        String detailedMessage = extractReadableErrorMessage(e);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ServiceResponseBuilder.buildFailResponseFromExceptionWithDetails(e, detailedMessage,
                        HttpStatus.BAD_REQUEST));
    }

    private String extractReadableErrorMessage(HttpMessageNotReadableException exception) {
        Throwable cause = exception.getCause();
        if (cause instanceof com.fasterxml.jackson.databind.exc.InvalidFormatException jacksonException) {
            Class<?> targetType = jacksonException.getTargetType();
            String typeName = targetType.getSimpleName();
            String invalidValue = jacksonException.getValue() != null ? jacksonException.getValue()
                    .toString() : "null";

            String acceptedValues;
            if (targetType.isEnum()) {
                acceptedValues = Arrays.toString(targetType.getEnumConstants());
            } else if (Number.class.isAssignableFrom(targetType)) {
                acceptedValues = "a valid number";
            } else if (Boolean.class.isAssignableFrom(targetType)) {
                acceptedValues = "'true' or 'false'";
            } else if (String.class.isAssignableFrom(targetType)) {
                acceptedValues = "a valid string";
            } else {
                acceptedValues = "a valid " + typeName;
            }
            return String.format("Invalid value '%s' for type %s. Accepted values: %s.", invalidValue, typeName,
                    acceptedValues);
        } else if (cause instanceof MismatchedInputException mismatchedInputException) {
            String targetType = mismatchedInputException.getTargetType()
                    .getSimpleName();
            String invalidValue = mismatchedInputException.getPath()
                    .stream()
                    .map(JsonMappingException.Reference::getFieldName)
                    .collect(Collectors.joining());
            return String.format("Please check your input. Valid request type for '%s' is '%s'", invalidValue,
                    targetType);
        } else if (cause instanceof com.fasterxml.jackson.core.JsonParseException jsonParseException) {
            String message = jsonParseException.getOriginalMessage();
            int line = jsonParseException.getLocation()
                    .getLineNr();
            int column = jsonParseException.getLocation()
                    .getColumnNr();
            return String.format("Please check your input. JSON parse error: %s at line %d, column %d.", message, line,
                    column);
        }
        return "Please check your input. Invalid request.";
    }


}
