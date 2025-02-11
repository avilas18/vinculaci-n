package com.ug.ec.dto.autoidentificacion_etnica;

import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class IdentidadEtnicaDto implements Serializable {
    private Long id;
    private String nombreIdentidadEtnica;
    private Character estado;
    private PacienteDto paciente;
}
