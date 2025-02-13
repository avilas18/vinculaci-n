package com.ug.ec.pojos.usuario;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class UsuarioUpdateDto implements Serializable {

    // Clase DTO para actualizar usuario
    @NotNull(message = "es obligatorio")
    private Long id;

    @NotNull(message = "es obligatorio")
    private String username;

    @NotNull(message = "es obligatorio")
    private String password;

    @NotNull(message = "es obligatorio")
    private Set<Long> roles;

    @NotNull(message = "es obligatorio")
    private Long establecimiento;

}
