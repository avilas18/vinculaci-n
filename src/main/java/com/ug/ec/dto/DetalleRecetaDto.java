package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class DetalleRecetaDto implements Serializable {
    private Long idDetalle;
    private String nombreMedicamento;
    private String dosis;
    private String frecuencia;
    private String duracion;
    private String instrucciones;
    private int idReceta;
}
