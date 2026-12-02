package com.stj.khaiman.event.exception;

import com.stj.khaiman.common.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum EventErrorCode implements ErrorCode {
    EVENT_NOT_FOUND(HttpStatus.NOT_FOUND.value(), "Event not found", HttpStatus.NOT_FOUND),
    INVALID_EVENT_STATUS(HttpStatus.CONFLICT.value(), "This resource can not be modify", HttpStatus.CONFLICT),
    SESSION_NOT_FOUND(HttpStatus.NOT_FOUND.value(), "Session not found", HttpStatus.NOT_FOUND),
    ZONE_NAME_EXISTED(HttpStatus.CONFLICT.value(), "Zone name existed", HttpStatus.CONFLICT),
    SESSION_NAME_EXISTED(HttpStatus.CONFLICT.value(), "Event session name existed", HttpStatus.CONFLICT);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    EventErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
