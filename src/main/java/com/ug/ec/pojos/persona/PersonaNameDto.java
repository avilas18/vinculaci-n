package com.ug.ec.pojos.persona;

import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaNameDto implements Serializable {
    private String primerNombre;
    private String primerApellido;
    private String segundoApellido;
}
