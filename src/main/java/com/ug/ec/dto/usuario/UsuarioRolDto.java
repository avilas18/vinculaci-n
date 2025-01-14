package com.ug.ec.dto.usuario;

import lombok.Data;

import java.io.Serializable;

@Data
public class UsuarioRolDto implements Serializable {
    private String username;
    private String rol;
}
