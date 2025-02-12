package com.ug.ec.dto.expediente;

import com.ug.ec.dto.paciente.PacienteDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ExpedienteDto implements Serializable {
    private Long id;
    private String observaciones;
    private Character estado;
    private PacienteDto paciente;
}
