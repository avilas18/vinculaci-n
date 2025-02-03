package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoDto implements Serializable {
    private Long id;
    private Long idPersona;
    private Long idUsuario;
}
