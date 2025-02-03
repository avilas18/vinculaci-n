package com.ug.ec.dto;

import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class AutoidentificacionEtnicaDto implements Serializable {
    private Long id;
    private String nombreAutoidentificacionEtnica;
    private char estado;
    private PacienteDto paciente;
}
