package com.ug.ec.pojos.detallecatalogo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class DetalleCatalogoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String descripcion;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private Long catalogo;

//    @NotNull(message = "es obligatorio")
    private Set<Long> pacientes = new HashSet<>();

}
