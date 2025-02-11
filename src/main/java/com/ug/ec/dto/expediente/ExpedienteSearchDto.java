package com.ug.ec.dto.expediente;

import com.ug.ec.dto.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteSearchDto implements Serializable {
    private String observaciones;
    private Character estado;
    private PacienteNameDto paciente;
}
