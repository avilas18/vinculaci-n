package com.ug.ec.pojos.barrio;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreBarrio;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatoria")
    private Long parroquia;

}
