package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionDto implements Serializable {
    private Long id;
    private LocalDateTime fechaAdmision;
    private String observacion;
    private Long idUsuario;
    private Long idEstablecimiento;
}
