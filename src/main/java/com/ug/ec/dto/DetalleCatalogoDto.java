package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DetalleCatalogoDto implements Serializable {
    private Long id;
    private String descripcion;
    private char estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private Long idCatalogo;
}
