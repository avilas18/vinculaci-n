package com.ug.ec.pojos.receta;

import com.ug.ec.pojos.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.pojos.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaDto implements Serializable {

    // Clase DTO para registrar receta

	private Long id;
    private String observaciones;
    private Character estado;
    private String indicaciones;
    private PacienteDto paciente;
    private ExpedienteDiagnosticoDto expedienteDiagnostico;
}
