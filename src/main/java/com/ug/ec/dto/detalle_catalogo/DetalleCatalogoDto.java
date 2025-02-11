package com.ug.ec.dto.detalle_catalogo;

import com.ug.ec.dto.catalogo.CatalogoDto;
import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class DetalleCatalogoDto implements Serializable {
    private Long id;
    private String descripcion;
    private Character estado;
    private CatalogoDto catalogo;
    private Set<PacienteDto> pacientes;
}
