package com.ug.ec.pojos.detalle_catalogo;

import com.ug.ec.pojos.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleCatalogoSearchDto implements Serializable {
    private String descripcion;
    private Character estado;
    private String nombreCatalogo;
    private Set<PacienteNameDto> pacientes;
}
