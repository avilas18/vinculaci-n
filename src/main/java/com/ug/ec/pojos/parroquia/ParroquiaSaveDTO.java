package com.ug.ec.pojos.parroquia;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreParroquia;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private Long canton;

}
