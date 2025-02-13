package com.ug.ec.pojos.medicamento;

import lombok.Data;

import java.io.Serializable;

@Data
public class MedicamentoNameDto implements Serializable {
    // Clase DTO para nombrar el Medicamento
    private String nombre;
    private String descripcion;
}
