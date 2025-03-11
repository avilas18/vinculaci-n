package com.ug.ec.pojos.provincia;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
public class ProvinciaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    @Size(max = 100)
    private String nombreProvincia;

    @NotNull(message = "es obligatorio")
    private Character estado;

}
