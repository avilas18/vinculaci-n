package com.ug.ec.pojos.expediente_diagnostico;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDiagnosticoUpdateDto implements Serializable {
    // Clase DTO para actualizar registros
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
