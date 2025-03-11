package com.ug.ec.pojos.expediente;

import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteSimpleDTO implements Serializable {
    private Long id;

    private String observaciones;

    private Character estado;

    private PacienteSimpleDTO paciente;
}
