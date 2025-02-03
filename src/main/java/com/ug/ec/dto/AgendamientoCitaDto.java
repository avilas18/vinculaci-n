package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class AgendamientoCitaDto implements Serializable {
    private Long id;
    private Long idCitaMedica;
    private Long idMedico;
    private Long idPaciente;
    private LocalDateTime fechaAgendamiento;
    private Date fechaCita;
    private String hora;
}
