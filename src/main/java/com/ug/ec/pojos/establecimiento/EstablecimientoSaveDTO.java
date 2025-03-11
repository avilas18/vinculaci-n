package com.ug.ec.pojos.establecimiento;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class EstablecimientoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String institucionSistema;

    @NotNull(message = "es obligatorio")
    private String establecimientoSalud;

    @NotNull(message = "es obligatorio")
    private int unicodigo;

    @NotNull(message = "es obligatorio")
    private Character estado;
}
