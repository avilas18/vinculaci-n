package com.ug.ec.exception;

import com.ug.ec.pojos.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomExceptionHandler {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorDto> customExceptionHandler(CustomException e) {
        ErrorDto errorDto = ErrorDto.builder()
                .error(e.getError())
                .message(e.getMessage())
                .result(e.getResult() != null ? e.getResult() : null)
                .code(e.getCode()).build();


        return new ResponseEntity<>(errorDto, e.getStatus());
    }

    @ExceptionHandler(CustomRuntimeException.class)
    public ResponseEntity<ErrorDto> handleRuntimeException(CustomRuntimeException e) {
        ErrorDto errorDto = ErrorDto.builder()
                .error(true)
                .message(e.getMessage())
                .code(e.getCode())
                .build();

        return new ResponseEntity<>(errorDto, e.getStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleGenericException(Exception e) {
        ErrorDto errorDto = ErrorDto.builder()
                .error(true)
                .message(e.getMessage())
                .code("GENERIC_ERROR")
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDto);
    }
}
