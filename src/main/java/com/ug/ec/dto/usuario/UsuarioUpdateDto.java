package com.ug.ec.dto.usuario;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class UsuarioUpdateDto implements Serializable {
    private Long id;
    private String username;
    private String password;
    private Set<Long> roles;
    private Long establecimiento;
}
