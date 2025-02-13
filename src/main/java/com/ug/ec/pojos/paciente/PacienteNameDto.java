package com.ug.ec.pojos.paciente;

import lombok.Data;

import java.io.Serializable;

@Data
public class PacienteNameDto implements Serializable {
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
}
