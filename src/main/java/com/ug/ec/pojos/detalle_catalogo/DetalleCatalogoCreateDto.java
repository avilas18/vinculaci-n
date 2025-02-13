package com.ug.ec.pojos.detalle_catalogo;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleCatalogoCreateDto implements Serializable {
    private String descripcion;
    private Character estado;
    private Long catalogo;
    private Set<Long> pacientes;
}
