package com.swifttech.core.exception;

import com.swifttech.core.util.ExceptionUtil;
import com.swifttech.core.util.MessageResolveUtil;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

import java.util.List;


@Getter
@Setter
public class RemitException extends RuntimeException {

    private final String code;
    private final HttpStatus httpStatus;
    private final String debugMessage;

    public RemitException(String code) {
        super(MessageResolveUtil.getMessage(code, LocaleContextHolder.getLocale()));
        this.code = code;
        this.httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        this.debugMessage = "";
    }

    public RemitException(String code, List<String> param) {
        super(String.format(MessageResolveUtil.getMessage(code, LocaleContextHolder.getLocale()), String.join(",", param)));
        this.code = code;
        this.httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        this.debugMessage = "";
    }

    public RemitException(String code, String message) {
        super(message);
        this.code = code;
        this.httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        this.debugMessage = "";
    }

    public RemitException(String code, Throwable throwable) {
        super(throwable.getMessage());
        this.code = code;
        this.httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        this.debugMessage = ExceptionUtil.getStackTraceString(throwable);
    }

    public RemitException(Throwable throwable){
        super(throwable.getMessage());
        this.code = "";
        this.httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        this.debugMessage = ExceptionUtil.getStackTraceString(throwable);
    }

    public RemitException(String code, HttpStatus httpStatus) {
        super(MessageResolveUtil.getMessage(code, LocaleContextHolder.getLocale()));
        this.code = code;
        this.httpStatus = httpStatus;
        this.debugMessage = "";
    }

    public RemitException(String code, HttpStatus httpStatus, String debugMessage) {
        super(MessageResolveUtil.getMessage(code, LocaleContextHolder.getLocale()));
        this.code = code;
        this.httpStatus = httpStatus;
        this.debugMessage = debugMessage;
    }
}
