package com.ug.ec.pojos.autoidentificacion_etnica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class IdentidadEtnicaCreateDto implements Serializable {
    @NotNull(message = "es obligatorio")
    private String nombreIdentidadEtnica;

    @NotNull(message = "es obligatorio")
    private Character estado;

    private Long paciente;
}
