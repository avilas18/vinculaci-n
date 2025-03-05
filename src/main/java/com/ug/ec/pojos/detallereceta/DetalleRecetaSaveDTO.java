package com.ug.ec.pojos.detallereceta;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class DetalleRecetaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreMedicamento;

    @NotNull(message = "es obligatorio")
    private String dosis;

    @NotNull(message = "es obligatorio")
    private String frecuencia;

    @NotNull(message = "es obligatorio")
    private String duracion;

    @NotNull(message = "es obligatorio")
    private String instrucciones;

    @NotNull(message = "es obligatorio")
    private Long receta;

    @NotNull(message = "es obligatorio")
    private Set<Long> medicamentos = new HashSet<>();

}
