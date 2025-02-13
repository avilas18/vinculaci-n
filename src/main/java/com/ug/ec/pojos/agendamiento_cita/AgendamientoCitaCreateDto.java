package com.ug.ec.pojos.agendamiento_cita;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AgendamientoCitaCreateDto implements Serializable {
    // Clase DTO para crear registros

    @NotNull(message = "es obligatorio")
    private Long citaMedica;

    @NotNull(message = "es obligatorio")
    private Long medico;

    @NotNull(message = "es obligatorio")
    private Long paciente;

    @NotNull(message = "es obligatorio")
    private LocalDateTime fechaAgendamiento;

    @NotNull(message = "es obligatorio")
    private LocalDate fechaCita;

    @NotNull(message = "es obligatorio")
    private LocalTime hora;


}
