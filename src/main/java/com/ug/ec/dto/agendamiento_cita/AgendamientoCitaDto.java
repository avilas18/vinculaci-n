package com.ug.ec.dto.agendamiento_cita;

import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AgendamientoCitaDto implements Serializable {
    // Clase DTO para consultas con permisos ADMIN y para el metodo CREATE
    private Long id;
    private CitaMedicaDto citaMedica;
    private MedicoDto medico;
    private PacienteDto paciente;
    private LocalDateTime fechaAgendamiento;
    private LocalDate fechaCita;
    private LocalTime hora;
}
