package com.ug.ec.pojos.registroadmision;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaAdmision;

    @NotNull(message = "es obligatorio")
    private String observacion;

    @NotNull(message = "es obligatorio")
    private Long establecimiento;

}
