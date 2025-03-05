package com.ug.ec.pojos.permiso;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class PermisoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String name;

}
