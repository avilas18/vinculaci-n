package com.ug.ec.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomRuntimeException extends RuntimeException {
    private final Boolean error = true;
    private Map<String, String> result;
    private HttpStatus status;
    private String code;

    public CustomRuntimeException(String message, HttpStatus status, String code) {
        super(message);
        this.status = status;
        this.code = code;
    }
}
