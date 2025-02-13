package com.ug.ec.pojos.expediente;

import com.ug.ec.pojos.paciente.PacienteDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteDto implements Serializable {
    // Clase DTO para consultas con permisos ADMIN y para el metodo CREATE

    private Long id;

    @NotNull(message = "es obligatorio")
    private String observaciones;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private PacienteDto paciente;
}
