package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CatalogoDto implements Serializable {
    private Long id;
    private String nombreCatalogo;
    private char estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
