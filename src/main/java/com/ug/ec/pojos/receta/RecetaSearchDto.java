package com.ug.ec.pojos.receta;

import com.ug.ec.pojos.expediente_diagnostico.ExpedienteDiagnosticoNameDto;
import com.ug.ec.pojos.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaSearchDto implements Serializable {

    // Clase DTO para buscar receta

    private String observaciones;
    private Character estado;
    private String indicaciones;
    private PacienteNameDto paciente;
    private ExpedienteDiagnosticoNameDto expedienteDiagnostico;
}
