package com.bayzdelivery.exceptions;

import com.bayzdelivery.exceptions.custom.BadRequestException;
import com.bayzdelivery.exceptions.custom.NotFoundException;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Component
public class GlobalExceptionHandler {

  private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);


  // Handle BadRequestException
  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<BaseResponse> handleBadRequest(BadRequestException ex) {
    LOG.error("Bad request: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ex.getCode());
    response.setResponseMessage(ex.getMessageEnum());
    response.setData(null);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  // Handle NotFoundException
  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<BaseResponse> handleNotFound(NotFoundException ex) {
    LOG.error("Resource not found: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ex.getCode());
    response.setResponseMessage(ex.getMessageEnum());
    response.setData(null);
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  // Generic exception fallback
  @ExceptionHandler(Exception.class)
  public ResponseEntity<BaseResponse> handleGeneric(Exception ex) {
    LOG.error("Unexpected error: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ResponseCode.INTERNAL_SERVER_ERROR);
    response.setResponseMessage(ResponseMessage.INTERNAL_SERVER_ERROR);
    response.setData(null);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }
}
