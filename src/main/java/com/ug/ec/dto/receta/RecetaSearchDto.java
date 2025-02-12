package com.ug.ec.dto.receta;

import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoNameDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
import com.ug.ec.dto.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaSearchDto implements Serializable {
    private String observaciones;
    private Character estado;
    private String indicaciones;
    private PacienteNameDto paciente;
    private ExpedienteDiagnosticoNameDto expedienteDiagnostico;
}
