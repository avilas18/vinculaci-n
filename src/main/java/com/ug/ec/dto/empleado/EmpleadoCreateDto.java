package com.ug.ec.dto.empleado;

import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoCreateDto implements Serializable {
    private Long usuario;
    private Long persona;
}
