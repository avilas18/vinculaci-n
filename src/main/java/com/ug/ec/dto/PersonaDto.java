package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaDto implements Serializable {
    private Long id;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private String cedula;
    private char estado;
    private String telefono;
    private String direccion;
    private String correoElectronico;
}
