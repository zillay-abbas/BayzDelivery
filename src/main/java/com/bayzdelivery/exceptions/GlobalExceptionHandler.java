package com.bayzdelivery.exceptions;

import com.bayzdelivery.exceptions.custom.BadRequestException;
import com.bayzdelivery.exceptions.custom.NotFoundException;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;

@ControllerAdvice
@Component
public class GlobalExceptionHandler {

  private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);


  // Handle BadRequestException
  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<BaseResponse> handleBadRequest(BadRequestException ex) {
    LOG.error("Bad request: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ex.getCode().getCode());
    response.setResponseMessage(ex.getMessageEnum().getMessage());
    response.setData(null);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  // Handle NotFoundException
  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<BaseResponse> handleNotFound(NotFoundException ex) {
    LOG.error("Resource not found: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ex.getCode().getCode());
    response.setResponseMessage(ex.getMessageEnum().getMessage());
    response.setData(null);
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<BaseResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
    LOG.error("Message not readable: ", ex);

    Throwable cause = ex.getCause();

    if (cause instanceof InvalidFormatException invalidFormat) {
      String targetType = invalidFormat.getTargetType() != null
              ? invalidFormat.getTargetType().getSimpleName()
              : "Unknown";
      String invalidValue = invalidFormat.getValue() != null
              ? invalidFormat.getValue().toString()
              : "null";

      BaseResponse response = new BaseResponse();
      response.setResponseCode(ResponseCode.BAD_REQUEST.getCode());
      response.setResponseMessage(
              "Invalid value '" + invalidValue + "' for field of type " + targetType
      );
      response.setData(null);

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // fallback for other types of unreadable messages
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ResponseCode.BAD_REQUEST.getCode());
    response.setResponseMessage("Malformed JSON request");
    response.setData(null);

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<BaseResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
    LOG.error("Data integrity violation: ", ex);

    String message = "Data integrity violation";

    // Check if it's a unique constraint violation
    if (ex.getCause() instanceof org.hibernate.exception.ConstraintViolationException) {
      org.hibernate.exception.ConstraintViolationException constraintEx =
              (org.hibernate.exception.ConstraintViolationException) ex.getCause();

      String constraintName = constraintEx.getConstraintName();
      if ("uk_person_email".equalsIgnoreCase(constraintName)) {
        message = "Email already exists";
      }
      // You can check other constraints similarly
    }

    BaseResponse response = new BaseResponse();
    response.setResponseCode(ResponseCode.BAD_REQUEST.getCode());
    response.setResponseMessage(message);
    response.setData(null);

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  // Generic exception fallback
  @ExceptionHandler(Exception.class)
  public ResponseEntity<BaseResponse> handleGeneric(Exception ex) {
    LOG.error("Unexpected error: ", ex);
    BaseResponse response = new BaseResponse();
    response.setResponseCode(ResponseCode.INTERNAL_SERVER_ERROR.getCode());
    response.setResponseMessage(ResponseMessage.INTERNAL_SERVER_ERROR.getMessage());
    response.setData(null);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }
}
