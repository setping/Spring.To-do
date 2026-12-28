package com.example.ms_account_reservation.exception;

import com.example.ms_account_reservation.api.model.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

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
        log.warn("Клиент не найден");
        return toErrorResponse(ErrorCode.CLIENT_NOT_FOUND);
    }

    @ExceptionHandler(ClientMdmCodeExistsException.class)
    public ResponseEntity<ErrorResponse> clientMdmCodeExists() {
        log.warn("Клиент с таким mdmCode уже существует");
        return toErrorResponse(ErrorCode.CLIENT_MDM_CODE_EXISTS);
    }

    @ExceptionHandler(ClientHasActiveAccountException.class)
    public ResponseEntity<ErrorResponse> clientHasActiveAccount() {
        log.warn("У клиента имеются активные счета");
        return toErrorResponse(ErrorCode.CLIENT_HAS_ACTIVE_ACCOUNT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> argumentInvalid(MethodArgumentNotValidException e) {
        String field = e.getFieldError().getField();
        String cause = e.getFieldError().getDefaultMessage();
        String error = "Поле " + field + ": " + cause;
        log.warn("Неверные аргументы: {}", error);
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> unreadableJson() {
        log.warn("Неверный JSON");
        return toErrorResponse(ErrorCode.INVALID_DATA, "Некорректный JSON");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> incorrectFormatData(MethodArgumentTypeMismatchException e) {
        String error = "Неверный формат параметра: " + e.getName();
        log.warn(error);
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> constraintViolation(ConstraintViolationException e) {
        String error = e.getMessage();
        log.warn("Ограничение по полю: {}", error);
        return toErrorResponse(ErrorCode.INVALID_DATA, error);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> noResourceFound(NoResourceFoundException e) {
        log.warn("Адрес не найден: {}", e.getMessage());
        return toErrorResponse(ErrorCode.ADDRESS_NOT_FOUND);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> requestMethodNotSupported(HttpRequestMethodNotSupportedException e) {
        log.warn("Метод не поддерживается: {}", e.getMessage());
        return toErrorResponse(ErrorCode.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public  ResponseEntity<ErrorResponse> requestMediaTypeNotSupported(HttpMediaTypeNotSupportedException e) {
        log.warn("Неподдерживаемый формат запроса: {}", e.getMessage());
        return toErrorResponse(ErrorCode.MEDIA_TYPE_NOT_SUPPORTED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> exception(Exception e) {
        log.error("Неизвестная ошибка:", e);
        return toErrorResponse(ErrorCode.INTERNAL_ERROR);
    }
}
