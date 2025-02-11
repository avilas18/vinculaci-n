package com.ug.ec.dto.expediente_diagnostico;

import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoNameDto implements Serializable {
    private String edad;
    private String peso;
    private String altura;
    private String presionArterial;
}
