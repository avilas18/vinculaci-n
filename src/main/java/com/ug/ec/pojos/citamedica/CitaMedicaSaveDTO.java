package com.ug.ec.pojos.citamedica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CitaMedicaSaveDTO implements Serializable {
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCita;

    @NotNull(message = "es obligatorio")
    private String motivoConsulta;

    @NotNull(message = "es obligatorio")
    private Character estado;

}
