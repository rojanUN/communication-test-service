package com.swifttech.core.model;


@FunctionalInterface
public interface Codes {

    ApiError pick(String code);
}
