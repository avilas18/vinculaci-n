package com.ug.ec.dto;

import com.ug.ec.domain.Paciente;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RecetaDto implements Serializable {
	private Long id;
    private String observaciones;
    private char estado;
    private String indicaciones;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private Paciente idPaciente;
}
