package com.bayzdelivery.model.enums;

public enum ResponseCode {
    // Success
    SUCCESS("00"),

    // Generic errors
    INTERNAL_SERVER_ERROR("500"),
    BAD_REQUEST("400"),
    UNAUTHORIZED("401"),
    FORBIDDEN("403"),
    NOT_FOUND("404"),

    // Business-specific (your delivery app)
    DELIVERY_NOT_FOUND("D001"),
    DELIVERY_MAN_BUSY("D002"),
    CUSTOMER_NOT_FOUND("D003"),
    INVALID_REQUEST("D004");

    private final String code;

    ResponseCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
