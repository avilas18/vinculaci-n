package com.ug.ec.pojos.registroadmision;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private LocalDateTime fechaAdmision;

    @NotNull(message = "es obligatorio")
    private String observacion;

    @NotNull(message = "es obligatorio")
    private Long establecimiento;

}
