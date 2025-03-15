package com.ug.ec.views;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)  // Status 401
    public String handleJWTExpirationException(RuntimeException ex, Model model) {
        logger.error("JWT Expired: " + ex.getMessage());
        model.addAttribute("toastMessage", "Tu sesión ha caducado. Por favor, vuelve a iniciar sesión.");
        return "pages/login-page"; // Redirige al login con mensaje
    }

}
