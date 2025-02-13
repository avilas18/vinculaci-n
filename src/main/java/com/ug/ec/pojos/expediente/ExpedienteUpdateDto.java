package com.ug.ec.pojos.expediente;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteUpdateDto implements Serializable {

    // Clase DTO para actualizar registros

    private Long id;

    @NotNull(message = "es obligatorio")
    private String observaciones;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private Long paciente;
}
