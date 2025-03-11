package com.ug.ec.pojos.citamedica;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CitaMedicaSimpleDTO implements Serializable {
    private Long id;

    private LocalDateTime fechaCita;

    private String motivoConsulta;

    private Character estado;
}
