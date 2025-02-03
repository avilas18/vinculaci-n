package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ExpedienteDto implements Serializable {
    private Long id;
    private String observaciones;
    private char estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private Long idPaciente;

}
