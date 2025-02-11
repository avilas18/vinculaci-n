package com.ug.ec.dto.autoidentificacion_etnica;

import com.ug.ec.dto.paciente.PacienteNameDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class IdentidadEtnicaSearchDto implements Serializable {
    private String nombreIdentidadEtnica;
    private Character estado;
    private PacienteNameDto paciente;
}
