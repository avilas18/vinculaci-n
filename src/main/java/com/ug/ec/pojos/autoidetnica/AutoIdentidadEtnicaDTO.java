package com.ug.ec.pojos.autoidetnica;

import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class AutoIdentidadEtnicaDTO implements Serializable {
    private Long id;

    private String nombreIdentidadEtnica;

    private Character estado;

    private PacienteSimpleDTO paciente;

}
