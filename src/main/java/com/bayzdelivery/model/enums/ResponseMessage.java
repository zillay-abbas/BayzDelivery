package com.bayzdelivery.model.enums;


public enum ResponseMessage {

    // Success
    SUCCESS("Request processed successfully"),

    // Generic errors
    INTERNAL_SERVER_ERROR("Something went wrong"),
    BAD_REQUEST("Invalid request"),
    UNAUTHORIZED("Unauthorized access"),
    FORBIDDEN("Access denied"),
    NOT_FOUND("Resource not found"),

    // Business-specific
    DELIVERY_NOT_FOUND("Delivery not found"),
    DELIVERY_MAN_BUSY("Delivery man is already handling another order"),
    CUSTOMER_NOT_FOUND("Customer not found"),
    INVALID_REQUEST("Request validation failed");

    private final String message;

    ResponseMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
