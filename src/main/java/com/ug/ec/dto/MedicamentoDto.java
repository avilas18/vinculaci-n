package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoDto implements Serializable {
    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Long idProveedor;
}
