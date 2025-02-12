package com.ug.ec.dto.receta;

import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaUpdateDto implements Serializable {
    private Long id;
    private String observaciones;
    private Character estado;
    private String indicaciones;
    private Long paciente;
    private Long expedienteDiagnostico;
}
