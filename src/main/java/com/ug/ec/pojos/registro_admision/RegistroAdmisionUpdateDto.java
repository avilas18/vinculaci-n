package com.ug.ec.pojos.registro_admision;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionUpdateDto implements Serializable {

    // Clase DTO para actualizar registros de admision

    @NotNull(message = "es obligatorio")
    private Long id;

    @NotNull(message = "es obligatorio")
    private LocalDateTime fechaAdmision;

    @NotNull(message = "es obligatorio")
    private String observacion;

    @NotNull(message = "es obligatorio")
    private Long usuario;

    @NotNull(message = "es obligatorio")
    private Long establecimiento;

}
