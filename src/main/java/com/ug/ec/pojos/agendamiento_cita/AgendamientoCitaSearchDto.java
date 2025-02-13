package com.ug.ec.pojos.agendamiento_cita;

import com.ug.ec.pojos.medico.MedicoNameDto;
import com.ug.ec.pojos.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AgendamientoCitaSearchDto implements Serializable {
    private LocalDateTime fechaAgendamiento;
    private LocalDate fechaCita;
    private LocalTime hora;

    // CAMPO PERTENECIENTE A LA ENTIDAD CITA MEDICA
    private String motivoConsulta;

    // CAMPO PERTENECIENTE A LA ENTIDAD MEDICO
    private MedicoNameDto medico;

    // CAMPO PERTENECIENTE A LA ENTIDAD PACIENTE
    private PacienteNameDto paciente;

}
