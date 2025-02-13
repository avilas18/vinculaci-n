package com.ug.ec.pojos.usuario;

import lombok.Data;

import java.io.Serializable;

@Data
public class UsuarioNameDto implements Serializable {

    // CAMPO PERTENECIENTE A LA ENTIDAD
    private String username;
}
