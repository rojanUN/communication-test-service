package com.swifttech.communication.enums;

/*
 * @Created At 24/03/2025
 * @Author suroj.awal
 */

import lombok.Getter;

@Getter
public enum ErrorCodeEnum {
    CUS001("Customer not found."),
    MT001("Message template not found."),
    MT002("Message template already exist."),
    MSG002("Message not exist."),
    MM001("Message mgmt not exist."),

    ;

    private final String value;
    ErrorCodeEnum(String value) {
        this.value = value;
    }
}
