package com.ug.ec.pojos.expediente_diagnostico;

import com.ug.ec.pojos.expediente.ExpedienteDto;
import com.ug.ec.pojos.medico.MedicoDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoDto implements Serializable {
    // Clase DTO para consultas con permisos ADMIN y para el metodo CREATE
    private Long id;
    private String edad;
    private String peso;
    private String altura;
    private String presionArterial;
    private MedicoDto medico;
    private ExpedienteDto expediente;
}
