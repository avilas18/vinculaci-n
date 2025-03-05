package com.ug.ec.pojos.catalogo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class CatalogoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreCatalogo;

    @NotNull(message = "es obligatorio")
    private Character estado;

}
