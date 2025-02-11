package com.ug.ec.utils;

import java.util.HashMap;
import java.util.Map;

public class ValidationBindingResult {
    public static Map<String, String> getValidationErrors(org.springframework.validation.BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err -> {
            errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });

        return errors;
    }
}
