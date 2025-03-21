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

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") // Matches datetimepicker output
    private LocalDateTime fechaAgendamiento;

    @DateTimeFormat(pattern = "yyyy-MM-dd") // Matches datetimepicker output
    private LocalDate fechaCita;

    @DateTimeFormat(pattern = "HH:mm") // Matches datetimepicker output
    private LocalTime hora;

    @NotNull(message = "es obligatorio")
    private Long citaMedica;

    @NotNull(message = "es obligatorio")
    private Long medico;

    @NotNull(message = "es obligatorio")
    private Long paciente;

}
