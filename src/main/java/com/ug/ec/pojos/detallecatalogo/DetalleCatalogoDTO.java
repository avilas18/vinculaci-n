package com.ug.ec.pojos.detallecatalogo;

import com.ug.ec.pojos.catalogo.CatalogoSimpleDTO;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class DetalleCatalogoDTO implements Serializable {
    private Long id;

    private String descripcion;

    private Character estado;

    private CatalogoSimpleDTO catalogo;

    private Set<PacienteSimpleDTO> pacientes = new HashSet<>();

}
