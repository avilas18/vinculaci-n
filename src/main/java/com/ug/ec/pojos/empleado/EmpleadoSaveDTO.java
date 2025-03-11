package com.ug.ec.pojos.empleado;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private Long usuario;

    @NotNull(message = "es obligatorio")
    private Long persona;

}
