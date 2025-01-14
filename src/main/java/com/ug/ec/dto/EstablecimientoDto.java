package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class EstablecimientoDto implements Serializable {
    private Long id;
    private String institucionSistema;
    private String establecimientoSalud;
    private int unicodigo;
    private LocalDateTime fechaCreacion;
    private char estado;
}
