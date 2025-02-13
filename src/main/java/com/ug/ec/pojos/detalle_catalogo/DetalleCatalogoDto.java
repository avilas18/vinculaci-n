package com.ug.ec.pojos.detalle_catalogo;

import com.ug.ec.pojos.catalogo.CatalogoDto;
import com.ug.ec.pojos.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleCatalogoDto implements Serializable {
    private Long id;
    private String descripcion;
    private Character estado;
    private CatalogoDto catalogo;
    private Set<PacienteDto> pacientes;
}
