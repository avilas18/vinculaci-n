package com.ug.ec.pojos.expedientediagnostico;

import com.ug.ec.pojos.expediente.ExpedienteSimpleDTO;
import com.ug.ec.pojos.medico.MedicoSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoSimpleDTO implements Serializable {
    private Long id;

    private String edad;

    private String peso;

    private String altura;

    private String presionArterial;

    private MedicoSimpleDTO medico;

    private ExpedienteSimpleDTO expediente;
}
