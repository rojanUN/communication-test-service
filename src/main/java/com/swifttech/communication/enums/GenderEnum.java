package com.swifttech.communication.enums;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;

@Getter
public enum GenderEnum {

    MALE("Male"),
    FEMALE("Female");

    private final String value;

    GenderEnum(String value) {
        this.value = value;
    }
}
