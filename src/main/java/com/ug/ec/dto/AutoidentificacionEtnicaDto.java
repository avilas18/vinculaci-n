package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class AutoidentificacionEtnicaDto implements Serializable {
    private Long id;
    private String nombreAutoidentificacionEtnica;
    private char estado;
    private Long idPaciente;
}
