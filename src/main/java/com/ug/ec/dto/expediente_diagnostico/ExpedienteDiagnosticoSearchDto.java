package com.ug.ec.dto.expediente_diagnostico;

import com.ug.ec.dto.medico.MedicoNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoSearchDto implements Serializable {
    private String edad;
    private String peso;
    private String altura;
    private String presionArterial;
    private MedicoNameDto medico;
    private String observaciones;
}
