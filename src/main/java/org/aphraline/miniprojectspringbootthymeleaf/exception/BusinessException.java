package org.aphraline.miniprojectspringbootthymeleaf.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {

    private final HttpStatus status;
    private final String reason;
    private final String code;

    public BusinessException(String message, HttpStatus status, String reason, String code) {
        super(message);
        this.status = status;
        this.reason = reason;
        this.code = code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public String getCode() {
        return code;
    }
}
