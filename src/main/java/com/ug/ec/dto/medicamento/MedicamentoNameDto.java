package com.ug.ec.dto.medicamento;

import lombok.Data;

import java.io.Serializable;

@Data
public class MedicamentoNameDto implements Serializable {
    private String nombre;
    private String descripcion;
}
