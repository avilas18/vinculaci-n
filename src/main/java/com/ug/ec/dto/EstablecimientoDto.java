package com.ug.ec.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EstablecimientoDto implements Serializable {
    private Long id;
    private String institucionSistema;
    private String establecimientoSalud;
    private int unicodigo;
    @DateTimeFormat(pattern="MM/dd/yyyy")
    private LocalDate fechaCreacion;


    private char estado;
}
