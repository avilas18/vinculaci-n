package com.ug.ec.pojos.persona;

import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaSearchDto implements Serializable {
    private String primerNombre;
    private String primerApellido;
    private String segundoApellido;

    private String cedula;
}
