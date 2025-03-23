package com.ug.ec.pojos.agendamientocita;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AgendaCitaSaveDTO implements Serializable {
    private Long id;

    private String fechaAgendamiento;  // Recibimos como String en el formato "YYYY-MM-DD // HH:mm:ss"


    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCita;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime hora;

    @NotNull(message = "es obligatorio")
    private Long citaMedica;

    @NotNull(message = "es obligatorio")
    private Long medico;

    @NotNull(message = "es obligatorio")
    private Long paciente;

}