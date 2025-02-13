package com.ug.ec.pojos.cita_medica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CitaMedicaDto implements Serializable {
    private Long id;
    @NotNull(message = "es obligatorio")
    private LocalDateTime fechaCita;
    @NotNull(message = "es obligatorio")
    private String motivoConsulta;
    private Character estado;
}
