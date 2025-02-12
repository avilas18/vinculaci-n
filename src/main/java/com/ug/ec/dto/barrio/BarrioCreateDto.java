package com.ug.ec.dto.barrio;

import com.ug.ec.dto.parroquia.ParroquiaDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioCreateDto implements Serializable {
    @NotNull(message = "es obligatorio")
    private String nombreBarrio;
    private Character estado;
    @NotNull(message = "es obligatoria")
    private Long parroquia;
}
