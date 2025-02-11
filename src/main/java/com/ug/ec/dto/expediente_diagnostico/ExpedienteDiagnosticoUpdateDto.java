package com.ug.ec.dto.expediente_diagnostico;

import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.medico.MedicoDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoUpdateDto implements Serializable {
    private Long id;
    private String edad;
    private String peso;
    private String altura;
    private String presionArterial;
    private Long medico;
    private Long expediente;
}
