package com.bayzdelivery.exceptions.custom;

import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;

public class NotFoundException extends RuntimeException {
    private final ResponseCode code;
    private final ResponseMessage message;

    public NotFoundException(ResponseCode code, ResponseMessage message) {
        super(message.getMessage());
        this.code = code;
        this.message = message;
    }

    public ResponseCode getCode() { return code; }
    public ResponseMessage getMessageEnum() { return message; }
}