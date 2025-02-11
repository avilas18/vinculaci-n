package com.ug.ec.dto.expediente;

import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteUpdateDto implements Serializable {
    private Long id;
    private String observaciones;
    private Character estado;
    private Long paciente;
}
