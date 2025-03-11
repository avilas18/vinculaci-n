package com.ug.ec.pojos.persona;

import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaDTO implements Serializable {
    private Long id;

    private String primerApellido;

    private String segundoApellido;

    private String primerNombre;

    private String segundoNombre;

    private String cedula;

    private Character estado;

    private String telefono;

    private String direccion;

    private String correoElectronico;

}
