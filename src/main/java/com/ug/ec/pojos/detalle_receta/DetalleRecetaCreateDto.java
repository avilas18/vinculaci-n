package com.ug.ec.pojos.detalle_receta;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleRecetaCreateDto implements Serializable {
    private String nombreMedicamento;
    private String dosis;
    private String frecuencia;
    private String duracion;
    private String instrucciones;
    private Long receta;
    private Set<Long> medicamentos;
}
