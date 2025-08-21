package com.swifttech.core.model;

import lombok.*;

import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public final class ApiError extends Response implements Serializable {

    private String debugMessage;

    public ApiError(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
