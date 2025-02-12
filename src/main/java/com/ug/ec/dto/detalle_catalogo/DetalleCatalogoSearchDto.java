package com.ug.ec.dto.detalle_catalogo;

import com.ug.ec.dto.catalogo.CatalogoDto;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteNameDto;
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
