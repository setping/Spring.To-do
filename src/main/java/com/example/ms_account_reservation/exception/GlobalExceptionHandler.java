package com.example.ms_account_reservation.exception;

import com.example.ms_account_reservation.api.model.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponse> clientNotFound() {
        ErrorResponse errorResponse = new ErrorResponse();
        ErrorCode code = ErrorCode.CLIENT_NOT_FOUND;
        errorResponse.errorCode(code.name());
        errorResponse.errorDescription(code.getDescription());
        errorResponse.statusCode(code.getStatus().value());
        return ResponseEntity.status(code.getStatus()).body(errorResponse);
    }

    @ExceptionHandler(ClientMdmCodeExistsException.class)
    public ResponseEntity<ErrorResponse> clientMdmCodeExists() {
        ErrorResponse errorResponse = new ErrorResponse();
        ErrorCode code = ErrorCode.CLIENT_MDM_CODE_EXISTS;
        errorResponse.errorCode(code.name());
        errorResponse.errorDescription(code.getDescription());
        errorResponse.statusCode(code.getStatus().value());
        return ResponseEntity.status(code.getStatus()).body(errorResponse);
    }
}
