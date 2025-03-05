package com.ug.ec.pojos.expedientediagnostico;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String edad;

    @NotNull(message = "es obligatorio")
    private String peso;

    @NotNull(message = "es obligatorio")
    private String altura;

    @NotNull(message = "es obligatorio")
    private String presionArterial;

    @NotNull(message = "es obligatorio")
    private Long medico;

    @NotNull(message = "es obligatorio")
    private Long expediente;
}
