package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Data
public class CitaMedicaDto implements Serializable {
    private Long id;
    @DateTimeFormat(pattern="MM/dd/yyyy")
    private LocalDate fechaCita;

    private String motivoConsulta;
    private char estado;
}
