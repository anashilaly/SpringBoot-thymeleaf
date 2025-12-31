package org.aphraline.miniprojectspringbootthymeleaf.exception;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ErrorResponse {

    private String code;
    private String message;
    private String reason;
    private HttpStatus status;

    public ErrorResponse(String code, String message, String reason, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.reason = reason;
        this.status = status;
    }
}
