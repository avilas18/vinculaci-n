package com.ug.ec.dto.expediente;

import lombok.Data;

import java.io.Serializable;

@Data
public class ExpedienteCreateDto implements Serializable {
    private String observaciones;
    private Character estado;
    private Long paciente;
}
