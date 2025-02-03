package com.ug.ec.exception;

import com.ug.ec.dto.ErrorDto;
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

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorDto> handleGenericException(Exception e) {
//        ErrorDto errorDto = ErrorDto.builder()
//                .error(true)
//                .message("Ocurrió un error inesperado")
//                .code("GENERIC_ERROR")
//                .build();
//
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDto);
//    }
}
