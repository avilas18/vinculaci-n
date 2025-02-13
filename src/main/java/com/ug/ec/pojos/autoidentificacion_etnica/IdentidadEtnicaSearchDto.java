package com.ug.ec.pojos.autoidentificacion_etnica;

import com.ug.ec.pojos.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class IdentidadEtnicaSearchDto implements Serializable {
    private String nombreIdentidadEtnica;
    private Character estado;
    private PacienteNameDto paciente;
}
