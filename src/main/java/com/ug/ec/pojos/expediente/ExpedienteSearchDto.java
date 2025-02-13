package com.ug.ec.pojos.expediente;

import com.ug.ec.pojos.paciente.PacienteNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteSearchDto implements Serializable {
    // Clase DTO para búsqueda de expedientes
    private String observaciones;
    private Character estado;
    private PacienteNameDto paciente;
}
