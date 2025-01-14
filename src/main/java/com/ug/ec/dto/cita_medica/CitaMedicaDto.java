package com.ug.ec.dto.cita_medica;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CitaMedicaDto implements Serializable {
    private Long id;
    private LocalDateTime fechaCita;
    private String motivoConsulta;
    private char estado;
}
