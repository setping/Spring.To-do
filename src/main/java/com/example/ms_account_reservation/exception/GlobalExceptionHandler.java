package com.example.ms_account_reservation.exception;

import com.example.ms_account_reservation.api.model.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorResponse> toErrorResponse(ErrorCode code) {
        return toErrorResponse(code, code.getDescription());
    }

    private ResponseEntity<ErrorResponse> toErrorResponse(ErrorCode code, String error) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.errorCode(code.name());
        errorResponse.errorDescription(error);
        errorResponse.statusCode(code.getStatus().value());
        return ResponseEntity.status(code.getStatus()).body(errorResponse);
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponse> clientNotFound() {
        return toErrorResponse(ErrorCode.CLIENT_NOT_FOUND);
    }

    @ExceptionHandler(ClientMdmCodeExistsException.class)
    public ResponseEntity<ErrorResponse> clientMdmCodeExists() {
        return toErrorResponse(ErrorCode.CLIENT_MDM_CODE_EXISTS);
    }

    @ExceptionHandler(ClientHasActiveAccountException.class)
    public ResponseEntity<ErrorResponse> clientHasActiveAccount() {
        return toErrorResponse(ErrorCode.CLIENT_HAS_ACTIVE_ACCOUNT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> argumentInvalid(MethodArgumentNotValidException e) {
        String field = e.getFieldError().getField();
        String cause = e.getFieldError().getDefaultMessage();
        String error = "Поле " + field + ": " + cause;
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> unreadableJson() {
        return toErrorResponse(ErrorCode.INVALID_DATA, "Некорректный JSON");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> incorrectFormatData(MethodArgumentTypeMismatchException e) {
        String error = "Неверный формат параметра: " + e.getName();
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> constraintViolation(ConstraintViolationException e) {
        String error = e.getMessage();
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

}
