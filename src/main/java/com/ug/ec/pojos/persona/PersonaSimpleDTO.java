package com.ug.ec.pojos.persona;

import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaSimpleDTO implements Serializable {
    private Long id;

    private String primerApellido;

    private String segundoApellido;

    private String primerNombre;

    private String cedula;

}
