package com.ug.ec.dto.detalle_catalogo;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleCatalogoUpdateDto implements Serializable {
    private Long id;
    private String descripcion;
    private Character estado;
    private Long catalogo;
    private Set<Long> pacientes;
}
