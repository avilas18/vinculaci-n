package com.ug.ec.pojos.agendamientocita;

import com.ug.ec.pojos.citamedica.CitaMedicaSimpleDTO;
import com.ug.ec.pojos.medico.MedicoSimpleDTO;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AgendaCitaDTO implements Serializable {
    private Long id;

    private LocalDateTime fechaAgendamiento;

    private LocalDate fechaCita;

    private LocalTime hora;

    private CitaMedicaSimpleDTO citaMedica;

    private MedicoSimpleDTO medico;

    private PacienteSimpleDTO paciente;
}
