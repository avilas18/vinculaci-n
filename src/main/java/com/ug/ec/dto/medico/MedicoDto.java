package com.ug.ec.dto.medico;

import lombok.Data;

import java.io.Serializable;

@Data
public class MedicoDto implements Serializable {
    private Long id;

    // DATOS PRINCIPALES DE ENTIDAD PERSONA
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String cedula;
    private String estado;

    // DATOS PRINCIPALES DE ENTIDAD USUARIO
    private String nombreUsuario;

    // DATOS PRINCIPALES DE ENTIDAD MEDICO
    private String especialidad;
}
