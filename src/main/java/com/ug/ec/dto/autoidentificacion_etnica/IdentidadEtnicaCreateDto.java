package com.ug.ec.dto.autoidentificacion_etnica;

import com.ug.ec.dto.paciente.PacienteDto;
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
