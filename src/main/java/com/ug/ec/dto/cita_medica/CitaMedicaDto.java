package com.ug.ec.dto.cita_medica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.io.Serializable;
import java.time.LocalDateTime;
@Data
public class CitaMedicaDto implements Serializable {
    private Long id;
    @NotNull(message = "es obligatorio")
    @DateTimeFormat(pattern="MM/dd/yyyy")

    private LocalDate  fechaCita;
    @NotNull(message = "es obligatorio")
    private String motivoConsulta;
    private Character estado;
}
