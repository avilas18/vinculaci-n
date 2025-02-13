package com.ug.ec.pojos.canton;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class CantonCreateDto implements Serializable {
    @NotNull(message = "es obligatorio")
    private String nombreCanton;
    private Character estado;
    @NotNull(message = "es obligatorio")
    private Long provincia;
}
