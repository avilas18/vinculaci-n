package com.ug.ec.pojos.expediente_diagnostico;

import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoNameDto implements Serializable {
    // Clase DTO para nombrar el ExpedienteDiagnostico
    private String edad;
    private String peso;
    private String altura;
    private String presionArterial;
}
