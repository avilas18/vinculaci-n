package com.ug.ec.dto.catalogo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CatalogoDto implements Serializable {
    private Long id;
    @NotNull(message = "es obligatorio")
    private String nombreCatalogo;
    private Character estado;
}
