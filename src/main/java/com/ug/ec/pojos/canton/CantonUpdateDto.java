package com.ug.ec.pojos.canton;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class CantonUpdateDto implements Serializable {
    private Long id;
    @NotNull(message = "es obligatorio")
    private String nombreCanton;
    private Character estado;
    @NotNull(message = "es obligatorio")
    private Long provincia;
}
