package com.ug.ec.pojos.nacionalidadetnica;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombreNacionalidadEtnica;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    private Long pueblo;

}
