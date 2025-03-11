package com.ug.ec.pojos.usuario;

import lombok.Data;

import java.io.Serializable;

@Data
public class UsuarioSimpleDTO implements Serializable {
    private Long id;

    private String username;

    private String password;
}
