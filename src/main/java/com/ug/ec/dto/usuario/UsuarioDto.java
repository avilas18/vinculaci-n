package com.ug.ec.dto.usuario;

import lombok.Data;

import java.io.Serializable;

@Data
public class UsuarioDto implements Serializable {
    private Long id;

    // DATOS PRINCIPALES ENTIDAD USUARIO
    private String nombreUsuario;
    private String contrasena;

    // DATOS PRINCIPALES ENTIDAD ESTABLECIMIENTO
    private String institucionSistema;
    private String establecimientoSalud;

}
