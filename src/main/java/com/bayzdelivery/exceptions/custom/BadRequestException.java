package com.bayzdelivery.exceptions.custom;

import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;

// BadRequestException.java
public class BadRequestException extends RuntimeException {
    private final ResponseCode code;
    private final ResponseMessage message;

    public BadRequestException(ResponseCode code, ResponseMessage message) {
        super(message.getMessage());
        this.code = code;
        this.message = message;
    }

    public ResponseCode getCode() { return code; }
    public ResponseMessage getMessageEnum() { return message; }
}