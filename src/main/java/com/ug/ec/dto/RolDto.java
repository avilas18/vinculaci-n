package com.ug.ec.dto;

import com.ug.ec.utils.RolEnum;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RolDto implements Serializable {
    private Long id;
    private RolEnum nombreRol;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
