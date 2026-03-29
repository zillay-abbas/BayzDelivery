package com.bayzdelivery.model.dto.response;

import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;

public class BaseResponse {
    private ResponseCode responseCode;
    private ResponseMessage responseMessage;
    private Object data;

    public ResponseCode getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(ResponseCode responseCode) {
        this.responseCode = responseCode;
    }

    public ResponseMessage getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(ResponseMessage responseMessage) {
        this.responseMessage = responseMessage;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "BaseResponse{" +
                "responseCode=" + responseCode +
                ", responseMessage=" + responseMessage +
                ", data=" + data +
                '}';
    }
}
