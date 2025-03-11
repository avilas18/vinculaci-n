package com.ug.ec.pojos.usuario;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;

@Data
public class UsuarioSaveDTO {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String username;

    @NotNull(message = "es obligatorio")
    private String password;

    //    @NotNull(message = "es obligatorio")
    private Long establecimiento;

    //    @NotNull(message = "es obligatorio")
    private Set<Long> roles;

}
