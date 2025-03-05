package com.ug.ec.pojos.autoidetnica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class AutoIdentidadEtnicaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreIdentidadEtnica;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private Long paciente;
}
