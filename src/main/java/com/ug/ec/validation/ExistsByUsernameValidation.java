package com.ug.ec.validation;

import com.ug.ec.service.UsuarioService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExistsByUsernameValidation implements ConstraintValidator<ExistsByUsername, String> {
    @Autowired
    UsuarioService usuarioService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        if(usuarioService == null) return true;

        return !usuarioService.existsByUsername(username);
    }
}
