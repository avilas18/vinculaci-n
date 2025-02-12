package com.ug.ec.dto.registro_admision;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionUpdateDto implements Serializable {
    private Long id;
    private LocalDateTime fechaAdmision;
    private String observacion;
    private Long usuario;
    private Long establecimiento;
}
