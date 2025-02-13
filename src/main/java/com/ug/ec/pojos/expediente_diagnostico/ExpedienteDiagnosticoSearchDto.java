package com.ug.ec.pojos.expediente_diagnostico;

import com.ug.ec.pojos.medico.MedicoNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoSearchDto implements Serializable {
    // Clase DTO para búsqueda de ExpedienteDiagnostico
    private String edad;
    private String altura;
    private String presionArterial;

    // Campo perteneciente a la entidad Medico
    private MedicoNameDto medico;
    private String observaciones;
}
