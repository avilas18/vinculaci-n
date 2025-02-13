package com.ug.ec.pojos.receta;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaUpdateDto implements Serializable {

    // Clase DTO para actualizar receta

    @NotNull(message = "es obligatorio")
    private Long id;

    @NotNull(message = "es obligatorio")
    private String observaciones;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private String indicaciones;

    @NotNull(message = "es obligatorio")
    private Long paciente;

    @NotNull(message = "es obligatorio")
    private Long expedienteDiagnostico;

}
