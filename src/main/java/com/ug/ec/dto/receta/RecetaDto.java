package com.ug.ec.dto.receta;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.ug.ec.domain.Paciente;

import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

@Data
public class RecetaDto implements Serializable {
	private Long id;
    private String observaciones;
    private Character estado;
    private String indicaciones;
    private PacienteDto paciente;
    private ExpedienteDiagnosticoDto expedienteDiagnostico;
}
