package com.ug.ec.dto.empleado;

import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoUpdateDto implements Serializable {
    private Long id;
    private Long usuario;
    private Long persona;
}
