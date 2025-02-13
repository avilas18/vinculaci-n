package com.ug.ec.pojos.barrio;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioUpdateDto implements Serializable {
    private Long id;
    @NotNull(message = "El nombre del barrio es obligatorio")
    private String nombreBarrio;
    private Character estado;
    @NotNull(message = "La parroquia es obligatoria")
    private Long parroquia;
}
