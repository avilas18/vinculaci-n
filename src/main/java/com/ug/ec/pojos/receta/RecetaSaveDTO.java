package com.ug.ec.pojos.receta;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaSaveDTO implements Serializable {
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
