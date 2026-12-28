package com.example.ms_account_reservation.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    CLIENT_NOT_FOUND(HttpStatus.NOT_FOUND, "Клиент не найден"),
    CLIENT_MDM_CODE_EXISTS(HttpStatus.CONFLICT, "Клиент с таким mdmCode уже существует"),
    INVALID_DATA(HttpStatus.BAD_REQUEST, "Невалидные данные"),
    CLIENT_HAS_ACTIVE_ACCOUNT(HttpStatus.CONFLICT, "Клиент имеет активные счета"),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Неизвестная ошибка"),
    ADDRESS_NOT_FOUND(HttpStatus.NOT_FOUND, "Адрес не найден"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "Метод не поддерживается"),
    MEDIA_TYPE_NOT_SUPPORTED(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Неподдерживаемый формат запроса");

    private final HttpStatus status;
    private final String description;

    ErrorCode(HttpStatus status, String description) {
        this.status = status;
        this.description = description;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }
}
