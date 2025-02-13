package com.ug.ec.pojos.medico;

import lombok.Data;

import java.io.Serializable;

@Data
public class MedicoNameDto implements Serializable {
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
}
