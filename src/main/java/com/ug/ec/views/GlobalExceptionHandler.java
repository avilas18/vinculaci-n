package com.ug.ec.views;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(HttpClientErrorException.Unauthorized.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String handleUnauthorizedException(HttpClientErrorException ex, Model model) {
        logger.error("Token expirado o no autorizado: " + ex.getMessage());
        model.addAttribute("toastMessage", "Tu sesión ha caducado. Por favor, vuelve a iniciar sesión.");
        return "pages/login-page";  // Puedes redirigir a la página principal o login
    }

//    @ExceptionHandler(HttpClientErrorException.NotFound.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public String handleNotFoundException(HttpClientErrorException ex, Model model) {
//        logger.error("Recurso no encontrado: " + ex.getMessage());
//        model.addAttribute("messagefound", "El usuario ingresado no esta disponible.");
//        return ""; // Puedes redirigir a la página que prefieras
//
//
//    }
}

