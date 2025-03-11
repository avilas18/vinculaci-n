package com.ug.ec.pojos.medicamento;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombre;

    @NotNull(message = "es obligatorio")
    private String descripcion;

    @NotNull(message = "es obligatorio")
    private BigDecimal precio;

    @NotNull(message = "es obligatorio")
    private Long proveedor;

}
